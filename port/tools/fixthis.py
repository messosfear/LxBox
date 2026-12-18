import re,glob,collections
def enclosing_class(lines,i):
    for j in range(i,-1,-1):
        m=re.match(r'^\s*(?:public|private|protected|static|final|abstract|\s)*(?:class|enum|interface)\s+([\w$]+)',lines[j])
        if m: return m.group(1)
    return None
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
n=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    lines=open(p,encoding='utf-8').read().split('\n'); ch=False
    for i,l in enumerate(lines):
        m=re.match(r'^(\s*)Object(\s+)(\$this\$\w+)\s*(=|;)',l)
        if not m: continue
        var=m.group(3); st,en=bounds(lines,i)
        casts=set()
        for j in range(st,en+1):
            for c in re.finditer(r'\(([A-Za-z_$][\w$.]*)\)\s*'+re.escape(var)+r'\b',lines[j]): casts.add(c.group(1))
        if len(casts)==1: typ=casts.pop()
        elif not casts:
            typ=enclosing_class(lines,i)
            if not typ: continue
        else: continue
        lines[i]=lines[i].replace('Object'+m.group(2)+var, typ+' '+var,1); ch=True; n+=1
    if ch: open(p,'w',encoding='utf-8').write('\n'.join(lines))
print('retyped',n)
