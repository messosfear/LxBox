import re,glob,os
ours=set()
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    ours.add(os.path.basename(p)[:-5])

def scan_call(s,start):
    """s[start] is just after '('. Returns (end_index_after_close, args_list) or None."""
    depth=1; i=start; args=[]; cur=[]; instr=False; esc=False
    while i<len(s):
        c=s[i]
        if instr:
            cur.append(c)
            if esc: esc=False
            elif c=='\\': esc=True
            elif c=='"': instr=False
            i+=1; continue
        if c=='"': instr=True; cur.append(c); i+=1; continue
        if c=='/' and i+1<len(s) and s[i+1]=='/':
            j=s.find('\n',i); j=len(s) if j<0 else j
            cur.append(s[i:j]); i=j; continue
        if c=='/' and i+1<len(s) and s[i+1]=='*':
            j=s.find('*/',i); j=len(s) if j<0 else j+2
            cur.append(s[i:j]); i=j; continue
        if c in '({[': depth+=1
        elif c in ')}]':
            depth-=1
            if depth==0:
                args.append(''.join(cur))
                return i+1,args
        if c==',' and depth==1:
            args.append(''.join(cur)); cur=[]; i+=1; continue
        cur.append(c); i+=1
    return None

n=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    s=open(p,encoding='utf-8').read()
    out=[]; i=0; changed=False
    pat=re.compile(r'\b([A-Za-z_$][\w$]*)\.([\w$]+)\$default\(')
    while True:
        m=pat.search(s,i)
        if not m:
            out.append(s[i:]); break
        cls=m.group(1)
        res=scan_call(s,m.end())
        if res is None:
            out.append(s[i:m.end()]); i=m.end(); continue
        j,args=res
        ok = cls not in ours and cls not in ('this','super') and len(args)>=2 \
             and args[-1].strip()=='null' and re.fullmatch(r'-?\d+',args[-2].strip() or '')
        if ok:
            out.append(s[i:m.start()])
            out.append(cls+'.'+m.group(2)+'('+','.join(args[:-2])+')')
            i=j; changed=True; n+=1
        else:
            out.append(s[i:j]); i=j
    if changed: open(p,'w',encoding='utf-8').write(''.join(out))
print('rewrote',n)
