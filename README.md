<p align="center"><img src="port/icon/icon-512.png" width="128" alt="HeartSoulRecomp icon"></p>

# HeartSoulRecomp

Pokémon Heart & Soul running natively on Android. There is no emulator: the game is compiled from Heart & Soul's source code into an Android app, with a 16:9 widescreen picture and a touch companion screen, on a second screen or as a pop-up on handhelds with one screen.

This is saaaml's fork of [aabrole's HeartSoulRecomp](https://github.com/aabrole/HeartSoulRecomp), which was built for dual-screen handhelds like the AYN Thor. The fork adds support for single-screen handhelds, save backups with export and import, live settings, crash fixes and a permanent signing key. See [What's new since 0.4.0](#whats-new-since-040).

This is a fan project. It is not affiliated with or endorsed by Nintendo, Game Freak, The Pokémon Company or the Heart & Soul team.

**Status: test build 0.4.15.** This fork has been played on a Mangmi Air X (one screen) through the Elite Four and the Champion to the Hall of Fame and the credits, including trades, the PC boxes, phone calls, saving and loading. aabrole's 0.4.0 was played on an AYN Thor and 0.3.0 ran on an Anbernic RG DS; this fork's changes have not been tried on a dual-screen device yet. Expect bugs.

## Download and install

This fork does not publish ready-made APKs. The game's graphics, music and maps belong to Nintendo and Game Freak, so only the source is shared. To play it, build the APK yourself from your own fork with the GitHub Actions workflow (see [Building](#building)); the tagged versions (`v0.4.10`, `v0.4.12`, `v0.4.15`) are the builds that were played on the device.

1. Copy the APK to your device.
2. Open it and allow installing from unknown sources when Android asks.
3. Launch **Heart & Soul**.

**Updating from 0.4.10 or later:** install the new APK over the old one. Your save is kept. Do not uninstall first, because uninstalling deletes the save. The title screen shows which version you are running, after Heart & Soul's own: `v2.0.6 RECOMP 0.4.15`.

**Coming from an older version** (aabrole's 0.4.0 or earlier, or a test build): 0.4.10 and later are signed with a new key, so Android will not install it over those, and you must uninstall first. **Uninstalling deletes your save**, and versions before 0.4.7 have no EXPORT SAVE, so copy it off first:

1. Copy `Android/data/com.heartsoul.recomp/files/pokeemerald.sav` to Downloads. On Android 11 and later most file managers cannot reach `Android/data`; from a computer, `adb pull /sdcard/Android/data/com.heartsoul.recomp/files/pokeemerald.sav` works.
2. Uninstall the old version and install the new one.
3. Open it once, choose **IMPORT SAVE** on the start screen, then **Choose a file…** and pick your copy.

Requirements: Android 8 or newer on an ARM device. The APK contains both a 64-bit (`arm64-v8a`) and a 32-bit (`armeabi-v7a`) build, and Android picks the right one, so it also installs on 64-bit-only systems such as some custom handheld firmware.

## What's new since 0.4.0

- **Single-screen handhelds** (0.4.3 to 0.4.5). On a device with one screen, such as the Mangmi Air X, the bottom screen opens as a pop-up over the game with **L2**, in a FIT or FULL size, and works with the controller as well as touch. See [The bottom screen](#the-bottom-screen).
- **Save backups, EXPORT SAVE and IMPORT SAVE** (0.4.7). Each save is written safely (a crash mid-save keeps the old save whole) and the last 5 are kept as backups. See [Saves](#saves).
- **OPTION tab** (0.4.8): change scaling, fast forward and the pop-up size mid-game.
- **Speed choices** (0.4.15): play at 1×, 1.5× or 2× normal speed, and pick 3×, 5× or 8× for fast forward, from the OPTION tab. Music keeps its tempo at every speed.
- **Smoother frame pacing** (0.4.15): at normal speed the game is locked to the screen's refresh, which removes an occasional doubled or skipped frame.
- **Soft reset restarts the game** (0.4.15): the end of the credits and A+B+START+SELECT go back to the title screen, as on a GBA, instead of closing the app.
- **Permanent signing key** (0.4.10): later updates install over 0.4.10 and keep your save.
- **Crash fixes:** learning a move by forgetting one (0.4.1), trades with NPCs (0.4.2), opening a PC box (0.4.9), a Substitute breaking in battle (0.4.10), warping into the Hall of Fame after the Champion (0.4.12), pressing A+B+START+SELECT (0.4.15), and the map turning to garbage during a phone call in widescreen (0.4.6). Most were memory bugs the GBA put up with and a native build does not.
- **Fixes from pokeemerald-expansion** (0.4.11), the engine Heart & Soul is built on: 18 bug fixes from its later patch releases, among them freezes and memory errors in battle animations, the AI picking a switch with no Pokémon to switch to, and gaining several levels at once teaching the wrong moves.
- **Error checks no longer freeze the game** (0.4.11): a failed check that would show the GBA's crash screen is written to the log and the game carries on.
- **APKs are built on GitHub Actions** (0.4.1), so no local Android toolchain is needed.

## Features

- **Native speed.** The game runs as Android code, not inside an emulator.
- **Start screen.** Before the game starts, choose the picture, the scaling and whether to use the bottom screen. A preview shows how the picture will sit on your screen. Press A to play with your last choices. EXPORT SAVE and IMPORT SAVE sit either side of START GAME.
- **Widescreen and zoomed out.** Widescreen (288×160) shows more of the map to the left and right. Zoomed out (288×216, 4:3) also adds rows above and below, so a 4:3 screen like the Anbernic RG DS's is filled with more of the map instead of black bars. Original (240×160) is the GBA picture. Widescreen is the default on 16:9 screens, zoomed out on 4:3 screens.
- **Scaling.** Fit (as big as fits), pixel perfect (whole-number zoom, every pixel the same size) or stretch (fills the screen, changes the shape).
- **Bottom screen companion.** A companion that reads the game as you play, drawn in the game's own font and icons: on a second screen, or as a pop-up on one screen. See below.
- **Speed and fast forward.** Choose the normal speed (1×, 1.5× or 2×) and the fast forward speed (3×, 5× or 8×). The right trigger (R2) fast-forwards: pick HOLD (while held), TOGGLE (one pull on, the next off) or SMART (toggle, but menus run at normal speed so the cursor does not race). 1×, 2× and 3× scroll perfectly evenly; at 1.5× scrolling is very slightly uneven.
- **Controller support.** Built-in controls and gamepads work. The button labelled A is A.
- **Save backups** and **export and import** of saves.

## The bottom screen

A status line (name, place, money, badges, play time, fast forward) and eight tabs:

- **PARTY:** your team with icons, HP, status and moves. Touch one for its summary: types, ability, nature, stats with IVs and EVs, EXP to the next level, moves with power and accuracy, and its type weaknesses and resistances.
- **BATTLE:** opens by itself when a battle starts. The foe's types, a ball for each of a trainer's Pokémon, your moves marked SUPER, RESISTED or NO EFFECT, a BEST tag on the strongest move and on a party member worth switching to, the trainer's whole team under FOE, and touch buttons for moves, Bag, Pokémon and Run.
- **BAG:** every pocket, with item icons, descriptions and the move each TM teaches.
- **MAP:** the game's region map with you on it. Touch a place to see its name.
- **DEX:** your Pokédex with seen and caught marks. Each entry has the Pokémon's picture, Pokédex text, base stats, abilities, evolutions, the moves it learns and where to find it.
- **GUIDE:** HERE lists the wild Pokémon on your route (grass, surfing, Rock Smash, each rod) with levels and odds; ones you have not seen stay hidden until touched. NEXT BOSS names your next gym leader or League opponent, with their team behind a button so nothing is spoiled by accident.
- **CARD:** your trainer card, with all sixteen badges.
- **OPTION:** scaling, fast forward, the game speed, the fast forward speed and (on the pop-up) its size, changed at once and kept for the next start.

Everything comes straight from the game's own data, so it is exact for Heart & Soul, including the gym leaders whose teams depend on the order you beat them. On handhelds whose second screen runs its own launcher, such as the RG DS, the bottom screen opens over that launcher and the controller stays on the game.

On a handheld with one screen, such as the Mangmi Air X, the bottom screen is a pop-up over the game. Pull **L2** (or click the left stick) to open it and use the touchscreen for the tabs. **L2**, **B** or a touch outside the panel closes it. The game keeps running underneath, and the controller does not reach it while the pop-up is open. With the controller, **L1** and **R1** change tabs, the D-pad moves a cursor over the buttons and **A** presses one. On the start screen, BOTTOM SCREEN then reads **FIT** (the bottom screen's own shape at full height, the default), **FULL** (the whole screen) or **OFF**.

<p align="center">
<img src="port/screenshots/bottom-party.png" width="32%" alt="PARTY tab">
<img src="port/screenshots/bottom-summary.png" width="32%" alt="A Pokémon's summary">
<img src="port/screenshots/bottom-battle.png" width="32%" alt="BATTLE tab with BEST and FOE">
<img src="port/screenshots/bottom-bag.png" width="32%" alt="BAG tab">
<img src="port/screenshots/bottom-map.png" width="32%" alt="MAP tab">
<img src="port/screenshots/bottom-dex.png" width="32%" alt="DEX tab">
<img src="port/screenshots/bottom-dex-entry.png" width="32%" alt="A Pokédex entry">
<img src="port/screenshots/bottom-dex-moves.png" width="32%" alt="Moves a Pokémon learns">
<img src="port/screenshots/bottom-guide-here.png" width="32%" alt="GUIDE: wild Pokémon here">
<img src="port/screenshots/bottom-guide-boss.png" width="32%" alt="GUIDE: the next boss">
<img src="port/screenshots/bottom-card.png" width="32%" alt="Trainer card">
</p>

Screenshots from the Thor's 1240×1080 bottom screen (0.4.0, before the OPTION tab). The party, summary and battle shots use a sample team.

## Saves

Your save is `Android/data/com.heartsoul.recomp/files/pokeemerald.sav` on the device's storage. **Uninstalling the app deletes it**, with its backups. To keep it, use **EXPORT SAVE** on the start screen (left of START GAME): it copies the save to a file you choose, such as one in Downloads. **IMPORT SAVE** (right of START GAME) loads a save from a file, or from one of the backups, after asking first; the save it replaces is kept as a backup. Every save in the game also keeps a copy in `backups/` next to the save, the last 5, so a damaged save or a save over the wrong file can be undone with IMPORT SAVE. Saves are not compatible with the GBA version or emulators, so import only saves from this app.

## Known issues

- The game has been played to the credits, but not every area and event after Goldenrod City has been tried. If something crashes, note what you were doing and report it.
- Very occasionally Android has closed the app while drawing the screen. Save often.
- On an RG DS running 0.3.0 the bottom screen stayed on the launcher. It has not been tested there since; if it still does, please report it with the output of `adb logcat -s HeartSoul`.
- Holding R and pressing START in the field opens Heart & Soul's developer debug menu. It can change or break your save, and some pages crash (Trainers). Export your save before using it.
- The bottom screen's matchups and BEST tags go by types, power and stats only; abilities, items and weather are not counted.
- In widescreen and zoomed out, a few screens (title, menus, bag, party) keep their GBA size with black bars around them, and in zoomed out battles have bars above and below, as designed.
- Zoomed out: weather such as rain does not reach the extra rows, and very tall objects can appear at the top edge all at once.
- PICTURE (original, widescreen, zoomed out) applies when the game starts: to change it, close the app from recent apps and open it again. Scaling, fast forward, the speeds and the pop-up size change at once from the bottom screen's OPTION tab.
- Game launchers such as Cocoon Shell keep their own artwork for each game and may keep showing an old or default icon after an update. Set it in the launcher (in Cocoon: Edit Game Artwork, then Upload Icon) using [`port/icon/icon-512.png`](port/icon/icon-512.png).

Report problems on the [Issues](../../issues) page with your device model and what you were doing.

## Building

The APK is built by the **Android APK** workflow in GitHub Actions (`.github/workflows/android.yml`), run by hand from the Actions tab of a fork; it needs no local toolchain. With the repository secrets `HNS_KEYSTORE_BASE64`, `HNS_KEYSTORE_PASSWORD` and `HNS_KEY_PASSWORD` (key alias `hns`) it builds a signed release APK; without them, a debug APK with a throwaway key that has to be installed fresh each time.

To build locally, see [`PORT_PLAN.md`](PORT_PLAN.md) and the newest entry in [`PORT_LOG.md`](PORT_LOG.md): Docker builds the game data, then `port/build-apk.sh --data` builds the APK with the Android NDK.

## Credits

- **[Pokémon Heart & Soul](https://github.com/PokemonHnS-Development/pokehns-expansion)** by the Heart & Soul team: the game itself.
- **[pokeemerald-expansion](https://github.com/rh-hideout/pokeemerald-expansion)** by RHH (Rom Hacking Hideout), version 1.15.
- **[pret/pokeemerald](https://github.com/pret/pokeemerald)**: the decompilation everything above is built on.
- **[NTx86/pokeemerald-sdl2pc](https://github.com/NTx86/pokeemerald-sdl2pc)**: the native PC port layer, including its expansion port work.
- **[Goldoire/pokeemerald-dualscreen](https://github.com/Goldoire/pokeemerald-dualscreen)** and **[gradenGnostic/pokeemerald-multiplatform](https://github.com/gradenGnostic/pokeemerald-multiplatform)**: the widescreen renderer and the dual-screen design this follows.
- **[lidor30/PokeDaisy](https://github.com/lidor30/pokedaisy)**: the bottom screen's tabs (party, battle, bag, map, Pokédex, guide, trainer card) follow its companion screen's design. No code is copied; ours reads the game's own data natively.
- **[fuddlesworth/pokeemerald-native](https://github.com/fuddlesworth/pokeemerald-native)**: reference for the native port.
- **[SDL](https://www.libsdl.org/)**.

Port by Aman (u/BrownCountdown). Fork with single-screen support and fixes since 0.4.0 by saaaml. Both developed with the help of Claude Code.

---

The rest of this README is Heart & Soul's own.

![HnS Logo](HnS_Logo.png)

# About `pokemonHnS-expansion`

<!-- If you want to re-record or change these gifs, here are some notes that I used: https://files.catbox.moe/05001g.md -->
<!-- TODO: Actually change these gifs, and generally update contents to convey HnS-specific information -->
![HnS Collage](HnS_Collage_YourAdventure.png)

**`pokemonHnS-expansion`**, aka Pokémon Heart and Soul 2.0, is a GBA ROM hack that is both a remake of GSC and demake of HGSS, with added quality-of-life, customization, and more.  
Originally built on top of [resetes12's **`Modern Emerald`**](https://github.com/resetes12/pokeemerald).  
Now additionally built on top of [RHH's **`pokeemerald-expansion`**](https://github.com/rh-hideout/pokeemerald-expansion) GBA ROM hack base.  
Finally, all of these projects are built on top of [pret's **`pokeemerald`**](https://github.com/pret/pokeemerald) decompilation project.

> Pokémon Heart & Soul brings the classic Johto Region and its iconic story to the world of modern GBA decomp hacking. Built on Modern Emerald and pokeemerald-expansion, this project offers a fresh take on the GSC/HGSS experience, blending key aspects of the Gen 2 and Gen 4 games, while incorporating many modern QoL features, as well as some familiar mechanics from Gen 3 to Gen 9. Not only is Heart & Soul (HnS) a first-of-its-kind, fully completed, playtested, and largely faithful GSC remake / HGSS demake, it's also completely open source, and is intended to be a base for a new generation of Johto rom hacks.

Unfortunately, saves from before 2.0 will not be compatible moving forward.

2.0.1 will be the last "official" release of Pokémon Heart and Soul, after which any bug fixes, content updates, or any propogated updates from **`pokeemerald`** or **`pokeemerald-expansion`** will only be available via community forks of the project.

# [Features](FEATURES.md)

**`pokemonHnS-expansion`** includes a mix of vanilla Emerald/FRLG features, re/de-made implementations of GSC/HGSS features, custom **`Modern Emerald`** features, and both features from [core series Pokémon games](https://bulbapedia.bulbagarden.net/wiki/Core_series) and popular QOL enhancements made available by **`pokeemerald-expansion`**.  
A full list of the features present in Pokémon Heart & Soul 2.0 can be found in [`FEATURES.md`](FEATURES.md)
A full list of the features made available by **`pokeemerald-expansion`** can be found in [`AVAILABLE_FEATURES.md`](AVAILABLE_FEATURES.md).

# [Credits](CREDITS.md)

<!-- TODO: update .all-contributorsrc and CREDITS.md to match https://pokemonhns-development.github.io/pokehns-expansion-documentation/credits.html -->
<!-- [![](https://img.shields.io/github/all-contributors/pokemonHnS-Development/pokemonHnS-expansion/upcoming)](CREDITS.md) -->

<!-- TODO: confirm our actual crediting policy and how best to respect our upstreams -->
If you use **`pokemonHnS-expansion`**, please credit **Pokemon Heart and Soul**, and retain the full chain of credits as best possible.  
If you additionally use a more updated version of **`pokeemerald-expansion`**, please *specifically* credit **RHH (Rom Hacking Hideout)** and include the version number for clarity.
For example:

<!-- TODO: confirm the closest applicable expansion version number -->
```
pokemonHnS-expansion 2.0 is Based off RHH's pokeemerald-expansion version 1.15.1 https://github.com/rh-hideout/pokemonHnS-expansion/
```

Finally, please consider [crediting all contributors](CREDITS.md) involved in the project!

# **`pokemonHnS-expansion`** multiplayer compatibility

- **`pokemonHnS-expansion`** supports trade and link battle multiplayer functionality, which *should* extend to forks built on **`pokemonHnS-expansion`** but cannot be guaranteed.
- **`pokemonHnS-expansion`** is not compatible with official Pokémon games, **`pokemonHnS 1.X`**, **`Modern Emerald`**, or other **`pokeemerald-expansion`** projects.

# [Getting Started](INSTALL.md)

❗❗ **Important**: Do not use GitHub's "Download Zip" option as it will not include commit history. This is necessary if you want to update or merge other feature branches from **`pokeemerald-expansion`**.

If you're new to git and GitHub, [Team Aqua's Asset Repo](https://github.com/Pawkkie/Team-Aquas-Asset-Repo/) has a [guide to forking and cloning the repository](https://github.com/Pawkkie/Team-Aquas-Asset-Repo/wiki/The-Basics-of-GitHub). Then you can follow one of the following guides:

<!-- TODO: update INSTALL.md to refer to HnS-specific things -->
## 📥 [Installing **`pokemonHnS-expansion`**](INSTALL.md)
## 🏗️ [Building **`pokemonHnS-expansion`**](INSTALL.md#Building-pokemonHnS-expansion)

# [Documentation](https://pokemonhns-development.github.io/pokehns-expansion-documentation/)

For our player-facing documentation, visit the [**`pokemonHnS-expansion`** documentation page](https://pokemonhns-development.github.io/pokehns-expansion-documentation/).

# [Contributions and Community](https://discord.gg/ksNTFNSBj)

[![](https://dcbadge.limes.pink/api/server/ksNTFNSBj)](https://discord.gg/ksNTFNSBj)

If - in the window between 2.0 release and 2.0.1 release - you are looking to report a bug, make a suggestion, or give feedback, please join the [Pokémon Heart and Soul Discord server](https://discord.gg/ksNTFNSBj). You are also welcome to join just to participate in the community, including pinging our @guides (and only our guides) for help answering questions not sufficiently covered by our documentation or in-game resources.

# AI Disclosure
Since this is a controversial topic at the moment, we'd like to be transparent about use of AI for this project.

Every line of code written for the game is either hand-written or manually reviewed by a member of the team. However, it is still important to point out that LLMs like Claude Code and GitHub Copilot have been used for some tasks.

Here is what AI has been used for:
- Code Reviews of hand-written code
- Debugging more complex scenarios
- Auto Completion (stuff like repeating lists, DebugPrints, etc.)
- Creating Python Scripts for I/O procedures (like downloading/writing list data, I/O data with Excel, etc. namely for documentation)

AI has not been used for:
- Generating assets of any kind; Art or Music
