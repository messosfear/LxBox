import re,glob
n1=n2=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    s=open(p,encoding='utf-8',errors='ignore').read(); o=s
    # shape A: create with L$0 assignment + following invoke
    pat=re.compile(r'(public final Continuation<Unit> create\(Object value, Continuation<\?> (\$\w+)\) \{\s*)Function2 (\w+) = new <anonymous constructor>\(\$\w+\);\s*\3\.L\$0 = value;\s*return \(Continuation<Unit>\)\3;\s*(\}\s*public final Object invoke\(([^,]+) p1, (Continuation[^)]*)\) \{\s*)return this\.invokeSuspend')
    def ra(m):
        return (m.group(1)+'this.L$0 = value;\n                  return this;\n               '
                +m.group(4)+'this.L$0 = p1;\n                  return this.invokeSuspend')
    s2,n=pat.subn(ra,s); n1+=n; s=s2
    # shape B
    s2,n=re.subn(r'return \(Continuation<Unit>\)\(new <anonymous constructor>\(\$completion\w*\)\);','return this;',s); n2+=n; s=s2
    if s!=o: open(p,'w',encoding='utf-8').write(s)
print('A',n1,'B',n2)
