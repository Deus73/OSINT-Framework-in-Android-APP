<p align="center">
  <img src="assets/github-banner.png" alt="OSINT Framework Android App - Digital Dope Advisors" width="100%" />
</p>

<p align="center">
  <img src="assets/intro-animatie.gif" alt="OSINT Framework App Intro" width="70%" />
</p>

# OSINT Framework — Android App

Android app that bundles the full [OSINT Framework](https://osintframework.com/) ([lockfale/osint-framework](https://github.com/lockfale/osint-framework)) and makes every tool runnable directly inside the app.

---

## English

### What's included
- Full OSINT Framework tree (from `arf.json`): **1170 tools** across **33 categories**.
- Browse the full category tree (category → subcategory → tool) with counts.
- Search across name, description, path, and URL.
- Tool details: description, input/output, OPSEC notes, pricing/status, flags.
- **Open & run in app**: tools open directly in a built-in WebView.
- Open in external browser, share, and favorites.

### Build
Requirements: Android SDK (API 35) and JDK 17.

```bash
export ANDROID_HOME=~/Android/Sdk
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
./gradlew :app:assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`

---

## Français

### Contenu
- Arborescence complète d’OSINT Framework (depuis `arf.json`) : **1170 outils** dans **33 catégories**.
- Navigation complète (catégorie → sous-catégorie → outil) avec compteurs.
- Recherche par nom, description, chemin et URL.
- Détails de l’outil : description, entrée/sortie, notes OPSEC, prix/statut, indicateurs.
- **Ouvrir et exécuter dans l’app** : les outils s’ouvrent directement dans un WebView intégré.
- Ouvrir dans le navigateur externe, partager et favoris.

### Compilation
Prérequis : Android SDK (API 35) et JDK 17.

```bash
export ANDROID_HOME=~/Android/Sdk
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
./gradlew :app:assembleDebug
```

APK généré : `app/build/outputs/apk/debug/app-debug.apk`

---

## Nederlands

### Wat zit erin
- Volledige OSINT Framework-boom (uit `arf.json`): **1170 tools** in **33 categorieën**.
- Blader door de volledige structuur (categorie → subcategorie → tool) met aantallen.
- Zoek op naam, beschrijving, pad en URL.
- Tooldetails: beschrijving, input/output, OPSEC-notities, prijs/status, flags.
- **Open & voer uit in app**: tools openen direct in een ingebouwde WebView.
- Open in externe browser, delen en favorieten.

### Build
Vereisten: Android SDK (API 35) en JDK 17.

```bash
export ANDROID_HOME=~/Android/Sdk
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
./gradlew :app:assembleDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk`

---

## Source / Source / Bron
- OSINT Framework: https://osintframework.com/ (https://github.com/lockfale/osint-framework)
- Data: `app/src/main/assets/arf.json`

## Disclaimer
Use only for legal and ethical purposes, with permission. / À utiliser uniquement à des fins légales et éthiques, avec autorisation. / Gebruik alleen voor legale en ethische doeleinden en met toestemming.
