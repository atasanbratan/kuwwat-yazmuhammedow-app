# Appends the poems of a Word file to app/src/main/assets/poems.json, skipping ones the app already has.
# usage: python -I tools/add_docx_poems.py "<poems.docx>" app/src/main/assets/poems.json
# In the .docx a bold paragraph is a title, an empty one ends a stanza, and 2+ empty ones start an
# untitled poem, which gets its first line in quotes as the title, as the book does.
import json, re, sys, unicodedata, xml.etree.ElementTree as ET, zipfile

sys.stdout.reconfigure(encoding='utf-8')
W = '{http://schemas.openxmlformats.org/wordprocessingml/2006/main}'


def clean(s):
    # Turkish-keyboard and plain-ASCII habits -> the book's typography.
    return s.replace('İ', 'I').replace(',,', '“').replace("''", '”').replace('"', '”').strip()


def key(s):
    return re.sub(r'\W', '', unicodedata.normalize('NFD', s.lower()).replace('́', ''))


root = ET.fromstring(zipfile.ZipFile(sys.argv[1]).read('word/document.xml'))
poems, cur, blanks = [], None, 0
for p in root.iter(W + 'p'):
    runs = [r for r in p.iter(W + 'r')]
    text = clean(''.join(t.text or '' for r in runs for t in r.iter(W + 't')))
    bold = any(r.find(f'{W}rPr/{W}b') is not None for r in runs if ''.join(t.text or '' for t in r.iter(W + 't')).strip())
    if not text:
        blanks += 1
        continue
    if bold:
        cur = {'title': text, 'lines': []}
        poems.append(cur)
    elif cur is None or blanks >= 2:
        cur = {'title': '“' + text.rstrip(',.;:!?') + '”', 'lines': [text]}
        poems.append(cur)
    else:
        if blanks and cur['lines']:
            cur['lines'].append('')
        cur['lines'].append(text)
    blanks = 0

book = json.load(open(sys.argv[2], encoding='utf-8'))
seen = {key(p['text']) for p in book} | {key(p['text'].split('\n')[0]) for p in book}
added = []
for p in poems:
    assert p['lines'], p['title']
    text = '\n'.join(p['lines'])
    if key(text) in seen or key(p['lines'][0]) in seen:
        print('already in the book:', p['title'])
        continue
    seen |= {key(text), key(p['lines'][0])}
    added.append({'title': p['title'], 'text': text})

json.dump(book + added, open(sys.argv[2], 'w', encoding='utf-8'), ensure_ascii=False)
print(f'{len(poems)} poems in the file, {len(added)} added, {len(book) + len(added)} in the book')
