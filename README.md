# uwu client

A Minecraft: Java Edition **1.21.11** Fabric client mod, open-sourced under the MIT license.

- **Mod id:** `uwuclient_loader`
- **Mod name:** uwu client
- **Author:** 2fazx
- **Environment:** client
- **Minecraft:** 1.21.11 (Fabric, Java 21)
- **Fabric Loader:** 0.18.4+
- **Fabric API:** 0.141.6+1.21.11 (nested in release jars)
- **Optional:** Simple Voice Chat (voice chat API 2.6.27)

## What's inside

The client is a large all-in-one Fabric mod. Main areas of the source tree:

| Package | Area |
|---|---|
| `dev.uwuclient` | Client bootstrap, config, UI, renderer, mixins, optimization patches |
| `dev.uwuclient.packages.client` | Client modules, HUD/UI, cosmetics, garage, radio, voice, performance work |
| `dev.uwuclient.packages.duels` | Duel helpers and combat utilities |
| `dev.uwuclient.packages.winter` | Winter module set |
| `dev.uwuclient.loader` | Loader integration and resource handling |
| `net.uwuclient.offline` | Offline-mode network bootstrap |

Resources (`src/main/resources`) contain the mod metadata, mixin config,
shaders, fonts, models, textures, sounds and UI assets.

## Repository layout

```
src/main/java/         Java 21 sources (1,480 files)
src/main/resources/    fabric.mod.json, mixin config, loader config, assets
```

## Building

The source tree is written in the **intermediary** namespace (`net.minecraft.class_XXXX`
names), matching what Fabric Loader sees at runtime. It is intended to be built
against:

- Minecraft 1.21.11 (intermediary mappings)
- Fabric Loader 0.20.x (manifest minimum 0.18.4)
- Fabric API 0.141.6+1.21.11
- `de.maxhenkel.voicechat:voicechat-api:2.6.27` (compile-only)

The tree was verified to compile cleanly with `javac --release 21` against the
Minecraft 1.21.11 intermediary client classes patched with Fabric API's access
wideners and interface injections, plus Fabric API and the voice chat API.

`fabric.mod.json` uses a `${version}` placeholder that the build replaces with
the mod version; `uwuclient.mixins.json` lists 417 client mixins.

## Notes

- This repository contains source only. Prebuilt release jars, if any, are
  published separately and are not part of the git history.
- No credentials, tokens, local paths, machine-specific files or private
  identity keys are included. `identity.key` (when used) is generated locally
  by the client at runtime.
- Third-party music recordings for the emote system are not included; see
  [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md).
- Bundled third-party assets (models, fonts, sounds) keep their original
  licenses — see the credits files in `src/main/resources/assets/uwuclient/`.

## License

[MIT](LICENSE) © 2026 2fazx — except bundled third-party assets, which remain
under their own licenses (see [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md)).
