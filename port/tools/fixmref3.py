import re,sys,glob,collections
WORK='/tmp/work'
def params_of(name):
    for p in glob.glob(WORK+'/**/*.java',recursive=True):
        s=open(p,encoding='utf-8').read()
        for m in re.finditer(r'static[^;{}]{0,200}?\b'+re.escape(name)+r'\s*\(',s):
            i=m.end(); depth=1; j=i
            while j<len(s) and depth>0:
                if s[j]=='(': depth+=1
                elif s[j]==')': depth-=1
                j+=1
            inner=s[i:j-1]
            args=[];cur='';d=0
            for ch in inner:
                if ch in '<([': d+=1
                elif ch in '>)]': d-=1
                if ch==',' and d==0: args.append(cur); cur=''
                else: cur+=ch
            if cur.strip(): args.append(cur)
            names=[a.split()[-1].strip() for a in args if a.strip()]
            if names: return names
    return None
k=int(sys.argv[1]) if len(sys.argv)>1 else 0
txt=open('/tmp/ew.err').read()
sites=set()
for m in re.finditer(r'^(/tmp/work/[^:]+):(\d+): error: incompatible types: invalid method reference\n([^\n]*)\n( *)\^',txt,re.M):
    f,l,code,pad=m.groups()
    col=len(pad)
    mm=re.search(r'([A-Za-z_$][\w$.]*)::([A-Za-z_$][\w$]*)',code[col:])
    if mm: sites.add((f,int(l),mm.group(0),mm.group(1),mm.group(2)))
n=0
for f,l,tok,cls,meth in sorted(sites):
    ps=params_of(meth)
    if not ps or len(ps)<k: continue
    args=['this' if c=='this$0' else c for c in ps[:len(ps)-k]]+['p%d'%j for j in range(k)]
    lam=('('+', '.join('p%d'%j for j in range(k))+')' if k else '()')+' -> '+cls+'.'+meth+'('+', '.join(args)+')'
    lines=open(f,encoding='utf-8').read().split('\n')
    i=l-1
    if i<len(lines) and tok in lines[i]:
        lines[i]=lines[i].replace(tok,lam,1)
        open(f,'w',encoding='utf-8').write('\n'.join(lines)); n+=1
print('applied k=%d'%k,n)
