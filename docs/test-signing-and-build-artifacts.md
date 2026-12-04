# Test-build signing inputs and artifact lifecycle

## Owner intent and scope

The current GitHub Actions workflow is a development/test-build workflow for the owner's personal Screenshot App project. The owner intentionally selected the current public test signing inputs for this stage of development.

The project is for personal use only and is not intended for general distribution. Current Actions APKs are test builds, not the owner's final release package. The owner plans to create the proper final build locally later as a separate process.

This is an intentional temporary project configuration, not an accidental workflow default.

## Files downloaded by the workflow

The Build APK job downloads two files before compiling:

1. An unencrypted PKCS#8 RSA-2048 private signing key.
2. A matching self-signed X.509 RSA-2048 certificate containing the public key.

The workflow currently fetches them from the public repository amanrealhere/web:

- Private key: https://raw.githubusercontent.com/amanrealhere/web/main/assets/Signing%20Setup/PERSONAL-USE-ONLY-FOR-PERSONAL-PROJECTS-PUBLIC-AND-PRIVATE-REPOSITORIES-UNENCRYPTED-PKCS8-RSA-2048-PRIVATE-SIGNING-KEY.pk8
- Certificate: https://raw.githubusercontent.com/amanrealhere/web/main/assets/Signing%20Setup/PERSONAL-USE-ONLY-FOR-PERSONAL-PROJECTS-AND-PRIVATE-REPOSITORIES-SELF-SIGNED-X509-RSA-2048-PUBLIC-SIGNING-KEY-CERTIFICATE.pem

These are the two configured test-workflow inputs. The private key and certificate are separate files.

## What is validated

Before native dependency compilation, the workflow:
- downloads both files;
- applies restrictive temporary file permissions on the runner;
- parses the private key and certificate with OpenSSL;
- checks that both are RSA-2048;
- derives public-key material from each and compares SHA-256 hashes;
- records the certificate fingerprint in the runner environment.

This verifies file validity and pair matching for the test workflow.

## Signing and artifact sequence

After Gradle assembles the unsigned APK, the workflow:
1. verifies the unsigned APK exists;
2. checks for lib/arm64-v8a/libscreenshot_native_bridge.so;
3. runs zipalign;
4. signs with apksigner using the downloaded key/certificate;
5. verifies the APK signature and alignment;
6. creates a SHA-256 checksum;
7. uploads APK and checksum as the release-assets workflow artifact;
8. removes temporary key, certificate, and aligned APK files from the runner.

The Publish job uploads the APK and checksum to the GitHub Release. The final helper workflow attaches release-build.log.

## Test builds versus future final build

For the current development phase:
- Actions APKs are test builds;
- the public key/certificate pair is intentionally used by this test workflow;
- the app is for the owner's personal use;
- no general app distribution is planned;
- the workflow is not the future local final-build process.

The owner plans a proper final build locally later. Do not treat the current Actions workflow as that final process or change its test signing setup during unrelated documentation/application work.

## Artifact identity

APK filename:

~~~text
Screenshot-YYYY-MM-DD-SHORTSHA.apk
~~~

Release tag:

~~~text
screenshot-SHORTSHA
~~~

SHORTSHA is the first seven characters of the exact commit built. The release also contains a SHA-256 checksum and, after helper completion, release-build.log.

A build record should identify run ID, head SHA, release tag, APK filename, and job conclusions. CI success remains separate from physical-device validation.
