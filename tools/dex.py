import struct, sys, zipfile, io

def uleb128(b, p):
    r = 0; s = 0
    while True:
        x = b[p]; p += 1
        r |= (x & 0x7f) << s
        if not (x & 0x80): break
        s += 7
    return r, p

class Dex:
    def __init__(self, data):
        self.d = data
        d = data
        (self.string_ids_size, self.string_ids_off) = struct.unpack_from('<II', d, 0x38)
        (self.type_ids_size, self.type_ids_off) = struct.unpack_from('<II', d, 0x40)
        (self.proto_ids_size, self.proto_ids_off) = struct.unpack_from('<II', d, 0x48)
        (self.field_ids_size, self.field_ids_off) = struct.unpack_from('<II', d, 0x50)
        (self.method_ids_size, self.method_ids_off) = struct.unpack_from('<II', d, 0x58)
        (self.class_defs_size, self.class_defs_off) = struct.unpack_from('<II', d, 0x60)
        self.strings = []
        for i in range(self.string_ids_size):
            off = struct.unpack_from('<I', d, self.string_ids_off + i*4)[0]
            p = off
            _, p = uleb128(d, p)
            e = d.index(b'\0', p)
            self.strings.append(d[p:e].decode('utf-8', 'replace'))
        self.types = []
        for i in range(self.type_ids_size):
            idx = struct.unpack_from('<I', d, self.type_ids_off + i*4)[0]
            self.types.append(self.strings[idx])
        self.methods = []
        for i in range(self.method_ids_size):
            c, p, n = struct.unpack_from('<HHI', d, self.method_ids_off + i*8)
            self.methods.append((self.types[c], self.strings[n]))
        self.fields = []
        for i in range(self.field_ids_size):
            c, t, n = struct.unpack_from('<HHI', d, self.field_ids_off + i*8)
            self.fields.append((self.types[c], self.strings[n]))

    def classes(self):
        d = self.d
        res = []
        for i in range(self.class_defs_size):
            off = self.class_defs_off + i*32
            class_idx, access, super_idx, ifaces, src, ann, cdata_off, sv = struct.unpack_from('<IIIIIIII', d, off)
            name = self.types[class_idx]
            supername = self.types[super_idx] if super_idx != 0xffffffff else ''
            meths = []
            if cdata_off:
                p = cdata_off
                sf, p = uleb128(d, p); inf, p = uleb128(d, p); dm, p = uleb128(d, p); vm, p = uleb128(d, p)
                idx = 0
                for _ in range(sf): _, p = uleb128(d, p); _, p = uleb128(d, p); idx += 1
                idx = 0
                for _ in range(inf): _, p = uleb128(d, p); _, p = uleb128(d, p); idx += 1
                idx = 0
                for _ in range(dm):
                    diff, p = uleb128(d, p); acc, p = uleb128(d, p); code, p = uleb128(d, p)
                    idx += diff
                    if idx < len(self.methods): meths.append(self.methods[idx][1])
                idx = 0
                for _ in range(vm):
                    diff, p = uleb128(d, p); acc, p = uleb128(d, p); code, p = uleb128(d, p)
                    idx += diff
                    if idx < len(self.methods): meths.append(self.methods[idx][1])
            res.append((name, supername, meths))
        return res

def load_apk_dex(apk):
    z = zipfile.ZipFile(apk)
    out = []
    for n in sorted(z.namelist()):
        if n.endswith('.dex') and '/' not in n:
            out.append((n, Dex(z.read(n))))
    return z, out

if __name__ == '__main__':
    cmd = sys.argv[1]
    apk = sys.argv[2]
    z, dexes = load_apk_dex(apk)
    if cmd == 'classes':
        pat = sys.argv[3] if len(sys.argv) > 3 else ''
        for n, dx in dexes:
            for name, sup, meths in dx.classes():
                if pat in name:
                    print(name, '  [%d methods]' % len(meths))
    elif cmd == 'methods':
        pat = sys.argv[3]
        for n, dx in dexes:
            for name, sup, meths in dx.classes():
                if pat in name:
                    print(name, ':', ', '.join(meths))
    elif cmd == 'strings':
        pat = sys.argv[3]
        seen = set()
        for n, dx in dexes:
            for s in dx.strings:
                if pat.lower() in s.lower() and s not in seen:
                    seen.add(s); print(s)
