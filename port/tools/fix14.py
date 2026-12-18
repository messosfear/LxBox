import re,glob
n=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    lines=open(p,encoding='utf-8',errors='ignore').read().split('\n')
    ch=True; cnt=0
    while ch:
        ch=False
        for i in range(len(lines)-2):
            a,b,c=lines[i].strip(),lines[i+1].strip(),lines[i+2].strip()
            if a and a==c and a.endswith('{') and b=='' and i+3<len(lines) and re.match(r'^(super|this)\(',lines[i+3].strip()):
                del lines[i:i+2]; ch=True; cnt+=1; break
    if cnt:
        open(p,'w',encoding='utf-8').write('\n'.join(lines)); n+=cnt
print(n)
