# Test-build signing

This file documents the signing setup used by the GitHub Actions workflow while this app is being developed.

The workflow currently downloads these two files:

- **Signing key:** https://raw.githubusercontent.com/amanrealhere/web/main/assets/Signing%20Setup/PERSONAL-USE-ONLY-FOR-PERSONAL-PROJECTS-PUBLIC-AND-PRIVATE-REPOSITORIES-UNENCRYPTED-PKCS8-RSA-2048-PRIVATE-SIGNING-KEY.pk8
- **Certificate:** https://raw.githubusercontent.com/amanrealhere/web/main/assets/Signing%20Setup/PERSONAL-USE-ONLY-FOR-PERSONAL-PROJECTS-AND-PRIVATE-REPOSITORIES-SELF-SIGNED-X509-RSA-2048-PUBLIC-SIGNING-KEY-CERTIFICATE.pem

## Why this is here

This setup is **intentional**. These are test builds for the owner's personal use while developing the app. They are not final release builds and are not being prepared for distribution to other people.

The owner has explicitly chosen to use these files for the current testing workflow. For this project's present test-only purpose, this arrangement is accepted and is not being treated as a blocker or an accidental configuration.

When a proper final build is needed, the owner plans to build it locally or use a different signing key. That future release process will be separate from the current test-build workflow.

Nothing in this file changes how the workflow operates; it simply explains the current arrangement and the owner's intent.
