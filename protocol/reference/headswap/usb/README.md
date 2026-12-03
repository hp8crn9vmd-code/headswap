# HeadSwap USB transport import

Pinned upstream: https://github.com/hp8crn9vmd-code/headswap/tree/9d7d052b06b9e431ce1571e42f06eed01367897d
GPL-3.0; repository LICENSE applies.

Original source files are preserved byte-for-byte in original/ with their upstream directory paths and package names; reference only, NOT compiled into DriveStream. This includes CarTransport, StreamTransport (AOA file descriptor, reader/writer, FIFO, close, framing/chunking), Protocol and Proto (shared parsing/schema helpers), AppLog, CarLifeState, UsbDetachPolicy, accessory filter, icon, upstream tests, write-chunking ADR and USB checklist. Also includes VideoPacing (DrainMeter and VideoQueueLimit), USB bitrate policy and feed queue. Some files contain shared non-USB interfaces or tests; they are not enabled in the APK. Mixed Activity/service/Actions source is represented by exact USB-related excerpts, not whole files; the surrounding original is accessible at the pinned reference. Raw logs and serials in upstream code must be reviewed before runtime integration. No credential or credential-generation source added, no auth changes, no Android Auto/desktop/PC/dongle/wireless implementation imported. This is a reference import, not a drop-in transport replacement or proof of real USB operation.

Initial byte-match verification: 14/14 original blobs. Final comparison should be against the pinned upstream for all originals. Integration must retain DriveStream cancellation, bounded buffers, permission validation, and existing authorization gate; review mixed dependencies before enabling them.
