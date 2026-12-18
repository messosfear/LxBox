import re,glob,os

def strip_metadata(s):
    out=[];i=0;key='@Metadata('
    while True:
        j=s.find(key,i)
        if j<0:
            out.append(s[i:]); break
        out.append(s[i:j])
        k=j+len(key); depth=1; instr=False; esc=False
        while k<len(s) and depth>0:
            c=s[k]
            if instr:
                if esc: esc=False
                elif c=='\\': esc=True
                elif c=='"': instr=False
            else:
                if c=='"': instr=True
                elif c=='(': depth+=1
                elif c==')': depth-=1
            k+=1
        while k<len(s) and s[k] in '\r\n': k+=1
        i=k
    return ''.join(out)

def param_name(sig):
    m=re.search(r'\(([^)]*)\)',sig)
    if not m: return None
    params=m.group(1).strip()
    if not params: return None
    parts=[];depth=0;cur=''
    for ch in params:
        if ch=='<':depth+=1
        elif ch=='>':depth-=1
        if ch==',' and depth==0: parts.append(cur);cur=''
        else: cur+=ch
    parts.append(cur)
    toks=parts[-1].strip().split()
    return toks[-1] if toks else None

for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    s=open(p,encoding='utf-8',errors='ignore').read()
    s=strip_metadata(s)
    s=s.replace('import kotlin.Metadata;\n','')
    # 2 backslash identifiers
    s=re.sub(r'\\(\d+)',r'_\1',s)
    # 3 Result intrinsics
    s=s.replace('kotlin.Result.constructor-impl(','KotlinResult.ok(')
    s=s.replace('kotlin.Result.box-impl(','KotlinResult.box(')
    s=s.replace('kotlin.Result.isFailure-impl(','KotlinResult.isFailure(')
    s=s.replace('kotlin.Result.isSuccess-impl(','KotlinResult.isSuccess(')
    s=s.replace('kotlin.Result.exceptionOrNull-impl(','KotlinResult.exceptionOrNull(')
    s=s.replace('Result.constructor-impl(','KotlinResult.ok(')
    s=s.replace('Result.box-impl(','KotlinResult.box(')
    s=s.replace('Result.isFailure-impl(','KotlinResult.isFailure(')
    s=s.replace('Result.isSuccess-impl(','KotlinResult.isSuccess(')
    s=s.replace('Result.exceptionOrNull-impl(','KotlinResult.exceptionOrNull(')
    s=re.sub(r'([A-Za-z0-9_$.]+)\.unbox-impl\(\)',r'\1',s)
    # 4 create/invoke
    s=s.replace('return (Continuation<Unit>)(new <anonymous constructor>($completion));','return this;')
    s=re.sub(r'return \(\(<unrepresentable>\)this\.create\([^;]*?\)\)\.invokeSuspend\(Unit\.INSTANCE\);','return this.invokeSuspend(Unit.INSTANCE);',s)
    patA=re.compile(r'(public final Continuation<Unit> create\(Object value, Continuation<\?> (\$\w+)\) \{\s*)Function2 (\w+) = new <anonymous constructor>\(\$\w+\);\s*\3\.L\$0 = value;\s*return \(Continuation<Unit>\)\3;\s*(\}\s*public final Object invoke\((.*?) p1, (Continuation[^)]*)\) \{\s*)return this\.invokeSuspend')
    s=patA.sub(lambda m: (m.group(1)+'this.L$0 = value;\n                  return this;\n               '
                +m.group(4)+'this.L$0 = p1;\n                  return this.invokeSuspend'),s)
    s=re.sub(r'return \(Continuation<Unit>\)\(new <anonymous constructor>\(\$completion\w*\)\);','return this;',s)
    # 5 set-?>
    lines=s.split('\n'); out=[]; cur=None
    for ln in lines:
        if '<set-?>' in ln:
            if 'Intrinsics.checkNotNullParameter(<set-?>' in ln and cur:
                continue
            if cur: ln=ln.replace('<set-?>',cur)
        out.append(ln)
        if '(' in ln and ')' in ln and not ln.strip().startswith('//'):
            pn=param_name(ln)
            if pn and re.match(r'^\s*(public|private|protected|static|final|synchronized|abstract|native|default|\s)*[\w<>\[\].?, ]+\s+[\w$]+\s*\(', ln):
                cur=pn
    s='\n'.join(out)
    s=s.replace('.int(','.intValue(').replace('.long(','.longValue(')
    s=re.sub(r'\bint int\(', 'int intValue(', s)
    s=re.sub(r'\blong long\(', 'long longValue(', s)
    if 'int intValue(' in s:
        s=re.sub(r'(?<![\w$.])int\(', 'intValue(', s)
    if 'long longValue(' in s:
        s=re.sub(r'(?<![\w$.])long\(', 'longValue(', s)
    # 6 resugar
    pairs=re.findall(r'^\s*([\w.$]+) (var\w+) = new \1;\s*$',s,flags=re.M)
    for typ,var in pairs:
        s=s.replace(var+'./* $VF: Unable to resugar constructor */<init>(', var+' = new '+typ+'(')
    s=re.sub(r' = new ([\w.$]+);', ';', s)
    # 7 receiver result vars -> Object
    names=set(re.findall(r'\b(?:var|[\w.$]+) (\$this\$\w*lambda\w*)\s*[;=]',s))
    for nm in names:
        s=re.sub(r'\bvar '+re.escape(nm)+r'([;=])', 'Object '+nm+r'\1', s)
        s=re.sub(r'\b[\w.$]+ (?='+re.escape(nm)+r'\s*[;=])', 'Object ', s)
        s=re.sub(r'(\b'+re.escape(nm)+r'\s*=\s*)\([^()]*\)(\w+;)', r'\1\2', s)
    # 8 method refs
    decls=dict((m.group(1), m.group(2)) for m in re.finditer(r'static final [\w.$]+ ([\w$]*\$lambda\$\d+)\(([^)]*)\)',s))
    mcls=re.search(r'public (?:final )?(?:class|abstract class) (\w+)',s)
    cls=mcls.group(1) if mcls else ''
    def mref(m):
        name=m.group(1); params=decls.get(name)
        if params is None: return m.group(0)
        args=[]
        for prm in [x.strip() for x in params.split(',') if x.strip()]:
            pn=prm.split()[-1]
            if pn=='this$0': args.append(cls+'.this')
            elif pn=='this$1': args.append(cls+'.this')
            elif pn.startswith('$'): args.append(pn[1:])
            else: args.append(pn)
        return '() -> '+name+'('+', '.join(args)+')'
    s=re.sub(r'<unrepresentable>::([\w$]*\$lambda\$\d+)', mref, s)
    # 9 field decls
    s=re.sub(r'(private (?:static )?final) <unrepresentable> (\w+) = new ([\w.$]+)\(\)', r'\1 \3 \2 = new \3()', s)
    # 10 sanitize marker identifiers
    def san(m):
        return re.sub(r'[-.]','_',m.group(0))
    s=re.sub(r'\$i\$[af]\$[A-Za-z0-9_$.\-]+', san, s)
    s=re.sub(r'\bfor \((var\d+) :', r'for (Object \1 :', s)
    s=re.sub(r'^[ \t]*(var\d+);[ \t]*\n', '', s, flags=re.M)
    if 'KotlinResult.' in s and 'import com.leadaxe.lxbox.support.KotlinResult;' not in s:
        s=re.sub(r'(package [^\n]+\n)',r'\1\nimport com.leadaxe.lxbox.support.KotlinResult;\n',s,count=1)
    open(p,'w',encoding='utf-8').write(s)
print('done')
