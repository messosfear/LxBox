import re,sys,glob,os,collections,subprocess,shutil
MREF=re.compile(r'\b([A-Za-z_$][\w$.]*)::([A-Za-z_$][\w$]*)')
WORK='/tmp/work'
def probe():
    shutil.rmtree('/tmp/work_bak',ignore_errors=True)
    shutil.copytree(WORK,'/tmp/work_bak')
    sites=[]
    for p in glob.glob(WORK+'/**/*.java',recursive=True):
        s=open(p,encoding='utf-8').read()
        lines=s.split('\n'); ch=False
        for i,l in enumerate(lines):
            for m in MREF.finditer(l):
                sites.append((p,i+1,m.group(0),m.group(1),m.group(2)))
                lines[i]=lines[i].replace(m.group(0),'(0)',1)
                ch=True
        if ch: open(p,'w',encoding='utf-8').write('\n'.join(lines))
    import json
    json.dump(sites,open('/tmp/mref_sites.json','w'))
    print('probed',len(sites))
def apply():
    import json
    sites=json.load(open('/tmp/mref_sites.json'))
    txt=open('/tmp/ew.err').read()
    exp={}
    for m in re.finditer(r'^(/tmp/work/[^:]+):(\d+): error: incompatible types: .*? cannot be converted to ([^\n]+)\n',txt,re.M):
        exp[(m.group(1),int(m.group(2)))]=m.group(3).strip()
    def base(t):
        t=re.sub(r'@[\w$.]+\s*','',t).strip()
        t=t.split('<')[0].strip()
        return t
    types=sorted({base(t) for t in exp.values()})
    arity={}
    inp='\n'.join(t for t in types if re.fullmatch(r'[A-Za-z_$][\w$]*(\.[A-Za-z_$][\w$]*)*',t))
    if inp:
        cp='/tmp/helper:'+open('/tmp/cp.txt').read().strip().split(':/workspace/project/LxBox/app/build/app/tmp/kotlin-classes/debug')[0]
        out=subprocess.run(['java','-cp',cp,'SamArity'],input=inp,capture_output=True,text=True).stdout
        for l in out.split('\n'):
            if '\t' in l:
                k,v=l.split('\t'); arity[k]=v
    params={}
    for p in glob.glob(WORK+'/**/*.java',recursive=True):
        s2=open(p,encoding='utf-8').read()
        for m in re.finditer(r'^\s*(?:public|private|protected)?\s*static\s+(?:final\s+)?[\w<>\[\].?,\s]+? ([\w$]+)\(([^)]*)\)\s*\{',s2,re.M):
            name=m.group(1); args=[a.strip() for a in m.group(2).split(',') if a.strip()]
            names=[a.split()[-1] for a in args]
            params.setdefault(name,names)
    n=0; skipped=0
    byfile=collections.defaultdict(list)
    for p,line,tok,cls,meth in sites:
        t=exp.get((p,line))
        if not t: skipped+=1; continue
        byfile[p].append((line,tok,cls,meth,t))
    for p,items in byfile.items():
        bak='/tmp/work_bak/'+os.path.relpath(p,WORK)
        lines=open(bak,encoding='utf-8').read().split('\n')
        for line,tok,cls,meth,t in items:
            i=line-1
            if i>=len(lines) or tok not in lines[i]: continue
            k=None
            bt=re.sub(r'@[\w$.]+\s*','',t).split('<')[0].strip()
            fm=re.fullmatch(r'Function(\d)',bt)
            if fm: k=int(fm.group(1))
            else: k=arity.get(bt)
            if k is None or k=='-1' or k=='ERR': continue
            k=int(k)
            ps=params.get(meth)
            if ps is None: continue
            if len(ps)<k: continue
            captured=ps[:len(ps)-k]
            args=['this' if c=='this$0' else c for c in captured]+['p%d'%j for j in range(k)]
            lam=('('+', '.join('p%d'%j for j in range(k))+')' if k else '()')+' -> '+cls+'.'+meth+'('+', '.join(args)+')'
            lines[i]=lines[i].replace(tok,lam,1)
            n+=1
        open(p,'w',encoding='utf-8').write('\n'.join(lines))
    print('applied',n,'skipped',skipped)
if __name__=='__main__':
    {'probe':probe,'apply':apply}[sys.argv[1]]()
