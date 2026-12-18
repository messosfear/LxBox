import re,glob
tot={'resugar':0,'reuse':0,'anon':0}
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    s=open(p,encoding='utf-8',errors='ignore').read(); o=s
    # 1. resugar constructors
    types=dict(re.findall(r'^\s*([\w.$]+) (var\w+) = new \1;\s*$',s,flags=re.M))
    for var,typ in types.items():
        s=s.replace(var+'./* $VF: Unable to resugar constructor */<init>(', var+' = new '+typ+'(')
        tot['resugar']+=1
    # 2. continuation reuse block
    pat=re.compile(r'( *)label(\d+): \{\n\s*if \(\$completion instanceof <unrepresentable>\) \{\n\s*\$continuation = \(<unrepresentable>\)\$completion;\n\s*if \(\(\$continuation\.label & -2147483648\) != 0\) \{\n\s*\$continuation\.label -= Integer\.MIN_VALUE;\n\s*break label\2;\n\s*\}\n\s*\}\n')
    s,n=pat.subn(r'\1label\2: {\n',s); tot['reuse']+=n
    # 3. remaining anonymous constructor shape A (generic-aware)
    pat2=re.compile(r'(public final Continuation<Unit> create\(Object value, Continuation<\?> (\$\w+)\) \{\s*)Function2 (\w+) = new <anonymous constructor>\(\$\w+\);\s*\3\.L\$0 = value;\s*return \(Continuation<Unit>\)\3;\s*(\}\s*public final Object invoke\((.*?) p1, (Continuation[^)]*)\) \{\s*)return this\.invokeSuspend')
    def ra(m):
        return (m.group(1)+'this.L$0 = value;\n                  return this;\n               '
                +m.group(4)+'this.L$0 = p1;\n                  return this.invokeSuspend')
    s,n=pat2.subn(ra,s); tot['anon']+=n
    if s!=o: open(p,'w',encoding='utf-8').write(s)
print(tot)
