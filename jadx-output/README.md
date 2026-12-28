# Samsung Smart Capture — JADX Research

Research workspace for Samsung Smart Capture version 6.3.51.8.

## Source APK

- Package: com.samsung.android.app.smartcapture
- Version: 6.3.51.8
- Architecture: arm64-v8a

## JADX output

Place the complete JADX decompilation output inside this directory.

Include:
- Decompiled Java source
- Resources and XML
- AndroidManifest.xml
- JADX metadata, if available

Avoid temporary files and build caches.

## Research objectives

1. Identify long screenshot entry points.
2. Understand automatic scrolling and scroll detection.
3. Trace repeated screenshot acquisition.
4. Investigate overlap detection and image stitching.
5. Understand end-of-scroll detection and cancellation.
6. Identify Samsung-specific framework dependencies.
7. Determine which techniques can be adapted to our Shizuku-based Screenshot app.

This branch is exclusively for reverse-engineering research.
