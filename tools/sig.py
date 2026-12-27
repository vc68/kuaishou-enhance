#!/usr/bin/env python3
"""转储某个类的字段/方法签名（不依赖 jadx，适合混淆类/大类的快速查看）。
用法: python sig.py <douyin.apk> <classesN.dex> 'Lcom/example/Foo;'
"""
import zipfile, sys, struct, os
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from dex import Dex, uleb128

def proto_str(dx, pidx):
    d = dx.d
    _, ret, params_off = struct.unpack_from('<III', d, dx.proto_ids_off + pidx * 12)
    ps = []
    if params_off:
        n = struct.unpack_from('<I', d, params_off)[0]
        for k in range(n):
            ps.append(dx.types[struct.unpack_from('<H', d, params_off + 4 + k * 2)[0]])
    return '(' + ''.join(ps) + ')' + dx.types[ret]

def dump_class(z, dn, cls, show_fields=True):
    dx = Dex(z.read(dn))
    for i in range(dx.class_defs_size):
        off = dx.class_defs_off + i * 32
        cidx, acc, sup, ifa, src, ann, cdata, sv = struct.unpack_from('<IIIIIIII', dx.d, off)
        if dx.types[cidx] != cls:
            continue
        print('CLASS', cls, 'super', dx.types[sup] if sup != 0xffffffff else '')
        p = cdata
        sf, p = uleb128(dx.d, p); inf, p = uleb128(dx.d, p); dm, p = uleb128(dx.d, p); vm, p = uleb128(dx.d, p)
        for kind, cnt in (('static', sf), ('inst', inf)):
            idx = 0
            for _ in range(cnt):
                diff, p = uleb128(dx.d, p); a, p = uleb128(dx.d, p); idx += diff
                fc, ft, fn = struct.unpack_from('<HHI', dx.d, dx.field_ids_off + idx * 8)
                if show_fields:
                    print('  field', kind, dx.types[ft], dx.strings[fn])
        for kind, cnt in (('direct', dm), ('virtual', vm)):
            idx = 0
            for _ in range(cnt):
                diff, p = uleb128(dx.d, p); a, p = uleb128(dx.d, p); code, p = uleb128(dx.d, p)
                idx += diff
                c, pidx, nidx = struct.unpack_from('<HHI', dx.d, dx.method_ids_off + idx * 8)
                print(f'  {kind:7s} {dx.strings[nidx]}{proto_str(dx, pidx)}' + ('' if code else '  [abstract]'))

if __name__ == '__main__':
    apk, dn, cls = sys.argv[1], sys.argv[2], sys.argv[3]
    dump_class(zipfile.ZipFile(apk), dn, cls)
