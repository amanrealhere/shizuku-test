# Project scope and target device profile

## Owner intent

Screenshot App is a personal Android utility for the project owner's own tablet. It is not currently intended for public distribution.

| Property | Current target |
|---|---|
| Form factor | Tablet |
| Android | Android 14 |
| OEM software | Samsung One UI 6.1 |
| Intended operator | Project owner |
| Intended audience | Personal use only |
| Distribution | No general distribution planned |
| App version | versionCode 5 / versionName 5 |

The device profile and personal-use intent are owner-provided requirements, not facts inferred from Gradle.

## Build configuration is not the device OS

The app module currently declares compileSdk 36, targetSdk 35, minSdk 24, Java/Kotlin 17, and arm64-v8a only. These are build settings. They do not mean the target tablet runs Android 16 or API 36; the target device is Android 14.

The workflow packages only arm64-v8a native code. Confirm the tablet's ABI at runtime/device settings rather than inferring it from its Android version.

## Product boundaries

The app currently provides:
- main-screen, floating-overlay, and assistant-timer screenshot entry points;
- Shizuku UserService capture using raw screencap output;
- native RGBA-to-PNG encoding with libpng;
- XMP writing and read-back verification with Exiv2;
- app-label-based final screenshot naming;
- capture reports and diagnostic history;
- user-created screenshot destination categories;
- optional app-process fallback for report/diagnostic operations only.

Screenshot capture, PNG creation, XMP writing, and final filename handling remain Shizuku-only. All files access does not enable screenshot capture.

## Device assumptions to validate

The implementation is designed around Android APIs and a Shizuku environment, but the actual One UI 6.1 tablet still needs manual validation for:
- Shizuku authorization and Binder reconnect;
- special access for overlay and All files access;
- foreground-service and notification behavior;
- screencap header, pixel format, and display dimensions;
- write access to Default and custom category paths;
- overlay layout in portrait/landscape and after display-size changes;
- timer restoration and process termination behavior;
- native PNG/XMP interoperability.

## What this profile does not imply

A CI build does not prove device runtime behavior. A native self-test does not prove a full screenshot capture. A visible overlay does not prove Shizuku is connected. Personal use does not automatically grant Android permissions.

Related: [Device validation](android14-oneui61-device-validation.md), [Permissions](permissions-and-platform-integration.md), [Build workflow](release-and-ci.md).
