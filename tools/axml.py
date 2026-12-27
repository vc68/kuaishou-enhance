import struct, sys, zipfile

def parse_axml(data):
    # returns list of (depth, tag, attrs dict)
    pos = 8
    strings = []
    resids = []
    out = []
    depth = 0
    while pos < len(data):
        ctype, hsize, csize = struct.unpack_from('<HHI', data, pos)
        if csize == 0: break
        if ctype == 0x0001:  # string pool
            cnt, style_cnt, flags, str_start, style_start = struct.unpack_from('<IIIII', data, pos+8)
            utf8 = bool(flags & 0x100)
            offs = struct.unpack_from('<%dI' % cnt, data, pos+28)
            base = pos + str_start
            for o in offs:
                p = base + o
                if utf8:
                    # u8len, u16len(varint)
                    n = data[p]; p += 1
                    if n & 0x80: p += 1
                    l = data[p]; p += 1
                    if l & 0x80:
                        l = ((l & 0x7f) << 8) | data[p]; p += 1
                    strings.append(data[p:p+l].decode('utf-8', 'replace'))
                else:
                    l = struct.unpack_from('<H', data, p)[0]; p += 2
                    if l & 0x8000:
                        l = ((l & 0x7fff) << 16) | struct.unpack_from('<H', data, p)[0]; p += 2
                    strings.append(data[p:p+l*2].decode('utf-16-le', 'replace'))
        elif ctype == 0x0180:  # resource map
            n = (csize - hsize)//4
            resids = struct.unpack_from('<%dI' % n, data, pos+hsize)
        elif ctype == 0x0102:  # start element
            ns_i, name_i, attr_start, attr_size, attr_count = struct.unpack_from('<IIHHH', data, pos+16)
            tag = strings[name_i] if name_i < len(strings) else '?'
            attrs = {}
            ap = pos + 16 + attr_start
            for i in range(attr_count):
                a_ns, a_name, a_raw, a_size, a_res0, a_dtype, a_data = struct.unpack_from('<IIIHBBI', data, ap + i*attr_size)
                nm = strings[a_name] if a_name < len(strings) else '?'
                if a_dtype == 3:  # string
                    val = strings[a_data] if a_data < len(strings) else '?'
                elif a_dtype in (0x10, 0x11):  # int/hex
                    val = a_data
                elif a_dtype == 0x12:  # bool
                    val = bool(a_data)
                else:
                    val = a_raw if a_raw != -1 else a_data
                attrs[nm] = val
            out.append(('start', depth, tag, attrs))
            depth += 1
        elif ctype == 0x0103:  # end element
            depth -= 1
            out.append(('end', depth, '', {}))
        pos += csize
    return out

def dump_manifest(apk):
    z = zipfile.ZipFile(apk)
    ev = parse_axml(z.read('AndroidManifest.xml'))
    pkg = ''; vc = ''; vn = ''; label = ''
    print('='*70); print('APK:', apk)
    for kind, d, tag, attrs in ev:
        if kind == 'start' and tag == 'manifest':
            pkg = attrs.get('package',''); vc = attrs.get('versionCode',''); vn = attrs.get('versionName','')
            print(f'package={pkg} versionName={vn} versionCode={vc} compileSdk={attrs.get("compileSdkVersion")} minSdk={attrs.get("minSdkVersion")} targetSdk={attrs.get("targetSdkVersion")}')
        if kind == 'start':
            interesting = {k:v for k,v in attrs.items() if k in ('name','value','resource','exported','authorities','process')}
            if tag == 'uses-permission':
                print('  perm:', attrs.get('name'))
            elif tag == 'meta-data':
                print(f'  meta: {attrs.get("name")} = {attrs.get("value", attrs.get("resource"))}')
            elif tag in ('application','activity','service','receiver','provider'):
                nm = attrs.get('name','')
                print(f'  {tag}: {nm} {("label="+str(attrs.get("label"))) if "label" in attrs else ""} {("exported="+str(attrs.get("exported"))) if "exported" in attrs else ""}')
            elif tag == 'action':
                print('      action:', attrs.get('name'))
    return pkg, vn, vc

if __name__ == '__main__':
    for apk in sys.argv[1:]:
        dump_manifest(apk)
