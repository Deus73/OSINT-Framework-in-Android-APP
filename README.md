# OSINT Framework — Android App

Android-app die het volledige [OSINT Framework](https://osintframework.com/) (lockfale/osint-framework) bundelt en alle tools direct in de app uitvoerbaar maakt.

## Wat zit erin
- Volledige OSINT Framework-boom (afgeleid van `arf.json`): 1170 tools in 33 categorieën.
- Zoeken over naam, beschrijving, pad en URL.
- Tooldetails (beschrijving, input/output, OPSEC-notes, prijs/status, flags).
- **Open & voer uit in app**: tools openen direct in een ingebouwde WebView.
- Open in externe browser + delen + favorieten.

## Build
Vereisten: Android SDK (API 35) en JDK 17.

```bash
export ANDROID_HOME=~/Android/Sdk
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
./gradlew :app:assembleDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk`

## Bron
- OSINT Framework: https://osintframework.com/ (https://github.com/lockfale/osint-framework)
- Data: `app/src/main/assets/arf.json`

## Disclaimer
Gebruik alleen voor legale en ethische doeleinden en met toestemming.
