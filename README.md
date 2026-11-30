# ⚗️ Alcoholemy

**Alcoholemy** is a Kotlin Multiplatform **cocktail-crafting & mixology alchemy puzzle game** inspired by classic *Alchemy* discovery games. Combine humble base ingredients into fermented brews, distilled spirits, and classic cocktails—then pair them with lighthearted actions and social scenarios to unlock comedic, cartoonish outcomes.

> *"Irish Car Bomb + Dancing = Being Single"*

---

## 🎮 Gameplay Overview

Start with primordial bar and life elements—**Water**, **Fire**, **Grain**, **Yeast**, **Sugar**, **Fruit**, **Botanicals**, **Time**, **Music**, **Phone**, and **Crowd**—and experiment in the **Alchemical Crucible** to discover **113 elements** across **7 categories** and **200+ recipes**:

1. **🜃 Ingredients & Mixers**: Ice, Roasted Malt, Hops, Oak Barrel, Bubbles, Lime & Citrus, Blue Agave, Potato, Coffee, Cream, Cola, Energy Drink, Tonic Water, Fresh Mint, Ginger Beer, Tomato Juice, Aromatic Bitters, Salt, Coconut, Honey, and more.
2. **🜄 Brews & Wines**: Beer, Irish Stout, Hazy IPA, Wine, Champagne, Hard Cider, Mead, Sake, and Vermouth.
3. **🜂 Distilled Spirits**: Pure Spirit, Vodka, Whiskey, Single Malt Scotch, Rum, Tequila, Mezcal, Gin, Brandy, Absinthe, Irish Cream, Coffee Liqueur, Orange Liqueur, Jäger / Herbal Liqueur, and Moonshine.
4. **🜁 Cocktails & Shots**: Irish Car Bomb, Margarita, Mojito, Old Fashioned, Dry Martini, Moscow Mule, Bloody Mary, Mimosa, White Russian, Espresso Martini, Jägerbomb, Rum & Coke, Gin & Tonic, Long Island Iced Tea, Piña Colada, Sangria, Irish Coffee, Boilermaker, Flaming Shot, Sake Bomb, and Jungle Juice.
5. **⚡ Impulsive Actions**: Dancing, Karaoke, Drunk Texting, Bold Flirting, Emotional Crying, Impulse Shopping, All-In Gambling, Unfiltered Toast, and Loud Sports Debate.
6. **🏛 Vibes & Scenarios**: Dive Bar, Nightclub, Open-Bar Wedding, Holiday Office Party, First Date, Basement Frat Party, Sunday Brunch, Las Vegas Strip, and 2 AM Taco Stand.
7. **💀 Consequences & Regrets**: Being Single, Curdled Mixer Disaster, Groggy Sunday Morning, Blocked Everywhere, 4M Views on TikTok, 9 AM HR Meeting, Accidental Vegas Marriage, Mystery Cardboard Boxes, Scorched Cocktail Umbrella, Collapsed Ping-Pong Table, Toppled Wedding Cake, The Dude Abides, 3 AM Ceiling Stare, Waking Up With One Shoe, Brunch Revival, Ghosting After Date #1, Lifetime Photo on Wall, Couch Cushion Fort, and Being Taken to Collections.

### Classic Alchemy UI Features
- **The Alchemical Crucible**: Dark obsidian-parchment table inscribed with sacred geometry transmutation circles. Drag and drop elements onto each other (or tap two tiles) to combine them, double-tap any tile on the board to clone it, or drag tiles to the sink to discard.
- **The Element Tome**: Browse your unlocked creations by category, search by name or lore, and toggle **`✦ Hide Finals`** to filter out terminal elements that do not combine further.
- **The Grand Grimoire & Oracle Hints**: Inspect ABV ratings, flavor lore, and discovered formulas in the Grimoire (`📖`), or consult the Oracle (`🔮 Hint`) for a nudge toward your next discovery.

---

## 🏗️ Repository Structure

This is a **Kotlin Multiplatform (KMP)** project built with **Compose Multiplatform**, targeting **Android** and **iOS**:

* [`/shared`](./shared) — Shared Kotlin Multiplatform library containing all game logic, catalog data, state management, and Compose Multiplatform UI:
  * [`commonMain`](./shared/src/commonMain/kotlin/com/underachiever/alcoholemy) — Cross-platform game engine, element & recipe catalog, state holder, and retro Alchemy Compose UI.
  * [`commonTest`](./shared/src/commonTest/kotlin/com/underachiever/alcoholemy) — Unit tests validating recipe integrity, 100% element reachability from starter items, and gameplay chains.
  * [`androidMain`](./shared/src/androidMain/kotlin/com/underachiever/alcoholemy) / [`iosMain`](./shared/src/iosMain/kotlin/com/underachiever/alcoholemy) — Platform entry points and bindings.
* [`/androidApp`](./androidApp) — Android application module packaging the shared Compose UI.
* [`/iosApp`](./iosApp) — iOS application Xcode project hosting the shared Compose Multiplatform view controller.

