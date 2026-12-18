import re,glob
def param_name(sig):
    m=re.search(r'\(([^)]*)\)',sig)
    if not m: return None
    params=m.group(1).strip()
    if not params: return None
    # split on commas at depth 0
    parts=[];depth=0;cur=''
    for ch in params:
        if ch=='<':depth+=1
        elif ch=='>':depth-=1
        if ch==',' and depth==0: parts.append(cur);cur=''
        else: cur+=ch
    parts.append(cur)
    last=parts[-1].strip()
    toks=last.split()
    return toks[-1] if toks else None
changed=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    lines=open(p,encoding='utf-8',errors='ignore').read().split('\n')
    out=[];cur=None
    for ln in lines:
        if '<set-?>' in ln:
            if 'Intrinsics.checkNotNullParameter(<set-?>' in ln and cur:
                continue  # drop the assertion line
            if cur:
                ln=ln.replace('<set-?>',cur)
        out.append(ln)
        if '{' in ln and '(' in ln and ')' in ln and not ln.strip().startswith('//'):
            pn=param_name(ln)
            if pn and re.match(r'^\s*(public|private|protected|static|final|synchronized|abstract|native|default|\s)*[\w<>\[\].?, ]+\s+\w+\s*\(', ln):
                cur=pn
            elif ln.strip().endswith(';') or ln.strip()=='' :
                pass
    s='\n'.join(out)
    s2=s.replace('.int(','.intValue(').replace('.long(','.longValue(')
    s2=re.sub(r'\bint int\(', 'int intValue(', s2)
    s2=re.sub(r'\blong long\(', 'long longValue(', s2)
    if s2!=s: changed+=1
    open(p,'w',encoding='utf-8').write(s2)
print('changed',changed)
