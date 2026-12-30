#!/usr/bin/env bash
# 在 Linux 上准备「快手净化」构建 + 逆向工具链（不需要 root，不改系统目录）
#
# 装到 <dest>（默认 ~/.cache/ks-toolchain）：
#   jdk/    JDK 17（Adoptium；javac/keytool + 运行 jadx/d8/apksigner）
#   bt/     Android build-tools 35.0.0（aapt2 / d8.jar / zipalign / apksigner.jar）
#   plat/   Android platform android-35（android.jar）
#   jadx/   jadx 1.5.1（单类反编译，可选）
#
# 用法：
#   tools/setup_linux_toolchain.sh [dest]
# 之后构建：
#   T=<dest>
#   JAVA_HOME=$T/jdk/jdk-17* ANDROID_BUILD_TOOLS=$T/bt/android-15 ANDROID_JAR=$T/plat/android-35/android.jar ./build.sh
#   （bt 解压目录名可能是 android-15，用 `ls $T/bt` 确认）
set -euo pipefail

DEST="${1:-$HOME/.cache/ks-toolchain}"
mkdir -p "$DEST"
cd "$DEST"

echo "[1/4] JDK 17 (Adoptium, ~185MB)"
curl -sSL --retry 3 -o jdk.tar.gz "https://api.adoptium.net/v3/binary/latest/17/ga/linux/x64/jdk/hotspot/normal/eclipse"
mkdir -p jdk && python3 -c "import tarfile; tarfile.open('jdk.tar.gz').extractall('jdk')"
JDK_DIR="$(ls -d jdk/jdk-17* | head -1)"
"$JDK_DIR/bin/javac" -version

echo "[2/4] Android build-tools 35.0.0 (~60MB)"
curl -sSL --retry 3 -o bt.zip "https://dl.google.com/android/repository/build-tools_r35_linux.zip"
mkdir -p bt && python3 -c "import zipfile; zipfile.ZipFile('bt.zip').extractall('bt')"
BT_DIR="$(ls -d bt/android-* | head -1)"
chmod +x "$BT_DIR/aapt2" "$BT_DIR/aapt" "$BT_DIR/zipalign" "$BT_DIR/d8" "$BT_DIR/apksigner" "$BT_DIR/aidl" 2>/dev/null || true

echo "[3/4] Android platform android-35 (~65MB)"
curl -sSL --retry 3 -o platform35.zip "https://dl.google.com/android/repository/platform-35_r02.zip"
mkdir -p plat && python3 -c "import zipfile; zipfile.ZipFile('platform35.zip').extractall('plat')"
ls -l plat/android-35/android.jar

echo "[4/4] jadx 1.5.1 (~60MB)"
curl -sSL --retry 3 -o jadx.zip "https://github.com/skylot/jadx/releases/download/v1.5.1/jadx-1.5.1.zip"
mkdir -p jadx && python3 -c "import zipfile; zipfile.ZipFile('jadx.zip').extractall('jadx')"
chmod +x jadx/bin/jadx jadx/bin/jadx-gui 2>/dev/null || true
JAVA_HOME="$DEST/$JDK_DIR" "$DEST/jadx/bin/jadx" --version 2>/dev/null || true

echo "DONE: $DEST"
echo "JAVA_HOME=$DEST/$JDK_DIR"
echo "ANDROID_BUILD_TOOLS=$DEST/$BT_DIR"
echo "ANDROID_JAR=$DEST/plat/android-35/android.jar"
echo "JADX=$DEST/jadx/bin/jadx"
