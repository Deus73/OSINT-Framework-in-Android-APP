# Play Store readiness checklist

## Build / signing
- [ ] Create upload keystore (user-owned, keep safe).
- [ ] Copy `keystore.properties.example` to `keystore.properties` and fill values (do not commit).
- [ ] Build signed release AAB: `./gradlew :app:bundleRelease`
- [ ] Verify versionCode/versionName bumped for each release.

## Store listing
- Use `replica/launch/listing.json` as base (EN). Add FR/NL translations as needed.
- Screenshots: capture real device screenshots (phone). No fake testimonials/ratings.
- App icon: 512x512 PNG (from app icon source).
- Feature graphic: 1024x500.

## Policy / compliance
- Privacy policy URL: publish `PRIVACY_POLICY.md` (GitHub raw/pages) and paste URL in Play Console.
- Data Safety form (suggested answers for current app):
  - Data collected/shared by app: **No** (no account, no analytics, no ads).
  - Data stored locally: favorites (not sent off device).
  - Third-party sites opened in WebView/browser have their own policies.
- Content rating: complete questionnaire honestly.
- Target audience: not for children.
- Provide support email/URL.

## Technical
- targetSdk/compileSdk: 35.
- minSdk: 24.
- Permissions: INTERNET, ACCESS_NETWORK_STATE only.
- Test on real devices (Android versions, rotation, slow network, WebView errors).

## Release
- Upload AAB to internal testing first.
- Test, then promote to production.
