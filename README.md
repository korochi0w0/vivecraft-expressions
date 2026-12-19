# Vivecraft x Just Expressions

![Minecraft 1.20.1](https://img.shields.io/badge/Minecraft-1.20.1-62B47A)
![Fabric](https://img.shields.io/badge/Loader-Fabric-DBD0B4)
![Client-side](https://img.shields.io/badge/Side-Client%20only-5B8DEF)
![License: MIT](https://img.shields.io/badge/License-MIT-lightgrey)

**Makes animated player faces work on Vivecraft VR players.**

If you play with [Vivecraft](https://modrinth.com/mod/vivecraft) and the
[Just Expressions](https://modrinth.com/resourcepack/just-expressions) resource pack, you've probably noticed
that VR players stay stuck with a plain vanilla face: no blinking, no eye movement. Players on keyboard and mouse
get the animated eyes, VR players don't.

This small client-side mod fixes that. With it installed, VR players get the same custom model and eye animations
as everyone else.

## Contents
- [Features](#features) · [Requirements](#requirements) · [Installation](#installation) · [Multiplayer](#multiplayer-who-needs-it) · [Credits](#credits)
- More pages: [Configuration and compatibility](docs/CONFIGURATION.md) · [How it works](docs/HOW-IT-WORKS.md) ·
  [Troubleshooting and FAQ](docs/TROUBLESHOOTING.md) · [Building from source](docs/BUILDING.md) · [Full credits](CREDITS.md)

## Features
- **Animated eyes on VR players.** Just Expressions' blinking and eye movement play on Vivecraft players.
- **Works with any Entity Model Features player model,** not only Just Expressions. If a pack changes the player
  model through EMF, VR players now get it too.
- **All three Vivecraft body styles:** vanilla, split arms, and split arms and legs.
- **Keeps Vivecraft intact.** The headset model, split hands and feet, and VR arm and head tracking all work as before.
- **Client-side only.** No server install needed.
- **Lightweight.** One mixin, no Fabric API, no extra libraries.
- **Resilient to updates.** It hooks Vivecraft by class name and talks to EMF through reflection, so minor
  updates of either mod shouldn't break it.

## Requirements
| Mod / pack | Needed? | Notes |
|---|---|---|
| Minecraft **1.20.1** | Required | |
| [Fabric Loader](https://fabricmc.net/use/) 0.15+ | Required | |
| [Vivecraft](https://modrinth.com/mod/vivecraft) (1.20.1 Fabric) | Required | 1.3.x recommended |
| [Entity Model Features](https://modrinth.com/mod/entity-model-features) | Required | does the actual model swapping |
| [Entity Texture Features](https://modrinth.com/mod/entitytexturefeatures) | Required | required by EMF |
| [Just Expressions](https://modrinth.com/resourcepack/just-expressions) | Recommended | or any other EMF player-model pack |

Fabric API is **not** required by this mod (your other mods may still need it).

## Installation
1. Download the latest `vivecraft-expressions-x.y.z.jar` from the [**Releases**](../../releases) page
   (not the `-sources` jar; that one holds the source code).
2. Put it in your instance's `mods` folder, next to Vivecraft, EMF and ETF.
3. Launch the game and enable the **Just Expressions** resource pack (Options > Resource Packs).
4. Join a world with a VR player, or look at yourself in third person while in VR.

Settings live in `config/vivecraft_expressions.properties`; see [Configuration](docs/CONFIGURATION.md).
Problems? See [Troubleshooting](docs/TROUBLESHOOTING.md).

## Multiplayer: who needs it?
The mod changes how **your** game draws VR players. Nothing is sent over the network.

| Situation | Who needs this mod |
|---|---|
| You want to see a VR friend's eyes animate | **You** |
| A friend wants to see *your* eyes animate while you're in VR | **Your friend** |
| You're in VR and want to see your own face (mirror, third person) | **You** |
| The server | **Nobody.** Leave it off the server. |

Separately, for anyone to see VR players' hand and head movement at all, **Vivecraft must be on the server**
(or the Vivecraft Spigot Extension on Spigot/Paper). That's a Vivecraft requirement, not this mod's.

## Credits
This mod is a small bridge between other people's work. All the hard parts were made by:
- **[Vivecraft](https://github.com/Vivecraft/VivecraftMod)**: created by **jrbudda** and **Techjar**; the current mod by
  **fayer3**, **Ferri_Arnus**, **IMS**, **jrbudda**, **minecraft player**, **Techjar** and contributors (LGPL-3.0)
- **[Just Expressions](https://modrinth.com/resourcepack/just-expressions)**: by **IthanMendoza**, based on
  **FreshLX**'s Fresh Animations, with credit to **Traben**, **BoZo-Xo2** and **CoolRanchChris** (CC BY-NC-SA 4.0)
- **[Entity Model Features / Entity Texture Features](https://github.com/Traben-0/Entity_Model_Features)**: by **Traben**

See **[CREDITS.md](CREDITS.md)** for the full list. This mod's code is [MIT](LICENSE). Unofficial add-on: not affiliated
with or endorsed by the Vivecraft, EMF/ETF or Just Expressions authors.
