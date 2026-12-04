# Build, signing, and release workflow

## Workflows

The repository currently contains two GitHub Actions workflows:

- `.github/workflows/build.yml` — manually dispatched Android release build, APK signing, GitHub Release publication, and build-log dispatch.
- `.github/workflows/attach-build-log.yml` — manually dispatched helper that waits for a completed successful release workflow and attaches its Build APK job log to the release.

The release workflow has no automatic push or pull-request trigger. It runs through `workflow_dispatch`.

## Required dispatch inputs

The release workflow requires:

- `run_name`;
- `release_title`;
- `release_tag`;
- `build_date` in valid YYYY-MM-DD format;
- `release_notes`.

The tag must exactly equal `screenshot-` plus the first seven characters of the commit SHA being built. The workflow rejects a tag that does not match that commit and rejects an already-existing tag.

The workflow uses the dispatched Git ref's commit SHA and checks out `github.sha`. To build the default branch, dispatch against `main`.

## Build environment

The Build APK job uses:

- Ubuntu latest runner;
- Temurin Java 17;
- Gradle 8.13;
- Android platform 36 and build-tools 36.0.0;
- NDK 27.2.12479018;
- CMake 3.22.1;
- Android native API level 24;
- ABI arm64-v8a.

The root Android Gradle Plugin version is 8.13.2. Kotlin Android and Kotlin Compose plugins are 2.3.21. The app module uses Compose BOM 2026.02.00 and Shizuku API/provider 13.1.5.

The workflow builds static zlib 1.3.1, libpng 1.6.50, and Expat 2.7.1 for Android ARM64. CMake fetches Exiv2 0.28.9 and builds the `screenshot_native_bridge` shared library.

## Build sequence

At a high level, the Build APK job:

1. validates the required inputs and release tag;
2. checks out the exact dispatched commit;
3. downloads and validates a signing key/certificate pair;
4. installs the Android SDK, NDK, and CMake;
5. restores or builds the pinned native dependency bundle;
6. verifies expected native headers and static libraries;
7. installs Gradle 8.13;
8. runs `gradle assembleRelease`;
9. checks that the APK contains `lib/arm64-v8a/libscreenshot_native_bridge.so`;
10. zipaligns, signs, and verifies the APK;
11. creates a SHA-256 checksum;
12. uploads the APK and checksum as a short-lived workflow artifact;
13. removes temporary signing files.

The APK filename includes the supplied build date and the seven-character commit SHA.

## Native dependency cache

The cache key includes ABI, NDK version, native API level, CMake version, zlib/libpng/Expat versions, and a hash of CMakeLists.txt. If those inputs change, the cache key changes.

The workflow's dependency prefix is temporary runner storage exposed through `ANDROID_DEPS_PREFIX` and `CMAKE_PREFIX_PATH`.

## Publish job

The Publish latest GitHub Release job runs only after Build APK succeeds.

It downloads the build artifact, writes release notes including the date, commit SHA, and workflow run URL, and creates a GitHub Release targeting the exact commit. It uploads the APK and checksum and marks the release as latest.

A successful Gradle assemble step is not the same as a successful published release. Verify both the Build APK and Publish latest GitHub Release job conclusions.

## Build-log attachment

After publish succeeds, the release workflow dispatches `attach-build-log.yml` on `main`, passing its own run ID.

The helper waits up to ten minutes for the source run to complete, requires its conclusion to be success, identifies the Build APK job, downloads that job's log, verifies the matching release exists, and uploads `release-build.log` to that release.

The log helper does not independently build or sign an APK.

## Critical signing-key finding

The current build workflow downloads the signing private key from a raw file URL in the public GitHub repository `amanrealhere/web`. The repository metadata confirms that `amanrealhere/web` is public. The workflow's filename identifies the downloaded file as an unencrypted PKCS#8 RSA private signing key.

That means the signing private key is publicly retrievable. It must be treated as compromised. This is not a theoretical risk caused by the Actions runner: the workflow itself fetches the key from a public repository.

**Do not treat signatures made with this key as a trustworthy proof that an APK was produced only by the project owner.** Anyone who obtains the key can potentially sign a different APK with the same signing identity.

The workflow currently validates that the downloaded key and certificate match and are RSA-2048. That verifies pair consistency; it does not make a publicly available private key secret.

Recommended remediation requires a deliberate release/security change:

1. stop publishing with the exposed key;
2. create a new signing identity;
3. store private signing material in GitHub Actions secrets or a dedicated protected signing service, never in a public repository or public raw URL;
4. restrict access to the signing secret and avoid printing it in logs;
5. plan Android update compatibility before rotating the signing identity, because already-installed APKs signed by the old identity may not accept an APK signed by a different key without a supported signing-key rotation lineage or reinstall.

This documentation change does not alter the workflow or signing key. The issue is recorded for an explicit code/security remediation decision.

## Verifying a run

For a release request:

1. confirm the intended source commit is on `main`;
2. dispatch the workflow against `main`;
3. inspect the run's `head_sha` and `head_branch`;
4. inspect the Build APK job and its Assemble, Sign, Verify, and artifact-upload steps;
5. inspect the Publish job;
6. inspect the release tag and its APK/checksum assets;
7. inspect the build-log attachment workflow if the log attachment is expected.

Do not report a release as successful based only on a successful compile or the existence of an APK artifact. Do not describe an Actions build as a physical-device test.
