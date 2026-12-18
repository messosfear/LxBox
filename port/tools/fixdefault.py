import re,glob,os
ours=set()
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    ours.add(os.path.basename(p)[:-5])
def split_args(s):
    args=[];depth=0;cur=''
    instr=False;esc=False
    for ch in s:
        if instr:
            cur+=ch
            if esc: esc=False
            elif ch=='\\': esc=True
            elif ch=='"': instr=False
            continue
        if ch=='"': instr=True; cur+=ch; continue
        if ch in '<([': depth+=1
        elif ch in '>)]': depth-=1
        if ch==',' and depth==0: args.append(cur); cur=''
        else: cur+=ch
    if cur.strip(): args.append(cur)
    return args
n=0
for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    s=open(p,encoding='utf-8').read(); out=[]; i=0; changed=False
    while True:
        m=re.compile(r'\b([A-Za-z_$][\w$]*)\.([\w$]+)\$default\(').search(s,i)
        if not m: out.append(s[i:]); break
        cls=m.group(1)
        if cls in ours or cls in ('this','super'):
            out.append(s[i:m.end()]); i=m.end(); continue
        # find matching close paren
        j=m.end(); depth=1; instr=False; esc=False
        while j<len(s) and depth>0:
            ch=s[j]
            if instr:
                if esc: esc=False
                elif ch=='\\': esc=True
                elif ch=='"': instr=False
            else:
                if ch=='"': instr=True
                elif ch=='(': depth+=1
                elif ch==')': depth-=1
            j+=1
        inner=s[m.end():j-1]
        if any(c in inner for c in ';{}//'):
            out.append(s[i:j]); i=j; continue
        args=split_args(inner)
        if len(args)>=2:
            args=args[:-2]
            out.append(s[i:m.start()])
            out.append(cls+'.'+m.group(2)+'('+','.join(args)+')')
            i=j; changed=True; n+=1
        else:
            out.append(s[i:j]); i=j
    if changed: open(p,'w',encoding='utf-8').write(''.join(out))
print('rewrote',n)
