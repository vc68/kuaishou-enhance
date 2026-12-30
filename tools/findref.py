#!/usr/bin/env python3
"""查找「谁调用了某方法」：findref.py <apk> <dex|all> <类正则> <方法正则>
在指定 DEX（或 all=全部 DEX）里扫描 invoke-* 指令引用的方法，输出调用方类名。
用来定位「某个功能（如双击点赞 x8 / seekTo）到底从哪个类进」。
用法:
  python3 tools/findref.py ks.apk all '^Lst8/a;$' '^x8$'
  python3 tools/findref.py ks.apk classes9.dex '^Lcom/kwai/video/wayne/player/main/WaynePlayer;$' '^(start|pause|seekTo)$'
"""
import sys, zipfile, re, struct, os
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from dex import Dex, uleb128

def uleb(b, p):
    r = 0; s = 0
    while True:
        x = b[p]; p += 1
        r |= (x & 0x7f) << s
        if not (x & 0x80): break
        s += 7
    return r, p

def scan_dex(name, data, cre, mre):
    dx = Dex(data); d = dx.d
    targets = {}
    for i, (c, m) in enumerate(dx.methods):
        if cre.search(c) and mre.search(m):
            targets[i] = (c, m)
    if not targets:
        return
    print('# %s targets: %s' % (name, sorted(set(targets.values()))[:20]))
    for i in range(dx.class_defs_size):
        off = dx.class_defs_off + i * 32
        class_idx, acc, sup, ifa, src, ann, cdata_off, sv = struct.unpack_from('<IIIIIIII', d, off)
        if not cdata_off: continue
        p = cdata_off
        sf, p = uleb128(d, p); inf, p = uleb128(d, p); dm, p = uleb128(d, p); vm, p = uleb128(d, p)
        for _ in range(sf): _, p = uleb128(d, p); _, p = uleb128(d, p)
        for _ in range(inf): _, p = uleb128(d, p); _, p = uleb128(d, p)
        for cnt in (dm, vm):
            midx = 0
            for _ in range(cnt):
                diff, p = uleb128(d, p); a, p = uleb128(d, p); code_off, p = uleb128(d, p)
                midx += diff
                if not code_off: continue
                insns_size = struct.unpack_from('<I', d, code_off + 12)[0]
                base = code_off + 16
                for k in range(insns_size):
                    w = struct.unpack_from('<H', d, base + k * 2)[0]
                    op = w & 0xff
                    # invoke-kind: 0x6e-0x72, 0x74-0x78 (35c/3rc both 3 units, method@+1 unit)
                    if 0x6e <= op <= 0x72 or 0x74 <= op <= 0x78:
                        if k + 1 < insns_size:
                            idx = struct.unpack_from('<H', d, base + (k + 1) * 2)[0]
                            if idx in targets:
                                print('%s\t%s\t-> %s.%s (op=0x%02x)' % (name, dx.types[class_idx], targets[idx][0], targets[idx][1], op))

if __name__ == '__main__':
    apk, which, cr, mr = sys.argv[1], sys.argv[2], sys.argv[3], sys.argv[4]
    cre = re.compile(cr); mre = re.compile(mr)
    z = zipfile.ZipFile(apk)
    names = [n for n in z.namelist() if n.endswith('.dex') and '/' not in n]
    if which != 'all':
        names = [which]
    for n in names:
        scan_dex(n, z.read(n), cre, mre)
