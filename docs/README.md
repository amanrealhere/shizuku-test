# Screenshot App

A small Android app for taking screenshots.

You can capture the screen from the app itself or use the floating screenshot button and timer. The floating control opens its assistant drawer when tapped twice fairly quickly; dragging and edge snapping remain available.

## Categories

The app has a dedicated Categories section. You can create up to 25 named categories, each with a manually entered absolute directory path beginning with `/`. The default destination remains:

`/storage/emulated/0/Pictures/Screenshot Test`

Selecting a category changes only where new screenshot images are written. Screenshot capture and image writing continue through the existing Shizuku UserService implementation. Capture reports, diagnostic events, and exported logs/reports remain in the default Pictures directory. Deleting a category removes only its saved configuration; it does not delete or modify the directory or any files inside it.

This project is made for personal use on my Android 14 Samsung tablet (One UI 6.1). It is a work in progress, and the GitHub Actions builds are test builds.

For details about the test-build signing files used by the workflow, see [TEST-BUILD-SIGNING-KEY-AND-CERTIFICATE.md](TEST-BUILD-SIGNING-KEY-AND-CERTIFICATE.md).
