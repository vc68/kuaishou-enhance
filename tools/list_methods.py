#!/usr/bin/env python3
"""Fast-ish lister: class<TAB>method names, filtered by classname regex."""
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
        (self.nfield, self.off_field) = struct.unpack_from('<II', data, 0x50)
        (self.nmeth, self.off_meth) = struct.unpack_from('<II', data, 0x58)
        (self.ncls, self.off_cls) = struct.unpack_from('<II', data, 0x60)
        self._s = {}
    def string_at(self, i):
        v = self._s.get(i)
        if v is not None: return v
        d = self.d
        off = struct.unpack_from('<I', d, self.off_str + i * 4)[0]
        p = off
        _, p = uleb128(d, p)
        e = d.index(b'\0', p)
        v = d[p:e].decode('utf-8', 'replace')
        self._s[i] = v
        return v
    def type_at(self, i):
        return self.string_at(struct.unpack_from('<I', self.d, self.off_type + i * 4)[0])
    def method_name(self, i):
        idx = struct.unpack_from('<HHI', self.d, self.off_meth + i * 8)[2]
        return self.string_at(idx)
    def method_cls(self, i):
        idx = struct.unpack_from('<HHI', self.d, self.off_meth + i * 8)[0]
        return self.type_at(idx)

if __name__ == '__main__':
    apk = sys.argv[1]
    pat = re.compile(sys.argv[2])
    z = zipfile.ZipFile(apk)
    for n in [x for x in z.namelist() if x.endswith('.dex') and '/' not in x]:
        ld = LightDex(z.read(n))
        d = ld.d
        for i in range(ld.ncls):
            off = ld.off_cls + i * 32
            cidx, acc, sup, ifa, src, ann, cdata, sv = struct.unpack_from('<IIIIIIII', d, off)
            name = ld.type_at(cidx)
            if not pat.search(name): continue
            methods = []
            if cdata:
                p = cdata
                sf, p = uleb128(d, p); inf, p = uleb128(d, p); dm, p = uleb128(d, p); vm, p = uleb128(d, p)
                for _ in range(sf): _, p = uleb128(d, p); _, p = uleb128(d, p)
                for _ in range(inf): _, p = uleb128(d, p); _, p = uleb128(d, p)
                idx = 0
                for _ in range(dm):
                    diff, p = uleb128(d, p); a, p = uleb128(d, p); c, p = uleb128(d, p)
                    idx += diff
                    methods.append(ld.method_name(idx))
                idx = 0
                for _ in range(vm):
                    diff, p = uleb128(d, p); a, p = uleb128(d, p); c, p = uleb128(d, p)
                    idx += diff
                    methods.append(ld.method_name(idx))
            supn = ld.type_at(sup) if sup != 0xffffffff else ''
            print('%s\t%s\t%s\t%s' % (n, name, supn, ','.join(methods)))
