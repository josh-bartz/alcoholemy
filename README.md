# ⚗️ Alcoholemy

**Alcoholemy** is a Kotlin Multiplatform puzzle & discovery game inspired by classic *Alchemy* games. Instead of combining earth, wind, and fire to build ecosystems, you transmute humble base ingredients into fermented brews, distilled spirits, and fancy cocktails—then mix them with impulsive actions and late-night scenarios to unlock hilarious real-world consequences.

> *"Irish Car Bomb + Dancing = Being Single"*

---

## 🎮 Gameplay Overview

Start with primordial bar and life elements—**Water**, **Fire**, **Grain**, **Yeast**, **Sugar**, **Fruit**, **Botanicals**, **Time**, **Music**, **Phone**, and **Crowd**—and experiment in the **Alchemical Crucible** to discover **78 elements** across **7 categories** and **150+ recipes**:

1. **🜃 Ingredients & Mixers**: Ice, Roasted Malt, Hops, Oak Barrel, Bubbles, Lime & Citrus, Blue Agave, Potato, Coffee, Cream, Cola, Energy Drink, Tonic Water, Fresh Mint, Ginger Beer, Tomato Juice, Aromatic Bitters, Salt, Coconut, Honey, and more.
2. **🜄 Brews & Wines**: Beer, Irish Stout, Hazy IPA, Wine, Champagne, Hard Cider, Mead, Sake, and Vermouth.
3. **🜂 Distilled Spirits**: Pure Spirit, Vodka, Whiskey, Single Malt Scotch, Rum, Tequila, Mezcal, Gin, Brandy, Absinthe, Irish Cream, Coffee Liqueur, Orange Liqueur, Jäger / Herbal Liqueur, and Moonshine.
4. **🜁 Cocktails & Shots**: Irish Car Bomb, Margarita, Mojito, Old Fashioned, Dry Martini, Moscow Mule, Bloody Mary, Mimosa, White Russian, Espresso Martini, Jägerbomb, Rum & Coke, Gin & Tonic, Long Island Iced Tea, Piña Colada, Sangria, Irish Coffee, Boilermaker, Flaming Shot, Sake Bomb, and Jungle Juice.
5. **⚡ Impulsive Actions**: Dancing, Karaoke, Drunk Texting, Bold Flirting, Emotional Crying, Impulse Shopping, All-In Gambling, Unfiltered Toast, and Bar Debate.
6. **🏛 Vibes & Scenarios**: Dive Bar, Nightclub, Open-Bar Wedding, Holiday Office Party, First Date, Basement Frat Party, Sunday Brunch, Las Vegas Strip, and 2 AM Taco Stand.
7. **💀 Consequences & Regrets**: Being Single, Curdled Cement Shot, Crushing Hangover, Blocked Everywhere, 4M Views on TikTok, 9 AM HR Meeting, Accidental Vegas Marriage, Mystery Cardboard Boxes, Singed Eyebrows, Shattered Folding Table, Toppled Wedding Cake, The Dude Abides, 4 AM Heart Palpitations, Waking Up With One Shoe, Miracle Resurrection, Ghosting After Date #1, Lifetime Photo on Wall, and Bathroom Tile Nap.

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
