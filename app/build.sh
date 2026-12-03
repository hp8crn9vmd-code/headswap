#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
sdk="${ANDROID_SDK_ROOT:?Android SDK required}"
jarfile="$sdk/platforms/android-35/android.jar"
tools="$sdk/build-tools/36.0.0"
work="$(mktemp -d)"
trap 'rm -rf "$work"' EXIT
mkdir -p "$work/classes" "$work/tests" "$work/dex" out
javac --release 8 -d "$work/tests" src/com/drivestream/lab/CarLifeReceiver.java src/com/drivestream/lab/CarLifeHandshake.java src/com/drivestream/lab/AdaptiveGeometry.java src/com/drivestream/lab/Yuv420.java src/com/drivestream/lab/ThermalGovernor.java src/com/drivestream/lab/UsbWritePlan.java src/com/drivestream/lab/ScreenModes.java src/com/drivestream/lab/RuntimePolicy.java src/com/drivestream/lab/MediaWire.java src/com/drivestream/lab/RecoveryHint.java src/com/drivestream/lab/LauncherLayout.java src/com/drivestream/lab/AvcStream.java src/com/drivestream/lab/AuthorizationExchange.java src/com/drivestream/lab/SessionNegotiation.java src/com/drivestream/lab/FeatureNegotiation.java test/com/drivestream/lab/ReceiverTest.java test/com/drivestream/lab/HandshakeTest.java test/com/drivestream/lab/VideoContractTest.java test/com/drivestream/lab/RuntimePolicyTest.java test/com/drivestream/lab/MediaRecoveryTest.java test/com/drivestream/lab/LauncherAvcTest.java test/com/drivestream/lab/AuthorizationExchangeTest.java test/com/drivestream/lab/SessionNegotiationTest.java test/com/drivestream/lab/ThermalGovernorTest.java test/com/drivestream/lab/TransportDisplayTest.java
java -cp "$work/tests" com.drivestream.lab.ReceiverTest
java -cp "$work/tests" com.drivestream.lab.HandshakeTest
java -cp "$work/tests" com.drivestream.lab.VideoContractTest
java -cp "$work/tests" com.drivestream.lab.RuntimePolicyTest
java -cp "$work/tests" com.drivestream.lab.MediaRecoveryTest
java -cp "$work/tests" com.drivestream.lab.LauncherAvcTest
java -cp "$work/tests" com.drivestream.lab.AuthorizationExchangeTest
java -cp "$work/tests" com.drivestream.lab.SessionNegotiationTest
java -cp "$work/tests" com.drivestream.lab.ThermalGovernorTest
java -cp "$work/tests" com.drivestream.lab.TransportDisplayTest
javac --release 8 -encoding UTF-8 -cp "$jarfile" -d "$work/classes" $(find src -name '*.java' -print)
jar cf "$work/classes.jar" -C "$work/classes" .
"$tools/d8" --lib "$jarfile" --min-api 29 --output "$work/dex" "$work/classes.jar"
"$tools/aapt2" compile --dir res -o "$work/resources.zip"
"$tools/aapt2" link -I "$jarfile" -R "$work/resources.zip" --auto-add-overlay --manifest AndroidManifest.xml --version-code 2 --version-name 0.2.0 -o "$work/raw.apk"
(cd "$work/dex"; zip -q "$work/raw.apk" classes*.dex)
"$tools/zipalign" -f 4 "$work/raw.apk" "$work/aligned.apk"
# Ephemeral test-only key, never distributed or committed.
keytool -genkeypair -keystore "$work/test.jks" -storepass android -keypass android -alias test -keyalg RSA -keysize 2048 -validity 30 -dname "CN=DriveStream Development Test" -noprompt
"$tools/apksigner" sign --ks "$work/test.jks" --ks-pass pass:android --key-pass pass:android --out out/DriveStream-LAB.apk "$work/aligned.apk"
"$tools/apksigner" verify --verbose --print-certs out/DriveStream-LAB.apk
"$tools/aapt2" dump badging out/DriveStream-LAB.apk > out/APK-INFO.txt
"$tools/aapt2" dump permissions out/DriveStream-LAB.apk > out/PERMISSIONS.txt
test "$(cat out/PERMISSIONS.txt)" = "package: com.drivestream.lab"
(cd out; sha256sum DriveStream-LAB.apk > SHA256SUMS.txt)
