import re,glob
n=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    lines=open(p,encoding='utf-8',errors='ignore').read().split('\n')
    out=[];i=0;ch=False
    while i<len(lines):
        if i+1<len(lines) and re.match(r'^\s*(super|this)\(.*\);\s*$',lines[i]) and re.search(r'\)\s*\{\s*$',lines[i+1]) and 'new ' not in lines[i+1] and 'class' not in lines[i+1]:
            out.append(lines[i+1]); out.append(lines[i]); i+=2; ch=True
            continue
        out.append(lines[i]); i+=1
    if ch:
        open(p,'w',encoding='utf-8').write('\n'.join(out)); n+=1
print(n)
