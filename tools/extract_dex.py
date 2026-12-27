#!/usr/bin/env python3
"""从抖音 APK 里解出所有顶层 classesN.dex 到指定目录。
用法: python extract_dex.py <douyin.apk> <out_dir>
"""
import sys, os, zipfile

def main():
    apk, outdir = sys.argv[1], sys.argv[2]
    os.makedirs(outdir, exist_ok=True)
    z = zipfile.ZipFile(apk)
    n = 0
    for name in z.namelist():
        if name.endswith('.dex') and '/' not in name:
            with open(os.path.join(outdir, name), 'wb') as f:
                f.write(z.read(name))
            n += 1
    print('extracted', n, 'dex files to', outdir)

if __name__ == '__main__':
    main()
