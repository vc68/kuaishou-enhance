#!/usr/bin/env bash
# 构建「快手净化」模块 APK（Linux，不依赖 Gradle / Windows）
#
# 依赖（可用环境变量覆盖）：
#   JAVA_HOME            JDK 17（需含 javac / keytool）
#   ANDROID_BUILD_TOOLS  Android SDK build-tools 35.0.0 目录（aapt2 / d8.jar / zipalign / apksigner.jar）
#   ANDROID_JAR          android-35 的 android.jar
#   KS_APK_OUT           输出 APK 文件名（默认 KsEnhance-1.2.2.apk）
#   KS_KEYSTORE          debug keystore 路径（默认用仓库内 keystore/debug.keystore！保证所有人/所有机器构建出的包签名一致、可直接覆盖安装）
#
# 示例：
#   JAVA_HOME=/path/to/jdk-17 ANDROID_BUILD_TOOLS=/path/to/build-tools/35.0.0 \
#   ANDROID_JAR=/path/to/platforms/android-35/android.jar ./build.sh
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$ROOT"

JDK="${JAVA_HOME:?请设置 JAVA_HOME 指向 JDK 17}"
BT="${ANDROID_BUILD_TOOLS:?请设置 ANDROID_BUILD_TOOLS 指向 Android build-tools 35.0.0}"
AJ="${ANDROID_JAR:?请设置 ANDROID_JAR 指向 android-35/android.jar}"
APK_NAME="${KS_APK_OUT:-KsEnhance-1.2.2.apk}"
VERSION_CODE="${KS_VERSION_CODE:-5}"
VERSION_NAME="${KS_VERSION_NAME:-1.2.2}"
KS="${KS_KEYSTORE:-$ROOT/keystore/debug.keystore}"
if [ ! -f "$KS" ] && [ -z "${KS_KEYSTORE:-}" ]; then
  # 兜底：仓库 keystore 丢了才用本机旧的 ~/.android/debug.keystore（若也没有再生成——但那样签名会变，不能覆盖安装！）
  if [ -f "$HOME/.android/debug.keystore" ]; then
    KS="$HOME/.android/debug.keystore"
  fi
fi

JAVAC="$JDK/bin/javac"
JAVA="$JDK/bin/java"
KEYTOOL="$JDK/bin/keytool"
[ -x "$JAVAC" ] || { echo "javac not found: $JAVAC"; exit 1; }
[ -x "$BT/aapt2" ] || { echo "aapt2 not found: $BT/aapt2"; exit 1; }

if [ ! -f "$KS" ]; then
  echo "[0/6] WARNING: keystore not found, generating a NEW debug keystore: $KS"
  echo "      签名会变！已有安装包将无法覆盖安装；请把 keystore/debug.keystore 放回仓库。"
  mkdir -p "$(dirname "$KS")"
  "$KEYTOOL" -genkeypair -keystore "$KS" -storepass android -keypass android \
    -alias androiddebugkey -keyalg RSA -keysize 2048 -validity 10000 \
    -dname "CN=Android Debug,O=Android,C=US" >/dev/null
fi

rm -rf build dist
mkdir -p build/stub build/classes build/dex dist

echo "[1/6] compile xposed stubs"
STUB_FILES="$(find stubs -name '*.java' | sort | tr '\n' ' ')"
"$JAVAC" -encoding UTF-8 -source 8 -target 8 -Xlint:-options -d build/stub $STUB_FILES

echo "[2/6] compile module"
SRC_FILES="$(find src -name '*.java' | sort | tr '\n' ' ')"
"$JAVAC" -encoding UTF-8 -source 8 -target 8 -Xlint:-options \
  -bootclasspath "$AJ" -cp "$AJ:build/stub" -d build/classes $SRC_FILES

echo "[3/6] dex (d8)"
CLASS_FILES="$(find build/classes -name '*.class' | sort | tr '\n' ' ')"
"$JAVA" -cp "$BT/lib/d8.jar" com.android.tools.r8.D8 --release --lib "$AJ" --min-api 28 \
  --output build/dex $CLASS_FILES

echo "[4/6] aapt2 link"
"$BT/aapt2" link -o build/base.apk -I "$AJ" --manifest AndroidManifest.xml -A assets \
  --min-sdk-version 28 --target-sdk-version 35 \
  --version-code "$VERSION_CODE" --version-name "$VERSION_NAME"

echo "[5/6] package dex + zipalign"
python3 - "$ROOT/build/base.apk" "$ROOT/build/dex/classes.dex" <<'PY'
import sys, zipfile
apk, dex = sys.argv[1], sys.argv[2]
with zipfile.ZipFile(apk, 'a', zipfile.ZIP_DEFLATED) as z:
    z.write(dex, 'classes.dex')
PY
"$BT/zipalign" -f -p 4 build/base.apk build/aligned.apk

echo "[6/6] sign"
"$JAVA" -jar "$BT/lib/apksigner.jar" sign --ks "$KS" --ks-pass pass:android --key-pass pass:android \
  --ks-key-alias androiddebugkey --v1-signing-enabled true --v2-signing-enabled true \
  --out "dist/$APK_NAME" build/aligned.apk
"$JAVA" -jar "$BT/lib/apksigner.jar" verify --print-certs "dist/$APK_NAME" | head -2
ls -l "dist/$APK_NAME"
echo "BUILD OK: dist/$APK_NAME"
