import re,collections
METHOD_TYPE={'getMessage':'Throwable','getLocalizedMessage':'Throwable','printStackTrace':'Throwable','getCause':'Throwable','getStackTrace':'Throwable','initCause':'Throwable','getSuppressed':'Throwable'}
txt=open('/tmp/ew.err').read()
pat=re.compile(r'^(/tmp/work/[^:]+):(\d+): error: cannot find symbol\n([^\n]*)\n( *)\^(\n  symbol:   method (\w+)\([^\n]*)?(\n  location: variable (\S+) of type (\S+))?',re.M)
n=0
for m in pat.finditer(txt):
    f,l,code,pad,_,mname,_,loc,loctype=m.groups()
    if mname not in METHOD_TYPE or loctype not in ('Object','Continuation'): continue
    idx=int(l)-1
    lines=open(f,encoding='utf-8').read().split('\n')
    if idx>=len(lines): continue
    new=re.sub(r'(?<![\w$.])'+re.escape(loc)+r'\.', '((%s)%s).'%(METHOD_TYPE[mname],loc), lines[idx])
    if new!=lines[idx]:
        lines[idx]=new; open(f,'w',encoding='utf-8').write('\n'.join(lines)); n+=1
print('mcasts',n)
