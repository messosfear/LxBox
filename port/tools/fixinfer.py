import re,glob,collections
PRIM={'int','long','boolean','char','byte','short','float','double','void'}
def enclosing_class(lines,i):
    for j in range(i,-1,-1):
        m=re.search(r'\b(?:class|enum|interface)\s+([\w$]+)',lines[j])
        if m and '//' not in lines[j].split('class')[0]: return m.group(1)
    return None
def method_bounds(lines,i):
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
    lines=open(p,encoding='utf-8').read().split('\n')
    ch=False
    for i,l in enumerate(lines):
        m=re.match(r'^(\s*)Object ([\w$]+);\s*$',l) or re.match(r'^(\s*)Object ([\w$]+) = null;\s*$',l)
        if not m: continue
        var=m.group(2)
        if not var.startswith('$this$'): continue
        cls=enclosing_class(lines,i)
        if not cls: continue
        lines[i]=f'{m.group(1)}{cls} {var};' if l.strip().endswith(';') and '= null' not in l else f'{m.group(1)}{cls} {var} = null;'
        ch=True; n+=1
    # infer from array indexing
    for i,l in enumerate(lines):
        m=re.match(r'^(\s*)Object ([\w$]+);\s*$',l)
        if not m: continue
        var=m.group(2); st,en=method_bounds(lines,i)
        cands=set()
        for j in range(st,en+1):
            mm=re.search(r'(?<![\w$.])'+re.escape(var)+r'\s*=\s*([\w$.]+)\s*\[',lines[j])
            if mm:
                arr=mm.group(1)
                for k in range(st,en+1):
                    am=re.search(r'\b([\w$.]+(?:\[\])?(?:<[^;=]*>)?)\s+'+re.escape(arr)+r'\s*[;=]',lines[k])
                    if am:
                        t=am.group(1)
                        if '[]' in t: cands.add(t.replace('[]',''))
                        break
        cands={c for c in cands if c.split('.')[0] not in PRIM and c!='Object'}
        if len(cands)==1:
            lines[i]=f'{m.group(1)}{cands.pop()} {var};'; ch=True; n+=1
    if ch: open(p,'w',encoding='utf-8').write('\n'.join(lines))
print('retyped',n)
