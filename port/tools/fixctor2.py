import re,collections
def split_top(s):
    args=[];cur='';d=0
    for ch in s:
        if ch in '<([': d+=1
        elif ch in '>)]': d-=1
        if ch==',' and d==0: args.append(cur); cur=''
        else: cur+=ch
    if cur.strip(): args.append(cur)
    return [a.strip() for a in args]
def find_call(lines, idx, cname):
    for i in range(min(idx,len(lines)-1),-1,-1):
        m=re.search(r'new\s+[\w$.]*\b'+re.escape(cname)+r'\s*\(',lines[i])
        if m:
            col=m.end(); depth=1; j=i; c=col
            while j<len(lines):
                ln=lines[j]
                while c<len(ln) and depth>0:
                    if ln[c]=='(': depth+=1
                    elif ln[c]==')': depth-=1
                    c+=1
                if depth==0: return (i,col,j,c)
                j+=1; c=0
    return None
txt=open('/tmp/ew.err').read()
jobs=[]
for m in re.finditer(r'^(/tmp/work/[^:]+):(\d+): error: constructor (\w+) in class [\w$.]+ cannot be applied to given types;\n[^\n]*\n[^\n]*\n  required: ([^\n]*)\n  found:    ([^\n]*)\n  reason: actual and formal argument lists differ in length',txt,re.M):
    f,l,cls,req,found=m.groups()
    jobs.append((f,int(l),cls,len(split_top(req)),len(split_top(found))))
by=collections.defaultdict(list)
for f,l,cls,nr,nf in jobs: by[f].append((l,cls,nr,nf))
n=0
for f,items in by.items():
    lines=open(f,encoding='utf-8').read().split('\n')
    for l,cls,nr,nf in sorted(items,reverse=True):
        d=nf-nr
        if d<=0: continue
        span=find_call(lines,l-1,cls)
        if not span: continue
        i0,c0,i1,e1=span
        seg=[]
        for j in range(i0,i1+1):
            ln=lines[j]
            seg.append(ln[c0:] if j==i0 else (ln[:e1-1] if j==i1 else ln))
        args=split_top('\n'.join(seg))
        if len(args)!=nf: continue
        args=args[:nr]
        head=lines[i0][:c0-1]+'('+', '.join(args)+')'+lines[i1][e1:]
        lines[i0:i1+1]=head.split('\n'); n+=1
    open(f,'w',encoding='utf-8').write('\n'.join(lines))
print('trimmed',n)
