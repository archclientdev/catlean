# CatLean

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)
[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.11-green.svg)](https://minecraft.net/)
[![Fabric](https://img.shields.io/badge/Fabric-Loader-orange.svg)](https://fabricmc.net/)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.20-purple.svg)](https://kotlinlang.org/)

**CatLean** is an open-source Minecraft **1.21.11** utility client built on Fabric and Kotlin.
This repository is a complete, deobfuscated source-code reconstruction of the archived
`catlean_1.21.11-v0.1.2.jar` release: every class name has been restored from the
obfuscated original to a readable name, all ~5,500 encrypted string constants have been
decrypted and inlined, and the build pipeline produces a drop-in compatible Fabric mod jar.

```text
./gradlew build  →  build/libs/catlean_1.21.11-v0.1.2-open.jar   (installable Fabric mod, intermediary namespace)
```

## Features

- **162 modules** across 11 categories (rage · attack · player · world · esp · equip · protect · cosmetic · misc · legit · basic)
- **Crystal Aura** (`AutoCrystal`) — full place/break/targeting engine with damage calculation, ID-predict and support-place logic (6.1k lines)
- **Custom GUI** — ClickGUI with category panels, HUD widget editor, easing animations
- **24 HUD widgets** — TargetInfo, Watermark, Keybinds, Armor, Potions, Cooldowns, FPS/TPS/Ping/Speed/Coord and more
- **Kotlin-serialization config system** — per-module JSON configs under `~/.ctl`
- **Gofra event bus** with `@Flow` annotation-driven subscription
- **97 mixins** — 37 common + 60 client-side hooks, plus 3 custom access wideners

## Module highlights

| Module | Description |
|---|---|
| `AutoCrystal` | End-crystal aura: placement, break, ID prediction, damage calc |
| `Offhand` | Totem/crystal offhand swap |
| `AutoArmor`, `AutoTool`, `ElytraSwap` | equipment automation |
| `KillAura` (via `Aura`), `BowAimbot` | combat targeting |
| `Scaffold`, `HoleFiller`, `Blocker` | block placement utilities |
| `CrystalBind`, `AnchorBind`, `HoleAnchor` | one-key crystal combos |
| `Freecam`, `Chams`, `NameTags`, `Tracers` | visual esp suite |

Full list with per-module settings: [docs/MODULES.md](docs/MODULES.md)

## Project layout

```
catlean/
├── src/main/java/su/catlean/     # 1,217 Java files — full decompiled + deobfuscated source
│   ├── api/event/                # event classes (client/network/player/render/world)
│   ├── gofra/                    # @Flow event bus
│   ├── interfaces/               # shared interfaces
│   ├── mixins/                   # 97 mixins (accessors/client/player/render/world)
│   └── *.java                    # modules, GUI, HUD, managers, utils
├── src/main/resources/           # fabric.mod.json, catlean.mixins.json, access widener,
│                                 #   assets (SVG icons, shaders, sounds, fonts, textures)
├── prebuilt/                     # deobfuscated binary layer for classes CFR could not recompile
├── tools/                        # tiny-remapper, mappings, compileset.txt
├── scripts/                      # setup.sh + build.sh (offline build pipeline)
├── docs/                         # MODULES.md, CLASS-MAPPING.md, decrypt-report.tsv
├── build.gradle                  # self-contained build (no Loom, no network after setup)
└── LICENSE                       # GNU GPL v3.0
```

## Building

Requirements: JDK 21, bash. All Minecraft/Fabric dependencies are fetched once by
`scripts/setup.sh`; afterwards the build is fully offline.

```bash
./scripts/setup.sh          # download MC 1.21.11 + Fabric + Kotlin jars (once)
./scripts/build.sh          # or: ./gradlew build
# output: build/libs/catlean_1.21.11-v0.1.2-open.jar
```

Install like any Fabric mod: drop the jar into `.minecraft/mods` with Fabric Loader
for 1.21.11.

## Deobfuscation notes

The archived release was obfuscated (short class names, DES-encrypted string
constants, exception-factory anti-tamper). This reconstruction:

1. **Renamed all 959 root classes** — obfuscated names (`e1`, `nm`, `kr`, `ab`, …)
   restored to readable names (`ClickGuiScreen`, `WidgetBase`, `AutoActionBase`,
   `CrystalDamageCalc`, …). The full obf → named table is
   [docs/CLASS-MAPPING.md](docs/CLASS-MAPPING.md).
2. **Decrypted ~5,500 string constants** — the DES/CBC string cipher used by the
   obfuscator was broken at runtime; decrypted values are inlined in the source
   (`docs/decrypt-report.tsv` holds the raw dump).
3. **Replaced 13,120 exception-factory calls** with equivalent plain constructors.
4. **Preserved everything else verbatim** — decompiled logic, encrypted blobs that
   are still referenced through runtime decoders, and all assets are untouched so
   the reconstruction stays drop-in compatible with the original jar.

Known decompile artifacts (documented, harmless): some numeric literals that the
obfuscator stored as static fields of unicode-named classes are rendered by CFR as
fallback tokens such as `WatermarkWidget.0f` — see
`scripts/classfile_statics.py` for a tool that recovers the true values from
bytecode.

## License

Copyright (C) 2026 archclientdev

This program is free software: you can redistribute it and/or modify it under the
terms of the **GNU General Public License v3.0** as published by the Free Software
Foundation — see [LICENSE](LICENSE). Derivative clients that incorporate this code
must also be released under GPL-3.0.

## Credits

- Reconstruction & deobfuscation: the CatLean open-reconstruction project
- Original client: CatLean v0.1.2 (archived release)
- Built with [Fabric](https://fabricmc.net/), [Kotlin](https://kotlinlang.org/),
  [kotlinx.serialization](https://github.com/Kotlin/kotlinx.serialization)
