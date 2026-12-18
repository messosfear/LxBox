import re,glob
n=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    s=open(p,encoding='utf-8',errors='ignore').read(); o=s
    s=re.sub(r'(public final Continuation<Unit> create\([^)]*\) \{[^}]*?)return this;', r'\1return (Continuation<Unit>)(Continuation<?>)this;', s)
    if s!=o: open(p,'w',encoding='utf-8').write(s); n+=1
print(n)
