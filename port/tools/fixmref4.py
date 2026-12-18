import re,sys,glob,collections,os
WORK='/tmp/work'
KW={'if','for','while','switch','catch','return','new','else','do','try','case','synchronized'}
def method_span(lines,idx):
    """Return (start,end) line indices of enclosing method body."""
    for i in range(idx,-1,-1):
        t=lines[i].strip()
        if t.endswith('{') and re.search(r'\([^;]*\)\s*\{$',t) and not re.match(r'^(if|for|while|switch|try|catch|else|do|synchronized)\b',t) and ' new ' not in t:
            depth=0
            for j in range(i,len(lines)):
                depth+=lines[j].count('{')-lines[j].count('}')
                if depth<=0: return i,j
            return i,len(lines)-1
    return 0,len(lines)-1
def scope_names(lines,idx):
    st,en=method_span(lines,idx)
    names=set()
    for j in range(st,en+1):
        for m in re.finditer(r'(?:^|[;,({]\s*)(?:final\s+)?[A-Za-z_$][\w$.<>\[\], ?]*\s+([A-Za-z_$][\w$]*)\s*[=;),:]',lines[j]):
            names.add(m.group(1))
        for m in re.finditer(r'\b([A-Za-z_$][\w$]*)\s*=',lines[j]):
            names.add(m.group(1))
    return names,st
def class_fields(text):
    names=set()
    for m in re.finditer(r'^\s*(?:public|private|protected|static|final|volatile|transient|\s)+[\w$.<>\[\], ?]+\s+([A-Za-z_$][\w$]*)\s*(?:=|;)',text,re.M):
        names.add(m.group(1))
    return names
def params_of(name):
    for p in glob.glob(WORK+'/**/*.java',recursive=True):
        s=open(p,encoding='utf-8').read()
        for m in re.finditer(r'static[^;{}]{0,200}?\b'+re.escape(name)+r'\s*\(',s):
            i=m.end(); depth=1; j=i
            while j<len(s) and depth>0:
                if s[j]=='(': depth+=1
                elif s[j]==')': depth-=1
                j+=1
            inner=s[i:j-1]; args=[];cur='';d=0
            for ch in inner:
                if ch in '<([': d+=1
                elif ch in '>)]': d-=1
                if ch==',' and d==0: args.append(cur); cur=''
                else: cur+=ch
            if cur.strip(): args.append(cur)
            names=[a.split()[-1].strip() for a in args if a.strip()]
            if names: return names
    return None
MREF=re.compile(r'\b([A-Za-z_$][\w$.]*)::([A-Za-z_$][\w$]*)')
force=int(sys.argv[1]) if len(sys.argv)>1 else None
n=0; bad=[]
for p in glob.glob(WORK+'/**/*.java',recursive=True):
    text=open(p,encoding='utf-8').read()
    lines=text.split('\n')
    fields=class_fields(text)
    ch=False
    for i,l in enumerate(lines):
        for m in MREF.finditer(l):
            tok,cls,meth=m.group(0),m.group(1),m.group(2)
            ps=params_of(meth)
            if not ps: bad.append((p,i+1,tok,'noparams')); continue
            sc,st=method_span(lines,i)
            names,ms=scope_names(lines,i)
            inscope=names|fields
            is_static=bool(re.search(r'\bstatic\b',lines[ms]))
            cap=[];k=len(ps)
            for a in ps:
                nm=a.split()[-1]
                if nm=='this$0' or nm in inscope:
                    k-=1; cap.append(nm)
                else: break
            if force is not None: k=force; cap=ps[:len(ps)-k]
            if k<0: bad.append((p,i+1,tok,'k<0')); continue
            args=[]
            ok=True
            for c in cap:
                nm=c.split()[-1]
                if nm=='this$0':
                    if is_static: ok=False; break
                    args.append('this')
                else: args.append(nm)
            if not ok: bad.append((p,i+1,tok,'static-this')); continue
            args+=['p%d'%j for j in range(k)]
            lam=('('+', '.join('p%d'%j for j in range(k))+')' if k else '()')+' -> '+cls+'.'+meth+'('+', '.join(args)+')'
            lines[i]=lines[i].replace(tok,lam,1); ch=True; n+=1
    if ch: open(p,'w',encoding='utf-8').write('\n'.join(lines))
print('converted',n,'unresolved',len(bad))
for b in bad[:15]: print(b)
