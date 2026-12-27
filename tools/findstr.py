#!/usr/bin/env python3
"""在指定 DEX 里找出「哪个方法引用了某条字符串」（const-string 字节码匹配）。
用法: python findstr.py <douyin.apk> <classesN.dex> '<字符串正则>'
"""
import sys, zipfile, re, os, struct, struct
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from dex import Dex, uleb128

def users(dx, target_indices):
    d = dx.d
    hits = []
    for i in range(dx.class_defs_size):
        off = dx.class_defs_off + i * 32
        class_idx, acc, sup, ifa, src, ann, cdata_off, sv = struct.unpack_from('<IIIIIIII', d, off)
        if not cdata_off:
            continue
        p = cdata_off
        sf, p = uleb128(d, p); inf, p = uleb128(d, p); dm, p = uleb128(d, p); vm, p = uleb128(d, p)
        for _ in range(sf): _, p = uleb128(d, p); _, p = uleb128(d, p)
        for _ in range(inf): _, p = uleb128(d, p); _, p = uleb128(d, p)
        for cnt in (dm, vm):
            midx = 0
            for _ in range(cnt):
                diff, p = uleb128(d, p); a, p = uleb128(d, p); code_off, p = uleb128(d, p)
                midx += diff
                if not code_off:
                    continue
                insns_size = struct.unpack_from('<I', d, code_off + 12)[0]
                start = code_off + 16
                insns = d[start:start + insns_size * 2]
                found = [si for si in target_indices if struct.pack('<I', si) in insns]
                if found:
                    cname = dx.types[class_idx]
                    mname = dx.methods[midx][1] if midx < len(dx.methods) else '?'
                    hits.append((cname, mname, [dx.strings[x] for x in found]))
    return hits

if __name__ == '__main__':
    apk, dexname, regex = sys.argv[1], sys.argv[2], sys.argv[3]
    z = zipfile.ZipFile(apk)
    dx = Dex(z.read(dexname))
    pat = re.compile(regex)
    idxs = {i for i, s in enumerate(dx.strings) if pat.search(s)}
    print('matched strings:', [dx.strings[i] for i in sorted(idxs)][:20])
    for c, m, ss in users(dx, idxs):
        print(f'{c} :: {m}  -> {ss}')
