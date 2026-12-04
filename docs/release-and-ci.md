# Build, signing, and release workflow

## Workflows

The repository contains two GitHub Actions workflows:

- .github/workflows/build.yml — manually dispatched Android test build, APK signing, GitHub Release publication, and build-log dispatch.
- .github/workflows/attach-build-log.yml — waits for a successful source run and attaches its Build APK job log.

The main build workflow has no automatic push or pull-request trigger. It uses workflow_dispatch.

## Required inputs

The workflow requires run_name, release_title, release_tag, build_date (YYYY-MM-DD), and release_notes.

The tag must be exactly screenshot- plus the first seven characters of the commit SHA being built. A mismatched or existing tag is rejected. Dispatch against main to build the default branch.

## Build environment

Build APK uses Ubuntu latest, Temurin Java 17, Gradle 8.13, Android platform 36/build-tools 36.0.0, NDK 27.2.12479018, CMake 3.22.1, Android native API 24, and arm64-v8a.

The project uses Android Gradle Plugin 8.13.2, Kotlin Android/Compose 2.3.21, Compose BOM 2026.02.00, and Shizuku API/provider 13.1.5. Native dependencies are zlib 1.3.1, libpng 1.6.50, Expat 2.7.1, and Exiv2 0.28.9.

## Build sequence

The Build APK job:
1. validates inputs and tag;
2. checks out the exact dispatched commit;
3. downloads and validates the selected test signing key/certificate pair;
4. installs Android SDK, NDK, and CMake;
5. restores or builds pinned native dependencies;
6. verifies native headers and static libraries;
7. installs Gradle 8.13;
8. runs gradle assembleRelease;
9. checks for lib/arm64-v8a/libscreenshot_native_bridge.so;
10. zipaligns, signs, and verifies the APK;
11. creates a SHA-256 checksum;
12. uploads APK and checksum as a short-lived artifact;
13. removes temporary signing files.

The APK filename includes build date and seven-character commit SHA.

## Publish and log attachment

Publish latest GitHub Release runs only after Build APK succeeds. It downloads the artifact, creates release notes containing build date, commit SHA, and workflow URL, then publishes the APK and checksum to a release targeting the exact commit.

After publish succeeds, the workflow dispatches attach-build-log.yml on main. The helper waits up to ten minutes for the source run, requires success, finds the Build APK job, downloads its log, verifies the release, and uploads release-build.log.

A successful Gradle step is not equivalent to a successful published release. Check each job and the release assets.

## Owner-defined test signing arrangement

The current workflow intentionally downloads two public files from the owner's public repository amanrealhere/web:

- an unencrypted PKCS#8 RSA-2048 private signing key;
- a matching self-signed X.509 RSA-2048 certificate.

The owner explicitly selected these inputs for the current personal-use test-build stage. This is intentional, not an accidental workflow default. The resulting APKs are development/test builds only and are not intended for general distribution.

The owner plans to create the proper final build locally later. That local final-build process is separate from this GitHub Actions workflow.

The workflow checks that both files parse, are RSA-2048, and contain matching public-key material. The exact URLs and artifact lifecycle are recorded in [Test-build signing inputs and artifact lifecycle](test-signing-and-build-artifacts.md).

This documentation records the current intended test workflow. It does not change the URLs, signing inputs, or workflow behavior.

## Verifying a run

For a requested test build:
1. confirm the intended source commit is on main;
2. dispatch against main;
3. inspect head_sha and head_branch;
4. inspect Build APK and its Assemble, Sign, Verify, and artifact-upload steps;
5. inspect Publish;
6. verify release tag and APK/checksum;
7. inspect the build-log helper if expected.

Do not describe an Actions build as a physical-device test.
