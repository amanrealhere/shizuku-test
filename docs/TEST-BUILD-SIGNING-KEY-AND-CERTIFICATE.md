# Test-build signing key and certificate

This explains the signing setup used by the GitHub Actions workflow while I develop this app.

The workflow currently downloads these two files:

- **Signing key:** https://raw.githubusercontent.com/amanrealhere/web/main/assets/Signing%20Setup/PERSONAL-USE-ONLY-FOR-PERSONAL-PROJECTS-PUBLIC-AND-PRIVATE-REPOSITORIES-UNENCRYPTED-PKCS8-RSA-2048-PRIVATE-SIGNING-KEY.pk8
- **Certificate:** https://raw.githubusercontent.com/amanrealhere/web/main/assets/Signing%20Setup/PERSONAL-USE-ONLY-FOR-PERSONAL-PROJECTS-AND-PRIVATE-REPOSITORIES-SELF-SIGNED-X509-RSA-2048-PUBLIC-SIGNING-KEY-CERTIFICATE.pem

## Why I use this setup

This is completely intentional. These are only test builds for my own personal use while I develop the app. They are not final release builds, and I am not preparing them for distribution to anyone else.

I understand that using these files in a public GitHub Actions workflow might be seen as a security concern in a general release or distribution context. **For this project and its current personal, test-only use, I do not consider it a security concern.** I install and use APKs that I build myself; I am not going to download my own APK builds from some unrelated place. I also do not see a practical reason for some random person to sign APKs with my keys and try to pass them off as my builds.

I have intentionally chosen this arrangement for the current test workflow. It is not an accidental configuration, and it is not something I want treated as a blocker for these personal test builds.

When I want a proper build for full use, I will build it locally or choose whatever different signing setup I want at that point. That will be separate from these current test builds.

This file only documents my decision; it does not change how the workflow operates.
