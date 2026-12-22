# Kirana 3D Android

Android WebView app for the Kirana 3D shop.

## Download

- APK: [Kirana3D-v1.0.apk](./Kirana3D-v1.0.apk)
- GitHub Release: https://github.com/dilshanking7/kirana-3d-android/releases/tag/v1.0
- QR code: ![QR](./qr-kirana.png)
- Live download page: https://kirana-3d-shop.vercel.app/download.html

Direct APK:
https://github.com/dilshanking7/kirana-3d-android/releases/download/v1.0/Kirana3D-v1.0.apk

## Source

- `app/AndroidManifest.xml`
- `app/java/com/dilshan/kirana3d/MainActivity.java`
- `app/build.sh` — builds with the local user-space JDK/Android build-tools
- `app/res/` — launcher icons

The app loads `https://kirana-3d-shop.vercel.app/` in a WebView. Internet is required.

## Build

The build script expects the toolchain under `/home/dilshan/android-build` (JDK 17, Android 14 build-tools, platform jar, debug keystore). It is set up for this machine; adjust paths if you build elsewhere.

```bash
cd app
./build.sh
```

Output: `app/out/Kirana3D-v1.0.apk`.

The signing keystore is not committed. Keep it safe if you plan to publish updates under the same package name.
