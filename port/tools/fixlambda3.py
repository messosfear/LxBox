import re,sys,glob,collections,subprocess
WORK='/tmp/work'
def split_top(s):
    args=[];cur='';d=0
    for ch in s:
        if ch in '<([': d+=1
        elif ch in '>)]': d-=1
        if ch==',' and d==0: args.append(cur); cur=''
        else: cur+=ch
    if cur.strip(): args.append(cur)
    return [a.strip() for a in args]
def params_any(name):
    for p in glob.glob(WORK+'/**/*.java',recursive=True):
        s=open(p,encoding='utf-8').read()
        for m in re.finditer(r'(?:static|public|private|protected)[^;{}()]{0,200}?\b'+re.escape(name)+r'\s*\(',s):
            i=m.end(); depth=1; j=i
            while j<len(s) and depth>0:
                if s[j]=='(': depth+=1
                elif s[j]==')': depth-=1
                j+=1
            return [a.split()[-1].strip() for a in split_top(s[i:j-1]) if a.strip()]
    return None
def method_is_static(lines,idx):
    for i in range(idx,-1,-1):
        t=lines[i].strip()
        if t.endswith('{') and re.search(r'\([^;]*\)\s*\{$',t) and not re.match(r'^(if|for|while|switch|try|catch|else|do|synchronized)\b',t) and ' new ' not in t:
            return bool(re.search(r'\bstatic\b',t))
    return False
def arg_index(line,pos):
    """count top-level commas before pos inside the nearest enclosing '(' group"""
    depth=0; idx=0; i=pos-1
    while i>=0:
        ch=line[i]
        if ch==')': depth+=1
        elif ch=='(':
            if depth==0: return idx,i
            depth-=1
        elif ch==',' and depth==0: idx+=1
        i-=1
    return idx,0
txt=open('/tmp/ew.err').read()
pat=re.compile(r'^(/tmp/work/[^:]+):(\d+): error: [^\n]*\n([^\n]*)\n( *)\^\n(?:^(?!/tmp/work/).*\n){0,10}?  required: ([^\n]+)\n',re.M)
raw=collections.defaultdict(list)
for m in pat.finditer(txt):
    f,l,code,pad,req=m.groups()
    if '->' not in code: continue
    raw[(f,int(l))].append(req.strip())
# sam arity cache
arity={}
def sam(base):
    if base in arity: return arity[base]
    if not re.fullmatch(r'[A-Za-z_$][\w$]*(\.[A-Za-z_$][\w$]*)*',base):
        arity[base]='-1'; return '-1'
    cp='/tmp/helper:'+open('/tmp/cp.txt').read().strip().split(':/workspace/project/LxBox/app/build/app/tmp/kotlin-classes/debug')[0]
    out=subprocess.run(['java','-cp',cp,'SamArity'],input=base,capture_output=True,text=True).stdout.strip()
    v=out.split('\t')[-1] if '\t' in out else '-1'
    if v=='ERR' and '.' not in base:
        out=subprocess.run(['java','-cp',cp,'SamArity'],input='java.lang.'+base,capture_output=True,text=True).stdout.strip()
        v=out.split('\t')[-1] if '\t' in out else '-1'
    arity[base]=v; return v
n=0
for (f,l),reqs in sorted(raw.items()):
    lines=open(f,encoding='utf-8').read().split('\n')
    i=l-1
    if i>=len(lines): continue
    m=re.search(r'\(\s*(p\d+(?:\s*,\s*p\d+)*)?\s*\)\s*->\s*([\w$.]+)\.([\w$]+)\(',lines[i])
    if not m: continue
    cls,meth=m.group(2),m.group(3)
    ps=params_any(meth)
    if ps is None: continue
    idx,_=arg_index(lines[i],m.start())
    chosen=None
    for r in reqs:
        ts=split_top(r)
        if len(ts)==1: cand=ts[0]
        elif idx<len(ts): cand=ts[idx]
        else: continue
        bt=re.sub(r'@[\w$.]+\s*','',cand).split('<')[0].strip()
        fm=re.fullmatch(r'Function(\d)',bt)
        k=int(fm.group(1)) if fm else sam(bt)
        if k in ('-1','ERR',None): continue
        k=int(k)
        if k>len(ps): continue
        chosen=k
        if len(ts)>1: break
    if chosen is None: continue
    k=chosen
    cap=ps[:len(ps)-k]
    st=method_is_static(lines,i)
    args=[('this$0' if st else 'this') if c=='this$0' else c for c in cap]+['p%d'%j for j in range(k)]
    lam=('('+', '.join('p%d'%j for j in range(k))+')' if k else '()')+' -> '+cls+'.'+meth+'('+', '.join(args)+')'
    c=m.end()-1; depth=0
    while c<len(lines[i]):
        if lines[i][c]=='(': depth+=1
        elif lines[i][c]==')':
            depth-=1
            if depth==0: break
        c+=1
    lines[i]=lines[i][:m.start()]+lam+lines[i][c+1:]
    open(f,'w',encoding='utf-8').write('\n'.join(lines)); n+=1
print('relambda',n)
