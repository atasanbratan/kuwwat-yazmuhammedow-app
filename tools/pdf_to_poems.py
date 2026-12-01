# Converts the book PDF into app/src/main/assets/poems.json.
# usage: python -I tools/pdf_to_poems.py "<book.pdf>" app/src/main/assets/poems.json
import sys,re,json,unicodedata
sys.stdout.reconfigure(encoding='utf-8')
from pypdf import PdfReader
r=PdfReader(sys.argv[1])
def norm(s): return re.sub(r'[^\w]','',unicodedata.normalize('NFC',s).lower())
isnum=lambda l: re.fullmatch(r'\s*\d+\s*',l)
def page_lines(pno):
    """lines of page with a 'gap before' flag from y coordinates"""
    ys=[]
    def v(text,cm,tm,fd,fs):
        if text.strip() and not isnum(text): ys.append(round(tm[5]*cm[3]+cm[5],1))
    txt=r.pages[pno-1].extract_text(visitor_text=v)
    lines=[l.rstrip() for l in txt.splitlines() if l.strip() and not isnum(l)]
    dy=[]
    for y in ys:
        if not dy or abs(dy[-1]-y)>3: dy.append(y)

    if len(dy)!=len(lines): return [(l,False) for l in lines],False
    out=[]
    for i,l in enumerate(lines):
        out.append((l, i>0 and (dy[i-1]-dy[i])>20))
    return out,True
toc=[]
for pg in r.pages[213:218]:
    for line in (pg.extract_text() or '').splitlines():
        m=re.match(r'^(.*?)\s*\.{3,}\s*(\d+)\s*$',line.strip())
        if m: toc.append((m.group(1).strip(),int(m.group(2))))
bypage={}
for t,p in toc: bypage.setdefault(p,[]).append(t)
out=[]; cur=None; bad=[]
for pno in range(5,213):
    lines,ok=page_lines(pno)
    if not ok: bad.append(pno)
    titles=bypage.get(pno,[]); ti=0; i=0; first=True
    while i<len(lines):
        l,gap=lines[i]
        if ti<len(titles):
            nt=norm(titles[ti]); one=norm(l); two=one+(norm(lines[i+1][0]) if i+1<len(lines) else '')
            if one==nt or two==nt:
                cur={'title':titles[ti],'page':pno,'lines':[]}; out.append(cur); ti+=1
                i+= 1 if one==nt else 2; first=False; continue
        if cur is not None:
            if (gap or first) and cur['lines'] and cur['lines'][-1]!='': cur['lines'].append('')
            cur['lines'].append(l.strip())
        first=False; i+=1
    assert ti==len(titles),(pno,titles)
for p in out:
    while p['lines'] and p['lines'][-1]=='': p['lines'].pop()
    while p['lines'] and p['lines'][0]=='': p['lines'].pop(0)
print('poems',len(out),'pages w/o y-match',bad)
assert len(out)==len(toc) and all(p['lines'] for p in out)
json.dump([{"title":p["title"],"text":"\n".join(p["lines"])} for p in out],open(sys.argv[2],"w",encoding="utf-8"),ensure_ascii=False)
