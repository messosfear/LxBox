import re,collections
def method_span(lines,idx):
    for i in range(idx,-1,-1):
        t=lines[i].strip()
        if t.endswith('{') and re.search(r'\([^;]*\)\s*\{$',t) and not re.match(r'^(if|for|while|switch|try|catch|else|do|synchronized)\b',t) and ' new ' not in t:
            return i
    return 0
txt=open('/tmp/ew.err').read()
pat=re.compile(r'^(/tmp/work/[^:]+):(\d+): error: incompatible types: (\S+) cannot be converted to ([\w$.]+)\n([^\n]*)\n( *)\^',re.M)
jobs=collections.defaultdict(list)
for m in pat.finditer(txt):
    f,l,src,tgt,code,pad=m.groups()
    if tgt in ('int','long','boolean','char','byte','short','float','double','void'): continue
    col=len(pad)
    mm=re.match(r'([A-Za-z_$][\w$]*)\s*=',code[col:])
    if not mm: continue
    jobs[f].append((int(l),mm.group(1),tgt))
n=0
for f,items in jobs.items():
    lines=open(f,encoding='utf-8').read().split('\n')
    for l,var,tgt in sorted(set(items),reverse=True):
        i=l-1
        if i>=len(lines): continue
        st=method_span(lines,i)
        for j in range(st,i+1):
            m=re.match(r'^(\s*)'+re.escape(tgt)+r'(\s+)'+re.escape(var)+r'\s*=\s*null;\s*$',lines[j])
            if m:
                lines[j]=m.group(1)+'Object'+m.group(2)+var+' = null;'
                n+=1; break
    open(f,'w',encoding='utf-8').write('\n'.join(lines))
print('redeclared',n)
