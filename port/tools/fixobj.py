import re,glob,collections,subprocess
PRIM={'int','long','boolean','char','byte','short','float','double','void','Object'}
def bounds(lines,i):
    st=None
    for j in range(i,-1,-1):
        t=lines[j].strip()
        if t.endswith('{') and re.search(r'\([^;]*\)\s*\{$',t) and not re.match(r'^(if|for|while|switch|try|catch|else|do|synchronized)\b',t) and ' new ' not in t:
            st=j; break
    if st is None: return 0,len(lines)-1
    d=0
    for j in range(st,len(lines)):
        d+=lines[j].count('{')-lines[j].count('}')
        if d<=0: return st,j
    return st,len(lines)-1
def split_top(s):
    args=[];cur='';d=0
    for ch in s:
        if ch in '<([': d+=1
        elif ch in '>)]': d-=1
        if ch==',' and d==0: args.append(cur); cur=''
        else: cur+=ch
    if cur.strip(): args.append(cur)
    return [a.strip() for a in args]
def decls(lines,st,en):
    d={}
    for j in range(st,en+1):
        for m in re.finditer(r'(?:^|[;{}(,])\s*(?:final\s+)?([A-Za-z_$][\w$.]*(?:<[^;=()]*>)?(?:\[\])?)\s+([A-Za-z_$][\w$]*)\s*(?=[=;),])',lines[j]):
            d.setdefault(m.group(2),m.group(1))
    return d
txt=open('/tmp/ew.err').read()
pat=re.compile(r'^(/tmp/work/[^:]+):(\d+): error: cannot find symbol\n([^\n]*)\n( *)\^\n  symbol:   method (\w+)\(([^)]*)\)\n  location: variable (\S+) of type Object\n',re.M)
jobs=collections.defaultdict(list)
for m in pat.finditer(txt):
    f,l,code,pad,meth,args,var=m.groups()
    jobs[f].append((int(l),meth,len(split_top(args)) if args.strip() else 0,var))
queries=[];plan=[]
for f,items in jobs.items():
    lines=open(f,encoding='utf-8').read().split('\n')
    for l,meth,argc,var in sorted(set(items)):
        i=l-1; st,en=bounds(lines,i)
        d=decls(lines,st,en)
        cands=[]
        for j in range(st,en+1):
            for m in re.finditer(r'(?<![\w$.])'+re.escape(var)+r'\s*=\s*\(([A-Za-z_$][\w$.]*)\)',lines[j]): cands.append(m.group(1))
            for m in re.finditer(r'(?<![\w$.])'+re.escape(var)+r'\s*=\s*new\s+([A-Za-z_$][\w$.]*)',lines[j]): cands.append(m.group(1))
            for m in re.finditer(r'(?<![\w$.])'+re.escape(var)+r'\s*=\s*([A-Za-z_$][\w$.]*)\s*\[',lines[j]):
                t=d.get(m.group(1))
                if t and t.endswith('[]'): cands.append(t[:-2])
            for m in re.finditer(r'(?<![\w$.])'+re.escape(var)+r'\s*=\s*([A-Za-z_$][\w$.]*)\s*;',lines[j]):
                t=d.get(m.group(1))
                if t: cands.append(t)
        cands=[c for c in dict.fromkeys(cands) if c.split('.')[-1] not in PRIM and '<' not in c]
        if not cands: continue
        for c in cands: queries.append(f'{c}|{meth}|{argc}')
        plan.append((f,i,var,cands,meth,argc))
res={}
if queries:
    cp='/tmp/helper:'+open('/tmp/cp.txt').read().strip().split(':/workspace/project/LxBox/app/build/app/tmp/kotlin-classes/debug')[0]
    out=subprocess.run(['java','-cp',cp,'MethodFind'],input='\n'.join(sorted(set(queries))),capture_output=True,text=True).stdout
    for ln in out.split('\n'):
        if '|' in ln:
            parts=ln.split('|')
            if len(parts)>=3: res[(parts[0],parts[1])]=parts[2].startswith('OK')
n=0;byfile=collections.defaultdict(list)
for f,i,var,cands,meth,argc in plan:
    ok=[c for c in cands if res.get((c,meth))]
    if len(ok)==1: byfile[f].append((i,var,ok[0]))
for f,items in byfile.items():
    lines=open(f,encoding='utf-8').read().split('\n')
    for i,var,typ in sorted(set(items),reverse=True):
        st,en=bounds(lines,i)
        for j in range(st,i+1):
            m=re.match(r'^(\s*)Object(\s+)'+re.escape(var)+r'\s*(=|;)',lines[j])
            if m:
                lines[j]=lines[j].replace('Object'+m.group(2)+var, typ+' '+var,1); n+=1; break
    open(f,'w',encoding='utf-8').write('\n'.join(lines))
print('retyped',n)
