#!/usr/bin/env python3
"""扫描 DEX 方法注解（Retrofit @GET/@POST 等），按 value 正则匹配接口 URL。
用法: python annos.py <douyin.apk> '^/aweme/v1/search/'
输出: <dex> <类> :: <方法> | <注解类型> value = <URL>
"""
import struct, sys, zipfile, re, os
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from dex import Dex, uleb128

def read_encoded_value(d, p, strings, types):
    b = d[p]; p += 1
    vt = b & 0x1f; arg = b >> 5
    def rd():
        nonlocal p
        n = arg + 1
        raw = d[p:p+n]; p += n
        return int.from_bytes(raw, 'little')
    if vt == 0x17:
        return strings[rd()], p
    if vt == 0x18:
        return types[rd()], p
    if vt == 0x1a:
        return ('method', rd(), rd()), p
    if vt == 0x19:
        return ('field', rd(), rd()), p
    if vt == 0x1b:
        return ('enum', rd(), rd()), p
    if vt == 0x1c:
        n = rd()
        arr = []
        for _ in range(n):
            v, p = read_encoded_value(d, p, strings, types); arr.append(v)
        return arr, p
    if vt == 0x1d:
        t, v, p2 = parse_annotation(d, p, strings, types, True)
        return (t, v), p2
    if vt == 0x1e:
        return None, p
    if vt == 0x1f:
        return bool(arg), p
    return rd(), p

def parse_annotation(d, off, strings, types, with_pos=False):
    p = off
    vis = d[p]; p += 1
    tidx, p = uleb128(d, p)
    size, p = uleb128(d, p)
    vals = {}
    for _ in range(size):
        nidx, p = uleb128(d, p)
        v, p = read_encoded_value(d, p, strings, types)
        vals[strings[nidx]] = v
    if with_pos:
        return types[tidx], vals, p
    return types[tidx], vals

def method_annos(dx, class_def_off):
    d = dx.d
    class_idx, acc, sup, ifa, src, ann_off, cdata, sv = struct.unpack_from('<IIIIIIII', d, class_def_off)
    if not ann_off: return []
    p = ann_off
    class_ann, fields_size, methods_size, params_size = struct.unpack_from('<IIII', d, p)
    p += 16
    p += fields_size * 8
    out = []
    for _ in range(methods_size):
        midx, aoff = struct.unpack_from('<II', d, p); p += 8
        # annotation_set_item
        q = aoff
        n = struct.unpack_from('<I', d, q)[0]; q += 4
        for _ in range(n):
            anode = struct.unpack_from('<I', d, q)[0]; q += 4
            try:
                t, v = parse_annotation(d, anode, dx.strings, dx.types)
                out.append((midx, t, v))
            except Exception:
                pass
    return out

if __name__ == '__main__':
    apk, regex = sys.argv[1], sys.argv[2]
    pat = re.compile(regex)
    z = zipfile.ZipFile(apk)
    for dn in [n for n in z.namelist() if n.endswith('.dex') and '/' not in n]:
        dx = Dex(z.read(dn))
        for i in range(dx.class_defs_size):
            off = dx.class_defs_off + i*32
            for midx, t, v in method_annos(dx, off):
                for k, val in v.items():
                    if isinstance(val, str) and pat.search(val):
                        cname, mname = dx.methods[midx]
                        print(dn, cname, '::', mname, '|', t, k, '=', val)
