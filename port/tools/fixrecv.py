import re,glob
n=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    lines=open(p,encoding='utf-8').read().split('\n')
    ch=False
    for i,l in enumerate(lines):
        m=re.match(r'^(\s*)Object (\$this\$[\w$]+) = (this|\w+);\s*$',l)
        if not m: continue
        cls=None
        for j in range(i,-1,-1):
            mm=re.search(r'\b(?:class|interface|enum) ([\w$]+)',lines[j])
            if mm and 'new ' not in lines[j]: cls=mm.group(1); break
        if not cls: continue
        lines[i]=f'{m.group(1)}{cls} {m.group(2)} = {m.group(3)};'
        ch=True; n+=1
    if ch: open(p,'w',encoding='utf-8').write('\n'.join(lines))
print('retyped',n)
