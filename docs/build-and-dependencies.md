# Build and native dependencies

## Android application configuration

The current app module configuration is:

| Setting | Current value |
|---|---|
| Namespace | com.aman.shizukutest |
| Application ID | com.aman.shizukutest |
| compileSdk | 36 |
| targetSdk | 35 |
| minSdk | 24 |
| versionCode | 5 |
| versionName | 5 |
| Native ABI | arm64-v8a |
| Java source/target compatibility | Java 17 |

Do not change the app version as part of a refactor unless a version bump is explicitly requested.

## GitHub Actions workflow

The release workflow is .github/workflows/build.yml. It is manually dispatched and has separate build and publish jobs.

The build job currently uses:
- Ubuntu runner;
- Java 17;
- Gradle 8.13;
- Android SDK platform 36;
- Android build-tools 36.0.0;
- Android NDK 27.2.12479018;
- CMake 3.22.1;
- Android native platform/API level 24;
- ABI arm64-v8a.

The workflow configures the Android NDK toolchain and sets ANDROID_DEPS_PREFIX to a temporary dependency-install directory. It caches the native dependencies using a cache key that includes the dependency versions and the CMakeLists hash.

The release build command is:

~~~sh
gradle --stacktrace --console=plain --build-cache --parallel --max-workers="$(nproc)" assembleRelease
~~~

The workflow then signs and verifies the APK, uploads the APK and checksum as a build artifact, publishes the GitHub Release in the following job, and dispatches a separate helper workflow to attach the Build APK job log. A successful Gradle build alone is not proof that the release was published; both job conclusions and the release itself must be checked.

## Android Gradle plugins and app dependencies

The root build declares Android Gradle Plugin 8.13.2 and Kotlin Android/Compose plugins 2.3.21. The app module uses AppCompat 1.7.1, Shizuku API/provider 13.1.5, Compose BOM 2026.02.00, Lifecycle Runtime 2.9.4, and SavedState 1.5.0. The project uses Gradle 8.13 in the workflow; it invokes the installed Gradle command rather than a checked-in Gradle wrapper.

## Native dependency versions

The workflow builds the following Android ARM64 static libraries:

| Dependency | Version | Purpose |
|---|---:|---|
| zlib | 1.3.1 | Compression backend used by libpng |
| libpng | 1.6.50 | PNG encoding |
| Expat | 2.7.1 | XML parser used by Exiv2's XMP support |
| Exiv2 | 0.28.9 | Image metadata and XMP read/write |

zlib, libpng, and Expat are built by explicit workflow steps and installed into ANDROID_DEPS_PREFIX. CMake fetches Exiv2 v0.28.9 through FetchContent.

The workflow verifies that the expected headers and static libraries exist before Gradle starts the Android native build.

## CMake configuration

The native project is app/src/main/cpp/CMakeLists.txt. It:
- uses CMake 3.22.1 or newer;
- locates zlib, Expat, and libpng from ANDROID_DEPS_PREFIX;
- explicitly selects the static libpng library;
- enables Exiv2 XMP and PNG support;
- disables unused Exiv2 features such as NLS, BMFF, Brotli, video, INIh, and WebReady;
- disables the Exiv2 command-line executable, samples, tests, fuzz tests, and documentation;
- builds the screenshot_native_bridge shared JNI library;
- links Exiv2::exiv2lib and PNG::PNG.

The Java wrapper loads the shared library by the name screenshot_native_bridge.

## Why the ABI and API levels matter

The workflow currently builds only arm64-v8a. A device that cannot load ARM64 libraries cannot run this APK's native screenshot bridge.

The native dependency build targets Android API 24. The app's minSdk is also 24. compileSdk 36 and targetSdk 35 are separate Android platform configuration values; they do not mean the native libraries are built for API 36.

## Cache behavior

The native dependency cache key includes:
- ABI;
- NDK version;
- Android native API level;
- CMake version;
- zlib version;
- libpng version;
- Expat version;
- hash of app/src/main/cpp/CMakeLists.txt.

If a native dependency version or CMake configuration changes, update the cache key inputs so a stale dependency bundle is not reused.

## Signing security warning

The current workflow downloads an unencrypted PKCS#8 private signing key from the public repository `amanrealhere/web`. The repository is public, so the private key is publicly retrievable and must be treated as compromised. Matching the key to its certificate verifies pair consistency; it does not make the key secret. Do not treat signatures made with this key as proof that only the project owner produced the APK. See [Build, signing, and release workflow](release-and-ci.md) for the finding and a safe remediation plan. This documentation update does not change the workflow.

## Build and release safety

Do not trigger the release workflow merely to check source changes unless a build was requested. When a build is requested:
1. inspect the exact commit on main;
2. dispatch the workflow against main;
3. inspect the Build APK job conclusion;
4. inspect the publish job conclusion;
5. verify that the expected tag/release exists and contains the APK/checksum;
6. only then report the release as successful.

The app version remains 5 until explicitly changed.
