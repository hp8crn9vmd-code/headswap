# DriveStream — USB CarLife LAB

Standalone Android development application, identity com.drivestream.lab, independent of Android Auto and HeadSwap Desktop. Clean source tree on isolated drivestream/lab branch; original HeadSwap main and history unchanged. No TCP bridge, wireless debugging, root, desktop, Android Auto or external runtime dependencies.

## Build and scope
Android 10+, SDK 35/build tools 36.0.0, JDK 17. Run bash app/build.sh with SDK installed. GitHub Actions builds a signed development APK and runs host checks. Ephemeral signing; no release claim. Native Link/Apps/Media navigation, navy/amber identity, icon, five phone apps, RTL geometry, USB accessory negotiation, AVC encode/decode loopback, audio inventory, local settings/recovery, thermal control. No authorized CarLife credential provisioned. Vehicle projection, audio/touch dispatch and external app mirroring not enabled or verified. LAB only; ROAD deferred.

## Provenance
- HeadSwap by YegorkaPomidorka: https://github.com/YegorkaPomidorka/headswap — GPL-3.0, parent 9d7d052b06b9e431ce1571e42f06eed01367897d. ThermalGovernor adapted from ThermalThrottle.kt; license retained. No third-party authentication key copied; no compatibility inherited by renaming.
- DRIVELINK runtime: https://github.com/hp8crn9vmd-code/DRIVELINK/tree/fa125506c4faf8a5d7db073853dda557c34fc8a5/android-runtime — runtime imported, renamed and redesigned. Original plan archived in docs/LEGACY_MASTER_PLAN.md; earlier repo unchanged. Source and build scripts included under GPL-3.0 for this derivative.
- Historical CarLife schemas referenced in DRIVELINK development; see original runtime README for provenance. Host tests are not phone or vehicle tests.

## 0.2.0 integration batch
USB writes now split the outer header and bounded body chunks as in HeadSwap StreamTransport, maintaining partial-write continuation and existing cancellation checks. The actual local AVC encoder catalog is shared by USB capability observation and local encoding. Adaptive screen candidates preserve requested aspect ratios within resource limits, including square, portrait and ultrawide, with codec-declared fallbacks and requested vs selected vs measured reporting. Prior screen declaration is a local hint only, not a grant. Limit encoder fallback attempts. Authentication and handshake source remain unchanged. No vehicle media transmission or compatibility claim.
