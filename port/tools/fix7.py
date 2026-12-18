import re,glob
tot={'recv':0,'mref':0,'field':0}
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    s=open(p,encoding='utf-8',errors='ignore').read(); o=s
    # inline lambda receiver result vars -> Object
    names=set(re.findall(r'\bvar (\$this\$\w+);',s)) | set(re.findall(r'\bvar (\$this\$\w+) = \(<unrepresentable>\)',s))
    for nm in names:
        s=re.sub(r'\bvar '+re.escape(nm)+r';', 'Object '+nm+' = null;', s)
        s=re.sub(r'\bvar '+re.escape(nm)+r' = \(<unrepresentable>\)(\w+);', r'Object '+nm+r' = \1;', s)
        s=re.sub(r'(\b'+re.escape(nm)+r') = \(<unrepresentable>\)(\w+);', r'\1 = \2;', s)
        tot['recv']+=1
    # method refs to synthetic lambda methods
    decls=dict((m.group(1), m.group(2)) for m in re.finditer(r'static final \w+ (\w*\$lambda\$\d+)\(([^)]*)\)',s))
    mcls=re.search(r'public (?:final )?(?:class|abstract class) (\w+)',s)
    cls=mcls.group(1) if mcls else None
    def mref(m):
        name=m.group(1)
        params=decls.get(name)
        if params is None: return m.group(0)
        args=[]
        for prm in [x.strip() for x in params.split(',') if x.strip()]:
            toks=prm.split()
            pn=toks[-1]
            if pn=='this$0': args.append(cls+'.this')
            elif pn.startswith('$'): args.append(pn[1:])
            else: args.append(pn)
        tot['mref']+=1
        return '() -> '+name+'('+', '.join(args)+')'
    s=re.sub(r'<unrepresentable>::(\w*\$lambda\$\d+)', mref, s)
    # field decls with new X(){}
    s=re.sub(r'(private (?:static )?final) <unrepresentable> (\w+) = new ([\w.$]+)\(\)', r'\1 \3 \2 = new \3()', s)
    s=re.sub(r'(private (?:static )?final) <unrepresentable> (\w+) = new ([\w.$]+)\(', r'\1 \3 \2 = new \3(', s)
    if s!=o: open(p,'w',encoding='utf-8').write(s)
print(tot)
