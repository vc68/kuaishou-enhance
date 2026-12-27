#!/bin/bash
# 用 jadx 反编译单个类（适合 286MB / 53 dex 的大 APK，避免整包反编译）
# 依赖: jadx (https://github.com/skylot/jadx)；DEX 目录由 extract_dex.py 生成
# 用法: JADX=/path/to/jadx DEXDIR=./dex ./dc.sh classes9.dex 'X.0MrA' [outdir]
#   或: ./dc.sh classes9.dex 'com.ss.android.ugc.aweme.feed.model.Aweme'
set -e
JADX="${JADX:-jadx}"
DEXDIR="${DEXDIR:-./dex}"
DEX="$1"; CLS="$2"; OUT="${3:-./out_$RANDOM}"
"$JADX" -d "$OUT" --single-class "$CLS" "$DEXDIR/$DEX" 2>&1 | grep -E "ERROR|Saving class" || true
find "$OUT" -name "*.java" | head -1
