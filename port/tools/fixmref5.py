import re,sys,glob
WORK='/tmp/work'
exec(open('/tmp/fixmref4.py').read().split("MREF=re.compile")[0].replace("WORK='/tmp/work'",""))
def params_any(name):
    for p in glob.glob(WORK+'/**/*.java',recursive=True):
        s=open(p,encoding='utf-8').read()
        for m in re.finditer(r'(?:static|public|private|protected)[^;{}()]{0,200}?\b'+re.escape(name)+r'\s*\(',s):
            i=m.end(); depth=1; j=i
            while j<len(s) and depth>0:
                if s[j]=='(': depth+=1
                elif s[j]==')': depth-=1
                j+=1
            inner=s[i:j-1]; args=[];cur='';d=0
            for ch in inner:
                if ch in '<([': d+=1
                elif ch in '>)]': d-=1
                if ch==',' and d==0: args.append(cur); cur=''
                else: cur+=ch
            if cur.strip(): args.append(cur)
            names=[a.split()[-1].strip() for a in args if a.strip()]
            return names
    return None
MREF=re.compile(r'\b([A-Za-z_$][\w$.]*)::([A-Za-z_$][\w$]*)')
n=0;bad=[]
for p in glob.glob(WORK+'/**/*.java',recursive=True):
    text=open(p,encoding='utf-8').read()
    if '::' not in text: continue
    lines=text.split('\n'); fields=class_fields(text); ch=False
    for i,l in enumerate(lines):
        for m in MREF.finditer(l):
            tok,cls,meth=m.group(0),m.group(1),m.group(2)
            ps=params_any(meth)
            if not ps: bad.append((p,i+1,tok)); continue
            names,ms=scope_names(lines,i)
            inscope=names|fields
            is_static=bool(re.search(r'\bstatic\b',lines[ms]))
            k=len(ps); cap=[]
            for a in ps:
                nm=a.split()[-1]
                if nm=='this$0' or nm in inscope: k-=1; cap.append(nm)
                else: break
            if k<0: bad.append((p,i+1,tok)); continue
            args=[('this$0' if is_static else 'this') if c=='this$0' else c for c in cap]+['p%d'%j for j in range(k)]
            lam=('('+', '.join('p%d'%j for j in range(k))+')' if k else '()')+' -> '+cls+'.'+meth+'('+', '.join(args)+')'
            lines[i]=lines[i].replace(tok,lam,1); ch=True; n+=1
    if ch: open(p,'w',encoding='utf-8').write('\n'.join(lines))
print('converted',n,'bad',len(bad))
for b in bad[:10]: print(b)
