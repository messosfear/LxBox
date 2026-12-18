import re,glob,collections
METHOD_TYPE={'getMessage':'Throwable','getLocalizedMessage':'Throwable','printStackTrace':'Throwable',
 'getCause':'Throwable','getStackTrace':'Throwable','initCause':'Throwable','getSuppressed':'Throwable'}
txt=open('/tmp/ew.err').read()
pat=re.compile(r'^(/tmp/work/[^:]+):(\d+): error: (.*)\n([^\n]*)\n( *)\^(\n  symbol:   method (\w+)\([^\n]*)?(\n  location: variable (\S+) of type (\S+))?',re.M)
edits=collections.defaultdict(list)   # file -> (line, col, insert_text) or (line, repl_old, repl_new)
for m in pat.finditer(txt):
    f,l,msg,code,pad,_,mname,_,loc,loctype=m.groups()
    idx=int(l)-1; col=len(pad)
    if msg.startswith('cannot find symbol') and mname in METHOD_TYPE and loctype in ('Object','Continuation'):
        edits[f].append(('cast_method',idx,col,loc,METHOD_TYPE[mname]))
    elif msg.startswith('incompatible types: ') and ' cannot be converted to ' in msg:
        t2=msg.split(' cannot be converted to ')[1].strip()
        if re.fullmatch(r'[\w$.]+',t2) and t2 not in ('int','long','boolean','char','byte','short','float','double'):
            edits[f].append(('cast',idx,col,t2))
n=0
for f,items in edits.items():
    lines=open(f,encoding='utf-8').read().split('\n')
    # apply from rightmost to leftmost per line to keep columns valid
    for it in sorted(items,key=lambda x:(x[1],-x[2])):
        kind,idx,col=it[0],it[1],it[2]
        if idx>=len(lines): continue
        l=lines[idx]
        if kind=='cast_method':
            var,typ=it[3],it[4]
            new=re.sub(r'(?<![\w$.])'+re.escape(var)+r'\.', '((%s)%s).'%(typ,var), l, count=0)
            if new!=l: lines[idx]=new; n+=1
        else:
            typ=it[3]
            if col<len(l):
                lines[idx]=l[:col]+'('+typ+')'+l[col:]; n+=1
    open(f,'w',encoding='utf-8').write('\n'.join(lines))
print('edits',n)
