import re,glob
n=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    s=open(p,encoding='utf-8',errors='ignore').read(); o=s
    pairs=re.findall(r'^\s*([\w.$]+) (var\w+) = new \1;\s*$',s,flags=re.M)
    for typ,var in pairs:
        new=s.replace(var+'./* $VF: Unable to resugar constructor */<init>(', var+' = new '+typ+'(')
        if new!=s: n+=1
        s=new
    if s!=o: open(p,'w',encoding='utf-8').write(s)
print('replaced',n)
