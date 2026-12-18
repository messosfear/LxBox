import re,glob
n=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    s=open(p,encoding='utf-8',errors='ignore').read()
    s2=re.sub(r'^[ \t]*int \$i\$[af]\$[^\n]*= 0;[ \t]*\n','',s,flags=re.M)
    if s2!=s: n+=1; open(p,'w',encoding='utf-8').write(s2)
print('files',n)
