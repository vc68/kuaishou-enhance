#!/usr/bin/env python3
"""在 APK 的所有 DEX 里快速搜索类名 / 字符串（不整包解压，秒级）。
用法:
  python scan.py <douyin.apk> cls '<正则>'   # 匹配类描述符，如 '^Lcom/ss/android/ugc/aweme/feed/model/Aweme;$'
  python scan.py <douyin.apk> str '<正则>'   # 匹配字符串常量
输出每行: <dex 名> <内容>
"""
import struct, sys, zipfile, re, time

def uleb128(b, p):
    r = 0; s = 0
    while True:
        x = b[p]; p += 1
        r |= (x & 0x7f) << s
        if not (x & 0x80): break
        s += 7
    return r, p

class LightDex:
    def __init__(self, data):
        self.d = data
        (self.nstr, self.off_str) = struct.unpack_from('<II', data, 0x38)
        (self.ntype, self.off_type) = struct.unpack_from('<II', data, 0x40)
        (self.ncls, self.off_cls) = struct.unpack_from('<II', data, 0x60)
    def string_at(self, i):
        d = self.d
        off = struct.unpack_from('<I', d, self.off_str + i * 4)[0]
        p = off
        _, p = uleb128(d, p)
        e = d.index(b'\0', p)
        return d[p:e].decode('utf-8', 'replace')
    def strings(self):
        for i in range(self.nstr):
            yield self.string_at(i)
    def type_at(self, i):
        idx = struct.unpack_from('<I', self.d, self.off_type + i * 4)[0]
        return self.string_at(idx)
    def classes(self):
        for i in range(self.ncls):
            off = self.off_cls + i * 32
            cidx, acc, sup, ifa, src, ann, cdata, sv = struct.unpack_from('<IIIIIIII', self.d, off)
            yield self.type_at(cidx), acc, (self.type_at(sup) if sup != 0xffffffff else ''), src

def dex_names(z):
    return [n for n in z.namelist() if n.endswith('.dex') and '/' not in n]

if __name__ == '__main__':
    apk, mode, pat = sys.argv[1], sys.argv[2], re.compile(sys.argv[3])
    z = zipfile.ZipFile(apk)
    t0 = time.time()
    for n in dex_names(z):
        ld = LightDex(z.read(n))
        if mode == 'cls':
            for name, acc, sup, src in ld.classes():
                if pat.search(name):
                    print(n, name)
        else:
            seen = set()
            for s in ld.strings():
                if pat.search(s) and s not in seen:
                    seen.add(s)
                    print(n, repr(s))
    print('# done in %.1fs' % (time.time() - t0), file=sys.stderr)
