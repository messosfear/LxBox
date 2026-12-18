import re,glob
n=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    s=open(p,encoding='utf-8',errors='ignore').read(); o=s
    pat=re.compile(r'( *)label(\d+): \{\n\s*if \(\$completion instanceof <unrepresentable>\) \{\n\s*\$continuation = \(<unrepresentable>\)\$completion;\n\s*if \(\(\$continuation\.label & -2147483648\) != 0\) \{\n\s*\$continuation\.label -= Integer\.MIN_VALUE;\n\s*break label\2;\n\s*\}\n\s*\}\n')
    s,c=pat.subn(r'\1label\2: {\n',s); n+=c
    if s!=o: open(p,'w',encoding='utf-8').write(s)
print('reuse',n)
