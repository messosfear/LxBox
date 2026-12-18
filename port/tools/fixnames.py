import re,glob,collections,os
WORK='/tmp/work'
def method_span(lines,idx):
    for i in range(idx,-1,-1):
        t=lines[i].strip()
        if t.endswith('{') and re.search(r'\([^;]*\)\s*\{$',t) and not re.match(r'^(if|for|while|switch|try|catch|else|do|synchronized)\b',t) and ' new ' not in t:
            depth=0
            for j in range(i,len(lines)):
                depth+=lines[j].count('{')-lines[j].count('}')
                if depth<=0: return i,j
            return i,len(lines)-1
    return 0,len(lines)-1
def scope(lines,idx):
    st,en=method_span(lines,idx)
    names=set(); static=bool(re.search(r'\bstatic\b',lines[st]))
    for j in range(st,en+1):
        for m in re.finditer(r'\b([A-Za-z_$][\w$]*)\s*(?:=|;)',lines[j]): names.add(m.group(1))
        for m in re.finditer(r'(?:^|[;,({]\s*)(?:final\s+)?[\w$.<>\[\], ?]+\s+([A-Za-z_$][\w$]*)\s*[,)=;]',lines[j]): names.add(m.group(1))
    return names,static
txt=open('/tmp/ew.err').read()
pat=re.compile(r'^(/tmp/work/[^:]+):(\d+): error: cannot find symbol\n([^\n]*)\n( *)\^\n  symbol:   variable (\S+)\n(?:  location: ([^\n]*)\n)?',re.M)
jobs=collections.defaultdict(list)
for m in pat.finditer(txt):
    f,l,code,pad,name,loc=m.groups()
    jobs[f].append((int(l),len(pad),name))
n=0;left=[]
for f,items in jobs.items():
    lines=open(f,encoding='utf-8').read().split('\n')
    text='\n'.join(lines)
    fields=set(re.findall(r'^\s*(?:public|private|protected|static|final|volatile|transient|\s)+[\w$.<>\[\], ?]+\s+([A-Za-z_$][\w$]*)\s*(?:=|;)',text,re.M))
    seen=set()
    for l,col,name in sorted(items,key=lambda x:(x[0],-x[1])):
        i=l-1
        if i>=len(lines) or (i,name) in seen: continue
        sc,static=scope(lines,i)
        cand=None
        if name=='this$0' and not static: cand='this'
        elif name.startswith('$') and name[1:] in sc: cand=name[1:]
        elif name.startswith('$') and name[1:] in fields: cand='this.'+name[1:]
        elif name in fields: cand='this.'+name
        if not cand: left.append((f,l,name)); continue
        lines[i]=re.sub(r'(?<![\w$.])'+re.escape(name)+r'\b',cand,lines[i])
        seen.add((i,name)); n+=1
    open(f,'w',encoding='utf-8').write('\n'.join(lines))
print('renamed',n,'left',len(left))
for x in left[:12]: print(x)
