import re,sys,collections

def depth_map(lines):
    d=0; out=[]
    for l in lines:
        l2=re.sub(r'"(\\.|[^"\\])*"','""',l); l2=re.sub(r'//.*','',l2)
        out.append(d)
        d+=l2.count('{')-l2.count('}')
    return out

MEM=re.compile(r'^\s*(?:@\w+\s+)*(?:public|private|protected|static|final|synchronized|abstract|native|\s)*[\w<>\[\].?,\s]+[\s(][\w$]+\([^;{]*\)\s*\{$')
def find_method(lines,dm,idx):
    for i in range(idx,-1,-1):
        t=lines[i].strip()
        if not t.endswith('{'): continue
        if '=' in t.split('(')[0]: continue
        if re.search(r'\([^;]*\)\s*\{$',t) and not t.startswith('if') and not t.startswith('for') and not t.startswith('while') and not t.startswith('switch') and not t.startswith('try') and not t.startswith('catch') and not t.startswith('else') and not t.startswith('}') and ' new ' not in t:
            return i
    return None

def apply(fixmap):
    # fixmap: {(file,line,var): type}
    byfile=collections.defaultdict(dict)
    for (f,l,v),t in fixmap.items(): byfile[f][(l,v)]=t
    for f,items in byfile.items():
        lines=open(f,encoding='utf-8').read().split('\n')
        dm=depth_map(lines)
        ins=collections.defaultdict(set)
        for (l,v),t in items.items():
            idx=l-1
            if idx>=len(lines): continue
            mi=find_method(lines,dm,idx)
            if mi is None: continue
            # skip if already declared in method
            seg='\n'.join(lines[mi:idx+1])
            if re.search(r'(?:^|[\s;(])[\w<>\[\].?, ]+\s+'+re.escape(v)+r'\s*(?:=|;)',seg): continue
            ins[mi].add((t,v))
        if not ins: continue
        out=[]
        for i,l in enumerate(lines):
            out.append(l)
            if i in ins:
                indent=re.match(r'^\s*',l).group(0)+'   '
                for t,v in sorted(ins[i]):
                    out.append(indent+t+' '+v+' = '+('null' if t not in ('int','long','double','float','boolean','char','short','byte') else {'int':'0','long':'0L','double':'0.0','float':'0.0f','boolean':'false','char':'0','short':'0','byte':'0'}[t])+';')
        open(f,'w',encoding='utf-8').write('\n'.join(out))
        print('patched',f,len(ins))

if __name__=='__main__':
    txt=open('/tmp/ew.err').read()
    blocks=re.findall(r'^(/tmp/work/[^:]+):(\d+): error: cannot find symbol\n([^\n]*)\n( *)\^\n(?:  symbol: *(class|variable) *(\S+)\n)?',txt,re.M)
    fix={}
    for f,l,code,pad,kind,sym in blocks:
        idx=int(l)-1
        col=len(pad)
        m=re.match(r'[A-Za-z_$][\w$]*',code[col:])
        if not m: continue
        name=m.group(0)
        if kind=='class' or (kind is None and name[:1].isupper()): continue
        if name in {'new','class','int','long','return','if','else','for','while','do','switch','case','break','continue','try','catch','finally','throw','this','super','null','true','false','void','static','final','public','private','protected','instanceof','extends','implements','import','package','interface','enum','abstract','synchronized','volatile','transient','native','strictfp','assert','default','byte','short','char','float','double','boolean','const','goto'}: continue
        fix[(f,idx,name)]='Object'
    print('groups',len(fix))
    apply(fix)
