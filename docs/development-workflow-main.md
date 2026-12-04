# Development workflow — main branch

## Source-of-truth rule

The default branch main is the only development and documentation source of truth for this project. Inspect, edit, commit, and verify work against main. Do not use another branch as an implementation baseline or comparison source.

Repository: amanrealhere/shizuku-test.

## Established environment

The owner's normal workflow uses Termux, Git, GitHub CLI (gh), and GitHub Actions. Android Studio is not required. Actions builds on an Ubuntu runner with the pinned Android toolchain.

## Synchronize main

From the repository directory:

~~~sh
git fetch origin main
git switch main
git pull --ff-only origin main
~~~

Before editing, inspect:

~~~sh
git rev-parse HEAD
git status --short --branch
~~~

Understand any local modifications before changing files. Do not force-reset the working tree as a routine update.

## Inspect before changing

1. Confirm main and record its SHA.
2. Read the owning implementation file.
3. Read related AIDL, UI state, storage, or native code if the change crosses a boundary.
4. Search every caller of methods being changed.
5. Read the owning documentation.
6. Make the smallest coherent change.
7. Update docs when behavior or a contract changes.
8. Review the full diff and run the strongest available validation.
9. Commit and push to main only after the consistency review.

For multi-file Java changes, verify both method declarations and call sites. A successful build of an earlier commit does not validate later source changes.

## Manual Actions dispatch

The workflow is .github/workflows/build.yml. Required inputs are run_name, release_title, release_tag, build_date, and release_notes. The release tag must be screenshot- plus the first seven characters of the exact commit SHA.

From a synchronized checkout, trigger a test build with:

~~~sh
gh workflow run build.yml --repo amanrealhere/shizuku-test --ref main \
  -f run_name="Screenshot main test build" \
  -f release_title="Screenshot App" \
  -f release_tag="screenshot-$(git rev-parse --short=7 origin/main)" \
  -f build_date="$(date +%F)" \
  -f release_notes="Describe the changes included in this test build."
~~~

Dispatch only after the intended commit has been pushed to main.

## Verify all stages

Check the run's head branch and head SHA, then inspect:
1. Build APK job;
2. Publish latest GitHub Release job;
3. Trigger build log upload job;
4. release tag and APK/checksum/log assets.

Gradle success alone is not a fully published result. Keep the run ID, run URL, head SHA, tag, and APK filename together in the build record.

## Release-note continuity

If a build fails, retain release notes for changes that are still included in the next attempt and add the newly fixed issue. Start a fresh release-note scope only after successful publication. The workflow input is free-form; it does not reconstruct this history automatically.

## Version discipline

The Android app version remains 5 unless an explicit version change is requested. Do not bump it during documentation work or unrelated refactoring.

Related: [Build dependencies](build-and-dependencies.md), [Test signing profile](test-signing-and-build-artifacts.md), [Device validation](android14-oneui61-device-validation.md).
