import re,glob
n=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    s=open(p,encoding='utf-8',errors='ignore').read(); o=s
    s=re.sub(r'^[ \t]*int \$i\$[af]\$[^\n]*\n','',s,flags=re.M)
    s=re.sub(r'^[ \t]*(var\d+);[ \t]*\n',r'',s,flags=re.M)
    s=re.sub(r'for \((var\d+) :', r'for (Object \1 :', s)
    if s!=o: open(p,'w',encoding='utf-8').write(s); n+=1
print('files',n)
