import re,glob
FIELD=re.compile(r'^\s*(?:public |private |protected )?(Object|int|long|float|double|boolean) (L\$\d|I\$\d|J\$\d|F\$\d|D\$\d|label|result);\s*$')
n=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    lines=open(p,encoding='utf-8').read().split('\n')
    ch=False
    for i,l in enumerate(lines):
        if re.search(r'new (?:kotlin\.coroutines\.jvm\.internal\.)?ContinuationImpl\(',l):
            lines[i]=re.sub(r'new (?:kotlin\.coroutines\.jvm\.internal\.)?ContinuationImpl\(', 'new LxContinuationImpl(', l)
            ch=True
    # retype vars holding such anon classes
    txt='\n'.join(lines)
    txt2=re.sub(r'\bContinuation (\$continuation)\b', r'LxContinuationImpl \1', txt)
    if txt2!=txt: ch=True; txt=txt2
    # strip shadowing field decls inside LxContinuationImpl anon bodies
    lines=txt.split('\n'); out=[]; i=0
    while i<len(lines):
        l=lines[i]; out.append(l)
        if 'new LxContinuationImpl(' in l and l.rstrip().endswith('{'):
            depth=1; i+=1
            while i<len(lines) and depth>0:
                l2=lines[i]
                depth+=l2.count('{')-l2.count('}')
                if depth>=1 and FIELD.match(l2):
                    ch=True
                else:
                    out.append(l2)
                i+=1
            continue
        i+=1
    txt='\n'.join(out)
    if 'LxContinuationImpl' in txt and 'import com.leadaxe.lxbox.support.LxContinuationImpl;' not in txt:
        txt=re.sub(r'(package [^\n]+\n)',r'\1\nimport com.leadaxe.lxbox.support.LxContinuationImpl;\n',txt,count=1)
        ch=True
    if ch:
        open(p,'w',encoding='utf-8').write(txt); n+=1
print('files',n)
