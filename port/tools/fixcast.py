import re,collections
KW={'throw','new','return','this','super','if','else','for','while','do','switch','case','break','continue','try','catch','finally','null','true','false','instanceof','class','int','long','boolean','char','byte','short','float','double','void','static','final','public','private','protected','abstract','synchronized','import','package','extends','implements','interface','enum','default','assert','volatile','transient','native','strictfp','const','goto','var'}
txt=open('/tmp/ew.err').read()
pat=re.compile(r'^(/tmp/work/[^:]+):(\d+): error: incompatible types: .* cannot be converted to ([\w$.]+)\n([^\n]*)\n( *)\^',re.M)
edits=collections.defaultdict(list)
for m in pat.finditer(txt):
    f,l,t2,code,pad=m.groups()
    BOX={'int':'Integer','long':'Long','boolean':'Boolean','char':'Character','byte':'Byte','short':'Short','float':'Float','double':'Double'}
    if t2=='void': continue
    if t2 in BOX: t2=BOX[t2]
    idx=int(l)-1; col=len(pad)
    edits[f].append((idx,col,t2))
n=0
for f,items in edits.items():
    lines=open(f,encoding='utf-8').read().split('\n')
    seen=set()
    for idx,col,t2 in sorted(items,key=lambda x:(x[0],-x[1])):
        if idx>=len(lines) or (idx) in seen: continue
        l=lines[idx]
        if col>=len(l): continue
        tok=re.match(r'[A-Za-z_$][\w$]*',l[col:])
        if not tok: continue
        name=tok.group(0)
        if name in KW or name[0].isupper(): continue
        pre=l[:col]
        if re.search(r'\(\s*[\w$.]+\s*\)$',pre): continue
        lines[idx]=pre+'('+t2+')'+l[col:]; seen.add(idx); n+=1
    open(f,'w',encoding='utf-8').write('\n'.join(lines))
print('casts',n)
