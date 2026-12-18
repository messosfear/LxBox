import re,glob
na=nb=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    s=open(p,encoding='utf-8',errors='ignore').read(); o=s
    s,c=re.subn(r'new Function([12])<.*?>\(null\)', r'new LxSuspendLambda\1(null)', s); na+=c
    if 'LxSuspendLambda' in s and 'import com.leadaxe.lxbox.support.LxSuspendLambda' not in s:
        s=re.sub(r'(package [^\n]+\n)',r'\1\nimport com.leadaxe.lxbox.support.LxSuspendLambda1;\nimport com.leadaxe.lxbox.support.LxSuspendLambda2;\n',s,count=1)
    # move super()/this() first in constructors
    lines=s.split('\n'); out=[]; i=0
    while i<len(lines):
        ln=lines[i]; out.append(ln)
        if re.search(r'^\s*(public|private|protected)?\s*(static\s+)?[\w$]+\s*\([^;]*\)\s*\{\s*$',ln) and ('class' not in ln) and ('new ' not in ln):
            j=i+1; sup=None
            depth=1
            k=j
            while k<len(lines):
                l2=lines[k]
                m=re.match(r'^(\s*)(super|this)\((.*)\);\s*$',l2)
                if m and depth==1 and sup is None:
                    sup=(m.group(2),m.group(3),k); out.append(''); lines[k]=''
                    break
                depth+=l2.count('{')-l2.count('}')
                if depth<=0: break
                k+=1
            if sup:
                out.append(sup[0]+'('+sup[1]+');')
                nb+=1
        i+=1
    s='\n'.join([x for x in out])
    s=re.sub(r'\n{3,}','\n\n',s)
    if s!=o: open(p,'w',encoding='utf-8').write(s)
print('lambda bases',na,'super moved',nb)
