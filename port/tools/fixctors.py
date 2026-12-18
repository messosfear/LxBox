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
    """Find the arg span of `new Cname(` covering line idx."""
    if idx>=len(lines): idx=len(lines)-1
    for i in range(idx,-1,-1):
        m=re.search(r'new\s+[\w$.]*\b'+re.escape(cname)+r'\s*\(',lines[i])
        if m:
            col=m.end()
            depth=1; parts=[]; j=i; c=col
            while j<len(lines):
                line=lines[j]
                while c<len(line) and depth>0:
                    ch=line[c]
                    if ch=='(': depth+=1
                    elif ch==')': depth-=1
                    if depth>0: parts.append((j,c,ch))
                    c+=1
                if depth==0: return (i,col,j,c)
                j+=1; c=0
    return None

txt=open('/tmp/ew.err').read()
# ambiguous ctors
amb=collections.defaultdict(list)
for m in re.finditer(r'^(/tmp/work/[^:]+):(\d+): error: reference to (\w+) is ambiguous\n[^\n]*\n[^\n]*\n  both constructor [\w$.]+\(([^)]*)\) in [\w$.]+ and constructor [\w$.]+\(([^)]*)\) in',txt,re.M):
    f,l,cls,c1,c2=m.groups()
    amb[(f,cls)].append((int(l),c1,c2))
n=0
for (f,cls),items in amb.items():
    lines=open(f,encoding='utf-8').read().split('\n')
    for line,c1,c2 in sorted(items,reverse=True):
        idx=line-1
        span=find_call(lines,idx,cls)
        if not span: continue
        i0,c0,i1,e1=span
        seg=[]
        for j in range(i0,i1+1):
            ln=lines[j]
            seg.append(ln[c0:] if j==i0 else (ln[:e1-1] if j==i1 else ln))
        inner='\n'.join(seg)
        args=split_top(inner)
        t1=split_top(c1); t2=split_top(c2)
        if len(t1)!=len(args) or len(t1)!=len(t2): continue
        diff=next((k for k in range(len(t1)) if t1[k]!=t2[k]),None)
        if diff is None: continue
        a=args[diff]
        if a.strip()!='null': continue
        typ=t1[diff]
        if not re.fullmatch(r'[\w$.\[\]<>?, ]+',typ): continue
        args[diff]='(%s)null'%typ
        new='('+', '.join(args)+')'
        # rebuild lines
        head=lines[i0][:c0-1]+new+lines[i1][e1:]
        lines[i0:i1+1]=head.split('\n')
        n+=1
    open(f,'w',encoding='utf-8').write('\n'.join(lines))
print('ambiguous fixed',n)

# ctor arg count mismatch: drop trailing int,null
txt=open('/tmp/ew.err').read()
mis=collections.defaultdict(set)
for m in re.finditer(r'^(/tmp/work/[^:]+):(\d+): error: constructor (\w+) in class [\w$.]+ cannot be applied to given types;\n',txt,re.M):
    mis[m.group(3)].add((m.group(1),int(m.group(2))))
k=0
for cls,items in mis.items():
    byfile=collections.defaultdict(list)
    for f,l in items: byfile[f].append(l)
    for f,ls in byfile.items():
        lines=open(f,encoding='utf-8').read().split('\n')
        for line in sorted(set(ls),reverse=True):
            idx=line-1
            span=find_call(lines,idx,cls)
            if not span: continue
            i0,c0,i1,e1=span
            seg=[]
            for j in range(i0,i1+1):
                ln=lines[j]
                seg.append(ln[c0:] if j==i0 else (ln[:e1-1] if j==i1 else ln))
            args=split_top('\n'.join(seg))
            if len(args)>=2 and re.fullmatch(r'-?\d+',args[-2].strip()) and args[-1].strip() in ('null','(DefaultConstructorMarker)null'):
                args=args[:-2]
                head=lines[i0][:c0-1]+'('+', '.join(args)+')'+lines[i1][e1:]
                lines[i0:i1+1]=head.split('\n'); k+=1
        open(f,'w',encoding='utf-8').write('\n'.join(lines))
print('ctor args trimmed',k)
