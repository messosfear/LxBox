import re,glob,collections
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
def params_of(name):
    for p in glob.glob(WORK+'/**/*.java',recursive=True):
        s=open(p,encoding='utf-8').read()
        for m in re.finditer(r'(?:static|public|private|protected)[^;{}()]{0,200}?\b'+re.escape(name)+r'\s*\(',s):
            i=m.end(); depth=1; j=i
            while j<len(s) and depth>0:
                if s[j]=='(': depth+=1
                elif s[j]==')': depth-=1
                j+=1
            return split_top(s[i:j-1])
    return None
DEFAULT={'int':'0','long':'0L','boolean':'false','float':'0f','double':'0.0','char':"'\\0'",'byte':'(byte)0','short':'(short)0'}
txt=open('/tmp/ew.err').read()
pat=re.compile(r'^(/tmp/work/[^:]+):(\d+): error: cannot find symbol\n([^\n]*)\n( *)\^\n  symbol:   variable (\S+)\n',re.M)
jobs=collections.defaultdict(list)
for m in pat.finditer(txt):
    f,l,code,pad,name=m.groups()
    if '->' not in code: continue
    jobs[f].append((int(l),name))
n=0
for f,items in jobs.items():
    lines=open(f,encoding='utf-8').read().split('\n')
    for l,name in sorted(set(items),reverse=True):
        i=l-1
        if i>=len(lines): continue
        m=re.search(r'([\w$.]+)\.([\w$]+)\(',lines[i])
        if not m: continue
        ps=params_of(m.group(2))
        if not ps: continue
        # arg list span
        c=m.end()-1; depth=0; start=m.end()
        while c<len(lines[i]):
            if lines[i][c]=='(': depth+=1
            elif lines[i][c]==')':
                depth-=1
                if depth==0: break
            c+=1
        args=split_top(lines[i][start:c])
        changed=False
        for k,a in enumerate(args):
            if a.strip()==name and k<len(ps):
                t=' '.join(ps[k].split()[:-1])
                base=re.sub(r'<.*>','',t).strip()
                args[k]=DEFAULT.get(base, '(%s)null'%t)
                changed=True
        if changed:
            lines[i]=lines[i][:start]+', '.join(args)+lines[i][c:]
            n+=1
    open(f,'w',encoding='utf-8').write('\n'.join(lines))
print('substituted',n)
