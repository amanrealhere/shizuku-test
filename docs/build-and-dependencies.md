# Build and native dependencies

## Android application configuration

| Setting | Current value |
|---|---|
| Namespace / application ID | com.aman.shizukutest |
| compileSdk / targetSdk / minSdk | 36 / 35 / 24 |
| versionCode / versionName | 5 / 5 |
| Native ABI | arm64-v8a |
| Java source/target | 17 |
| Kotlin JVM target | 17 |

Do not change the app version as part of a refactor unless explicitly requested.

## GitHub Actions environment

The workflow is .github/workflows/build.yml. It is manually dispatched and has separate build, publish, and build-log attachment stages.

The Build APK job uses Ubuntu latest, Java 17, Gradle 8.13, Android platform 36, build-tools 36.0.0, NDK 27.2.12479018, CMake 3.22.1, native API 24, and ABI arm64-v8a.

The workflow configures ANDROID_DEPS_PREFIX as a temporary dependency-install directory and caches native dependencies using pinned versions and a CMakeLists hash.

Build command:

~~~sh
gradle --stacktrace --console=plain --build-cache --parallel --max-workers="$(nproc)" assembleRelease
~~~

Gradle success alone does not prove that the GitHub Release was published. Inspect all workflow jobs and the release assets.

## Gradle plugins and app dependencies

The root build declares Android Gradle Plugin 8.13.2 and Kotlin Android/Compose plugins 2.3.21. The app module uses AppCompat 1.7.1, Shizuku API/provider 13.1.5, Compose BOM 2026.02.00, Lifecycle Runtime 2.9.4, and SavedState 1.5.0.

The workflow installs Gradle 8.13. There is no checked-in Gradle wrapper, so a local build environment must provide a compatible Gradle command and Android toolchain.

## Native dependencies

| Dependency | Version | Purpose |
|---|---:|---|
| zlib | 1.3.1 | Compression backend |
| libpng | 1.6.50 | PNG encoding |
| Expat | 2.7.1 | XML parser for Exiv2 XMP support |
| Exiv2 | 0.28.9 | XMP metadata read/write |

zlib, libpng, and Expat are built by workflow steps and installed under ANDROID_DEPS_PREFIX. CMake fetches Exiv2 0.28.9 through FetchContent.

## CMake configuration

app/src/main/cpp/CMakeLists.txt locates zlib, Expat, and libpng from ANDROID_DEPS_PREFIX; selects static libpng; enables Exiv2 XMP and PNG support; disables unused Exiv2 features, tools, samples, tests, fuzz tests, and documentation; and builds screenshot_native_bridge linked to Exiv2::exiv2lib and PNG::PNG.

## ABI and API levels

The workflow packages only arm64-v8a. A device without a compatible ARM64 runtime cannot load the native screenshot bridge. Native dependencies target Android API 24. The app minSdk is also 24. compileSdk 36 and targetSdk 35 do not mean native libraries target API 36.

## Cache behavior

The native cache key includes ABI, NDK, native API, CMake, zlib/libpng/Expat versions, and the CMakeLists hash. Update cache inputs when changing native dependency versions or CMake configuration.

## Test-build signing inputs

The current workflow intentionally uses the owner's public test signing key and matching certificate for development/test APKs. This is the chosen temporary configuration for this personal-use development phase. The owner plans to create the proper final build locally later; the Actions workflow is not that future local final-build process.

See [Test-build signing inputs and artifact lifecycle](test-signing-and-build-artifacts.md) for the exact URLs and validation sequence.

## Build verification

When a build is requested:
1. inspect the intended commit on main;
2. dispatch against main;
3. inspect Build APK;
4. inspect Publish latest GitHub Release;
5. inspect Trigger build log upload;
6. verify the release tag and APK/checksum/log assets.

The app version remains 5 unless explicitly changed.
