#!/usr/bin/env python3
"""adb + uiautomator 辅助脚本（真机 UI 自动化/验证用）。
环境变量: ADB (adb 路径), SERIAL (设备序列号，如 192.168.2.107:5555)
用法:
  python ui.py all            # 打印当前界面所有可见节点（文本/desc/rid/class/center/bounds）
  python ui.py ls <关键词>     # 只打印匹配关键词的节点
  python ui.py tap <x> <y>    # 点击坐标
说明: 屏幕坐标是物理像素；input text 只支持 ASCII；中文关键词搜索可改用 tap 历史词/拼音。
"""
import subprocess, sys, re, os, xml.etree.ElementTree as ET

ADB = os.environ.get('ADB', r'D:/bx/platform-tools/adb')
D = os.environ.get('SERIAL', '192.168.2.107:5555')

def sh(cmd, timeout=60):
    return subprocess.run([ADB, '-s', D, 'shell', cmd], capture_output=True, text=True,
                          encoding='utf-8', errors='replace', timeout=timeout).stdout

def dump():
    sh("uiautomator dump /sdcard/ui.xml >/dev/null 2>&1")
    xml = sh("cat /sdcard/ui.xml")
    i = xml.find('<?xml')
    return xml[i:]

def nodes(xml):
    root = ET.fromstring(xml)
    out = []
    for n in root.iter('node'):
        b = n.get('bounds', '')
        m = re.match(r'\[(\d+),(\d+)\]\[(\d+),(\d+)\]', b)
        if not m:
            continue
        x1, y1, x2, y2 = map(int, m.groups())
        out.append(dict(text=n.get('text', ''), desc=n.get('content-desc', ''), rid=n.get('resource-id', ''),
                        cls=n.get('class', ''), clickable=n.get('clickable'),
                        bounds=(x1, y1, x2, y2), center=((x1 + x2) // 2, (y1 + y2) // 2)))
    return out

if __name__ == '__main__':
    cmd = sys.argv[1]
    if cmd == 'ls':
        kw = sys.argv[2] if len(sys.argv) > 2 else ''
        for n in nodes(dump()):
            if kw in n['text'] or kw in n['desc'] or kw in n['rid']:
                print(f"{n['text']!r} desc={n['desc']!r} rid={n['rid']} cls={n['cls'].split('.')[-1]} center={n['center']} bounds={n['bounds']}")
    elif cmd == 'tap':
        sh(f"input tap {int(sys.argv[2])} {int(sys.argv[3])}")
    elif cmd == 'all':
        for n in nodes(dump()):
            if n['text'] or n['desc'] or n['clickable'] == 'true':
                print(f"{n['text']!r} desc={n['desc']!r} rid={n['rid'].split('/')[-1]} cls={n['cls'].split('.')[-1]} click={n['clickable']} center={n['center']}")
