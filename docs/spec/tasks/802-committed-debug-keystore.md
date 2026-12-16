# 802 — Committed debug keystore

| Field | Value |
|---|---|
| Status | Done — implementation; APK build not run (no Flutter/Android SDK in this environment) |
| Date | 2026-12-15 |
| Related tasks | 380 (reproducible builds), 487 (worktree bootstrap) |

## Problem

AGP signs `debug` builds with `~/.android/debug.keystore`, a key generated per
machine. A debug APK built on one machine cannot replace one built on another
(`INSTALL_FAILED_UPDATE_INCOMPATIBLE` on `adb install -r`). The same applied to a
release built without the `ANDROID_*` secrets: it was signed with the temporary
key of that CI runner, so two such builds could not update each other either.

## Solution

`app/android/debug.keystore` is committed — JKS, alias `androiddebugkey`,
password `android`, `CN=Android Debug, O=Android, C=US`. These are the Android
debug conventions, so the file holds no secret.

- `app/android/app/build.gradle.kts` points the `debug` signing config at the
  committed file (`storeType = "JKS"`) and assigns it explicitly to the `debug`
  build type. The release fallback already used `signingConfigs.getByName("debug")`,
  so a release without `key.properties` now gets that same stable signature.
- `scripts/init-android-debug-keystore.sh` creates the key when missing and
  verifies it with `--check`; `FORCE=1` recreates it.
- The `android` CI job runs `--check` before the build.
- Both `.gitignore` files un-ignore the keystore.
- `scripts/build-local-apk.sh` prints which key signs the APK.

## Verification

- `scripts/init-android-debug-keystore.sh --check` → `debug keystore OK`,
  SHA256 `81:19:E6:46:29:91:9C:04:5A:77:AB:F1:BA:35:69:08:F6:A0:CD:10:C1:C7:F2:67:8F:32:46:AA:1B:8B:61:E0`.
- `git check-ignore -v app/android/debug.keystore` → only the negation rule
  matches, so the file is tracked.
- `keytool -list` opens the file with the alias and password above.
- Not run here: a real `flutter build apk --debug`. The acceptance check is two
  debug builds from different machines sharing a certificate
  (`apksigner verify --print-certs`).

## Risks

- Recreating the key changes the debug signature; installed debug builds then
  have to be uninstalled first.
- The debug key must never sign a release that ships to users: keep
  `app/android/key.properties` and the `ANDROID_*` secrets in place for releases.
