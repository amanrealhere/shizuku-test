# Source layout and naming

This document maps the important source files to their responsibilities. File names should describe the responsibility rather than use vague names such as Ui, Controller, or Native without context.

## Kotlin UI files

| File | Responsibility |
|---|---|
| MainScreen.kt | Main Compose screen and destinations, including home, history, settings, and diagnostics |
| MainScreenState.kt | Main-screen state model, state holder, and UI action interface |
| AppTheme.kt | Shared Compose theme used by the main screen and floating assistant menu |
| FloatingAssistantMenu.kt | Compose menu rendered in the floating overlay window |
| DiagnosticEventReader.kt | Converts diagnostic JSON events into user-readable diagnostic view models |

The previous names ScreenshotMainUi.kt, ScreenshotUiState.kt, ScreenshotTheme.kt, and AssistantMenuController.kt were replaced with names that communicate their role.

## Java application and service files

| File | Responsibility |
|---|---|
| MainActivity.java | Activity lifecycle, main-screen actions, permission requests, capture initiation, and result presentation |
| FloatingOverlayService.java | Foreground service, floating overlay window, assistant timer, and overlay capture trigger |
| ScreenshotUserServiceManager.java | Process-wide Shizuku UserService connection owner and observable connection state |
| ScreenshotUserService.java | Shizuku UserService AIDL implementation and report/storage operations |
| ScreenshotCaptureEngine.java | Single implementation of the complete screenshot pipeline |
| ScreenshotNativeBridge.java | JNI declarations and native library loading |
| CaptureReportStore.java | Atomic report storage, recovery, diagnostic-event persistence, and export |
| ReportStorage.java | App-side storage adapter and fallback behavior |
| CaptureCategoryStore.java | Capture destination/category preferences and category data |

## AIDL contracts

| File | Responsibility |
|---|---|
| IScreenshotUserService.aidl | Methods exposed by the Shizuku UserService to the app process |
| IScreenshotAppBridge.aidl | Callback exposed by the app process so the UserService can ask for the foreground app's display label |

Keep AIDL methods stable where possible. Explicit transaction IDs are used in the current interface; when adding a method, assign a new unused ID rather than changing an existing method's ID.

## Native files

| File | Responsibility |
|---|---|
| app/src/main/cpp/screenshot_native_bridge.cpp | JNI implementation for libpng RGBA-to-PNG encoding and Exiv2 XMP metadata writing/verification |
| app/src/main/cpp/CMakeLists.txt | Native target, dependency discovery, Exiv2 configuration, and static-library linking |

The old MetadataNative.java and metadata_bridge.cpp names were replaced with ScreenshotNativeBridge.java and screenshot_native_bridge.cpp. The unused file-based raw-RGBA encoder was removed; the live pipeline uses the in-memory direct-buffer encoder.

## Build and documentation files

- app/build.gradle — Android SDK levels, app version, Java compatibility, build features, ABI filters, and dependencies.
- app/src/main/AndroidManifest.xml — permissions, Shizuku provider, Activity, and foreground overlay service declaration.
- app/src/main/cpp/CMakeLists.txt — native build.
- .github/workflows/build.yml — release/build workflow and native dependency build steps.
- docs/ — architecture, UI/preferences, overlay/timer, save locations, permissions, privacy boundaries, data formats, report recovery, build/release process, implementation audit, and manual verification.

## Naming conventions

1. Name UI files after the screen or UI component they define.
2. Name state files after the screen or domain state they own.
3. Use *Manager for a component that owns a shared lifecycle/resource.
4. Use *Engine for a component that performs a complete domain operation.
5. Use *Bridge for a JNI or IPC boundary.
6. Keep Binder-facing service classes thin; put domain work in a dedicated engine.
7. Keep native C++ filenames aligned with the native library's responsibility.
