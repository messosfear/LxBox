import re,sys,glob,collections
delta=int(sys.argv[1])
WORK='/tmp/work'
def params_any(name):
    for p in glob.glob(WORK+'/**/*.java',recursive=True):
        s=open(p,encoding='utf-8').read()
        for m in re.finditer(r'(?:static|public|private|protected)[^;{}()]{0,200}?\b'+re.escape(name)+r'\s*\(',s):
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
            return names
    return None
txt=open('/tmp/ew.err').read()
sites=set()
for m in re.finditer(r'^(/tmp/work/[^:]+):(\d+): error: incompatible types: incompatible parameter types in lambda expression\n([^\n]*)\n( *)\^',txt,re.M):
    f,l,code,pad=m.groups()
    sites.add((f,int(l)))
n=0
for f,l in sorted(sites):
    lines=open(f,encoding='utf-8').read().split('\n')
    i=l-1
    if i>=len(lines): continue
    m=re.search(r'\(\s*(p\d+(?:\s*,\s*p\d+)*)?\s*\)\s*->\s*([\w$.]+)\.([\w$]+)\(',lines[i])
    if not m: continue
    k=len([x for x in (m.group(1) or '').split(',') if x.strip()])
    cls,meth=m.group(2),m.group(3)
    ps=params_any(meth)
    if not ps: continue
    k2=k+delta
    if k2<0 or k2>len(ps): continue
    cap=ps[:len(ps)-k2]
    args=[]
    for c in cap:
        nm=c.split()[-1]
        args.append('this$0' if nm=='this$0' else nm)
    args+=['p%d'%j for j in range(k2)]
    lam=('('+', '.join('p%d'%j for j in range(k2))+')' if k2 else '()')+' -> '+cls+'.'+meth+'('+', '.join(args)+')'
    j=i; c=m.end()-1; depth=0
    while j<len(lines):
        ln=lines[j]
        while c<len(ln):
            if ln[c]=='(': depth+=1
            elif ln[c]==')':
                depth-=1
                if depth==0: break
            c+=1
        if depth==0: break
        j+=1; c=0
    if j!=i: continue
    tail=lines[j][c+1:]
    head=lines[i][:m.start()]
    lines[i:j+1]=(head+lam+tail).split('\n')
    open(f,'w',encoding='utf-8').write('\n'.join(lines)); n+=1
print('relambda',n,'delta',delta)
