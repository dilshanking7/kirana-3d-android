#!/bin/bash
# Kirana 3D — simple WebView APK build (user-space JDK + Android build-tools)
set -e
ROOT=/home/dilshan/android-build
APP=$ROOT/kirana-app
JDK=$ROOT/jdk-17.0.21.1+2
BT=$ROOT/android-14
PLAT=$ROOT/plat/android-34/android.jar
export JAVA_HOME=$JDK
export PATH=$JDK/bin:$BT:$PATH

cd $APP
rm -rf build out
mkdir -p build/classes out

echo "== aapt2 compile =="
$BT/aapt2 compile --dir res -o build/res.zip

echo "== javac =="
javac -source 11 -target 11 -classpath "$PLAT" -d build/classes \
  java/com/dilshan/kirana3d/MainActivity.java

echo "== d8 =="
$BT/d8 --lib $PLAT --release --output build \
  $(find build/classes -name '*.class')

echo "== aapt2 link =="
$BT/aapt2 link -o out/base.apk \
  -I $PLAT \
  --manifest AndroidManifest.xml \
  --java build/gen \
  --auto-add-overlay \
  build/res.zip

echo "== zipalign =="
$BT/zipalign -f -p 4 out/base.apk out/aligned.apk

echo "== sign =="
$BT/apksigner sign --ks $ROOT/debug.keystore --ks-pass pass:boardprep \
  --key-pass pass:boardprep --min-sdk-version 21 \
  --out out/Kirana3D-v1.0.apk out/aligned.apk

echo "== verify =="
$BT/apksigner verify --print-certs out/Kirana3D-v1.0.apk | head -3
ls -la out/Kirana3D-v1.0.apk