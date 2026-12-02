# Cumulative Pending Release Notes

These notes accumulate every unreleased feature, improvement, fix, and relevant build failure. Do not replace or clear this file after a failed build. Archive and reset it only after the APK has built successfully and the GitHub Release has been published with its APK asset.

## Features and improvements
- Replaced the legacy activity UI with a tablet-first Jetpack Compose workspace.
- Added responsive workspace layouts, tablet navigation rail refinements, and consistent system-inset handling.
- Redesigned the floating capture control and assistant to align with the app design system; clarified capture-control gestures.
- Added shared light and dark themes, including coordinated platform bars, dialogs, and floating assistant styling.
- Improved capture history, report status, history overview, persistence refresh, and initial report loading behavior.
- Improved category and folder management, including clearer save-location handling.
- Improved optional storage-permission handling by moving optional access into system settings and showing fallback permission only when needed.
- Preserved report and diagnostics copy actions and improved diagnostic-event readability.
- Improved transient report-load error recovery.
- Added adaptive launcher icons, Android 13 themed icon support, and launcher-icon compatibility for older Android versions.
- Extracted shared UI models, theme definitions, and state/action contracts to improve code organization.
- Removed custom native dependency/CMake caches from the workflow while retaining Gradle caching and explicit native dependency builds.

## Version and build compatibility
- Set both versionCode and versionName to 3.
- Pinned the Jetpack Compose BOM to 2026.02.00 to remain compatible with AGP 8.13.2 and compileSdk 36.
- Run 46901697691 failed at :app:checkReleaseAarMetadata because newer Compose/AndroidX artifacts required AGP 9.1.0+ and compileSdk 37. Resolution: pin Compose BOM to 2026.02.00; the metadata check passed in the subsequent run.
- Run 46904170194 failed at :app:compileReleaseKotlin because ScreenshotMainUi.kt passed an obsolete onEdit named argument to CategoryCard. Resolution: remove the stale argument; folder editing remains implemented by the separate Edit action.
- Moved keystore and private-key passwords out of hard-coded workflow values and into GitHub Actions secrets (KEYSTORE_PASSWORD and KEY_PASSWORD).

## Security follow-up
- The previous workflow source and run log exposed signing-password material. Treat the existing signing key as compromised; replace/revoke the exposed keystore distribution and plan signing-key rotation carefully because changing the signing identity can prevent updates over existing installations. This follow-up is not yet completed.

## Release status
- All items above remain unreleased.
- Retain this complete list across every failed build.
- Only archive this file and start a new pending-notes file after a successful APK build and verified GitHub Release publication.
