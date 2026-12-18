import re,glob

def strip_metadata(s):
    out=[];i=0
    key='@Metadata('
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

for p in glob.glob('/tmp/work/**/*.java',recursive=True):
    s=open(p,encoding='utf-8',errors='ignore').read()
    s=strip_metadata(s)
    s=re.sub(r'\\(\d+)',r'_\1',s)
    s=s.replace('import kotlin.Metadata;\n','')
    s=s.replace('Result.constructor-impl(','KotlinResult.ok(')
    s=s.replace('Result.box-impl(','KotlinResult.box(')
    s=s.replace('Result.isFailure-impl(','KotlinResult.isFailure(')
    s=s.replace('Result.isSuccess-impl(','KotlinResult.isSuccess(')
    s=s.replace('Result.exceptionOrNull-impl(','KotlinResult.exceptionOrNull(')
    s=re.sub(r'([A-Za-z0-9_$.]+)\.unbox-impl\(\)',r'\1',s)
    s=s.replace('return (Continuation<Unit>)(new <anonymous constructor>($completion));','return this;')
    s=re.sub(r'return \(\(<unrepresentable>\)this\.create\([^;]*?\)\)\.invokeSuspend\(Unit\.INSTANCE\);','return this.invokeSuspend(Unit.INSTANCE);',s)
    if 'KotlinResult.' in s and 'import com.leadaxe.lxbox.support.KotlinResult;' not in s:
        s=re.sub(r'(package [^\n]+\n)',r'\1\nimport com.leadaxe.lxbox.support.KotlinResult;\n',s,count=1)
    open(p,'w',encoding='utf-8').write(s)
print('ok')