---

## 🚀 Building & Running

### Android
Build the debug APK from the command line or run the `androidApp` configuration in Android Studio / IntelliJ IDEA:
```bash
./gradlew :androidApp:assembleDebug
```

### iOS
Open the [`/iosApp`](./iosApp) directory in Xcode and run on an iOS Simulator or device.

### Running Unit Tests
```bash
# Run shared unit tests on Android host
./gradlew :shared:testAndroidHostTest

# Run shared unit tests on iOS simulator (macOS host)
./gradlew :shared:iosSimulatorArm64Test
```

---

## 📦 Versioning & Nightly Firebase App Distribution

### App Versioning
* **`versionName`**: `0.1.0` (configured in [`androidApp/build.gradle.kts`](./androidApp/build.gradle.kts) and [`iosApp/Configuration/Config.xcconfig`](./iosApp/Configuration/Config.xcconfig)).
* **`versionCode`**: Dynamically computed as the **number of Git commits included on the release branch** (`git rev-list --count <releaseBranch>`, defaulting to `HEAD` locally or `-PreleaseBranch=<branch>` in CI). Inspect the resolved values at any time with:
  ```bash
  ./gradlew :androidApp:printVersionInfo -PreleaseBranch=main
  ```

### Nightly Builds (`nightly-firebase-distribution.yml`)
[`/.github/workflows/nightly-firebase-distribution.yml`](./.github/workflows/nightly-firebase-distribution.yml) runs every night at `07:00 UTC` (`02:00 EST` / `03:00 EDT`) and can also be triggered manually via **Actions → Nightly Firebase App Distribution → Run workflow**:

1. Resolves the release branch (`RELEASE_BRANCH` repo variable if set, `origin/release` if present, otherwise `origin/main`) with full commit history (`fetch-depth: 0`).
2. Compares `HEAD` against the `nightly-latest` Git tag pushed by the previous successful distribution. If there have been **no new commits** since the last build (and `force_build` is not enabled), the workflow exits early without building.
3. When changes are present, runs unit tests, builds the signed release APK with `versionName = "0.1.0"` and `versionCode = <commit count>`, uploads it to **Firebase App Distribution** via `:androidApp:appDistributionUploadRelease`, and advances the `nightly-latest` tag.

#### Required GitHub Actions Secrets
| Secret / Variable | Required | Description |
| :--- | :---: | :--- |
| `FIREBASE_APP_ID` | Yes* | Firebase Android App ID (e.g. `1:1234567890:android:abcdef123456`). *(Optional if `androidApp/google-services.json` is committed.)* |
| `FIREBASE_SERVICE_ACCOUNT_JSON` | Yes | Service account JSON key with the **Firebase App Distribution Admin** (`roles/firebaseappdistro.admin`) IAM role. |
| `ANDROID_KEYSTORE_BASE64` | Recommended | Base64-encoded release `.jks`/`.keystore` (`base64 -w 0 release.jks`) so nightly builds share a consistent upgrade signature. |
| `ANDROID_KEYSTORE_PASSWORD` | Recommended | Password for the release keystore. |
| `ANDROID_KEY_ALIAS` | Recommended | Key alias inside the release keystore. |
| `ANDROID_KEY_PASSWORD` | Recommended | Password for the release key. |
| `FIREBASE_TESTER_GROUPS` | Optional | Comma-separated Firebase tester group aliases (secret or repo variable, e.g. `testers`). |
| `FIREBASE_TESTERS` | Optional | Comma-separated tester email addresses (secret or repo variable). |
| `RELEASE_BRANCH` | Optional | Repository variable overriding the release branch name (defaults to `release` if `origin/release` exists, otherwise `main`). |

---

## 🛡️ App Store Compliance & Positioning Guidelines

* **Cocktail-Crafting Puzzle Game (Guideline 4.3(b))**: Position Alcoholemy in store descriptions, keywords, and review notes strictly as a **single-player cocktail-crafting and mixology alchemy puzzle game**—never as a "drinking game" or party dare app.
* **No Real-World Drinking Prompts (Guideline 1.4.3)**: All item descriptions and discovery notes are written as third-person mixology lore and comedic observations without real-world drinking dares or instructions to consume alcohol.
* **Comedic & Cartoonish Outcomes (Guideline 1.1)**: All consequence items depict lighthearted, text-based, or slapstick mixology and social mishaps (e.g., *Curdled Mixer Disaster*, *Scorched Cocktail Umbrella*, *Collapsed Ping-Pong Table*, *3 AM Ceiling Stare*) with zero graphic sickness or physical harm.
* **Age Rating**: Configure App Store Connect / Google Play Console questionnaire for *"Frequent/Intense Alcohol, Tobacco, or Drug Use or References"* (17+ rating on iOS).
* **Apple Search Ads**: Note that alcohol-themed apps are eligible only for Search Results placements (not Today Tab or Search Tab).

