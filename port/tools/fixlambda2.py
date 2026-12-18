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
txt=open('/tmp/ew.err').read()
sites=[]
for m in re.finditer(r'^(/tmp/work/[^:]+):(\d+): error: [^\n]*\n([^\n]*)\n( *)\^\n(?:.*\n)*?  required: ([^\n]+)\n',txt,re.M):
    f,l,code,pad,req=m.groups()
    if '->' not in code: continue
    sites.append((f,int(l),req.strip()))
# collect required types
types=set()
for f,l,req in sites:
    t=re.sub(r'@[\w$.]+\s*','',req).split('<')[0].strip()
    types.add(t)
arity={}
inp='\n'.join(t for t in types if re.fullmatch(r'[A-Za-z_$][\w$]*(\.[A-Za-z_$][\w$]*)*',t))
if inp:
    cp='/tmp/helper:'+open('/tmp/cp.txt').read().strip().split(':/workspace/project/LxBox/app/build/app/tmp/kotlin-classes/debug')[0]
    out=subprocess.run(['java','-cp',cp,'SamArity'],input=inp,capture_output=True,text=True).stdout
    for ln in out.split('\n'):
        if '\t' in ln:
            k,v=ln.split('\t'); arity[k]=v
n=0
for f,l,req in sorted(set(sites)):
    lines=open(f,encoding='utf-8').read().split('\n')
    i=l-1
    if i>=len(lines): continue
    m=re.search(r'\(\s*(p\d+(?:\s*,\s*p\d+)*)?\s*\)\s*->\s*([\w$.]+)\.([\w$]+)\(',lines[i])
    if not m: continue
    cls,meth=m.group(2),m.group(3)
    ps=params_any(meth)
    if ps is None: continue
    bt=re.sub(r'@[\w$.]+\s*','',req).split('<')[0].strip()
    fm=re.fullmatch(r'Function(\d)',bt)
    k=int(fm.group(1)) if fm else arity.get(bt)
    if k in (None,'-1','ERR'): continue
    k=int(k)
    if k>len(ps): continue
    cap=ps[:len(ps)-k]
    st=method_is_static(lines,i)
    args=[('this$0' if st else 'this') if c=='this$0' else c for c in cap]+['p%d'%j for j in range(k)]
    lam=('('+', '.join('p%d'%j for j in range(k))+')' if k else '()')+' -> '+cls+'.'+meth+'('+', '.join(args)+')'
    # find end of the call span on this line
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
