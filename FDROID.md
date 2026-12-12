# F-Droid / Appteka / Play Store notes

## F-Droid readiness (check)
- [x] Source code public: https://github.com/Deus73/OSINT-Framework-in-Android-APP
- [x] No ads, no tracking, no analytics SDKs.
- [x] No proprietary Google Play services dependency required.
- [x] Dependencies are open source (AndroidX, OkHttp, Gson, libphonenumber, metadata-extractor, Kotlin).
- [x] Fastlane metadata added (`fastlane/metadata/android/`).
- [x] LICENSE added (MIT).
- [ ] F-Droid maintainer may ask to remove/avoid gradle-wrapper.jar binary or use their build recipe; be ready to adjust.
- [ ] Add changelogs in fastlane metadata for releases (optional but helpful).

## How to submit to F-Droid (you do this)
1. Fork https://gitlab.com/fdroid/fdroiddata
2. Create metadata file `metadata/com.osint.toolkit.yml` (build recipe pointing to your GitHub repo/tag).
3. Test with fdroidserver build locally if possible.
4. Open a merge request to fdroiddata.

Example metadata skeleton (adjust version/tag):
```yaml
Categories:
  - Internet
  - Security
License: MIT
AuthorName: Digital Dope Advisors
SourceCode: https://github.com/Deus73/OSINT-Framework-in-Android-APP
IssueTracker: https://github.com/Deus73/OSINT-Framework-in-Android-APP/issues

AutoName: OSINT Framework Android

RepoType: git
Repo: https://github.com/Deus73/OSINT-Framework-in-Android-APP

Builds:
  - versionName: 1.0.5
    versionCode: 3
    commit: v1.0.5
    subdir: .
    gradle:
      - yes

AutoUpdateMode: Version
UpdateCheckMode: Tags
CurrentVersion: 1.0.5
CurrentVersionCode: 3
```

## Google Play (you do this)
1. Google Play Developer account + identity verification.
2. Create app in Play Console.
3. Upload signed AAB (`:app:bundleRelease` with your keystore).
4. Fill listing (see `replica/launch/listing.json`), privacy policy URL (`PRIVACY_POLICY.md`), Data Safety, content rating.
5. Internal test -> production.

## Appteka (you do this)
1. Create/log in to Appteka account.
2. Upload release APK (`OSINT-Framework-v1.0.5-debug.apk` or a signed release APK).
3. Add title/description/screenshots/icon from `fastlane/metadata/` and `replica/launch/listing.json`.
