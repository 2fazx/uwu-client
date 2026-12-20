# Third-party notices

`uwu client` is a Fabric mod for Minecraft: Java Edition 1.21.11.

## Runtime / build dependencies (not part of this repository's source)

- **Minecraft: Java Edition** — Mojang Studios / Microsoft. Not bundled.
- **Fabric Loader** (0.18.4+) — Apache-2.0 — https://github.com/FabricMC/fabric-loader
- **Fabric API** (0.141.6+1.21.11) — Apache-2.0 — https://github.com/FabricMC/fabric-api. A Fabric API jar is nested under `META-INF/jars/` in release builds.
- **Simple Voice Chat API** (`de.maxhenkel.voicechat:voicechat-api:2.6.27`) — compile-only API used by the optional voice chat integration. https://modrepo.de/minecraft/voicechat

## Bundled assets

Asset-specific credits and license files live next to the assets:

| Path | Contents | License |
|---|---|---|
| `assets/uwuclient/garage/CREDITS.txt` | 3D vehicle models converted from Sketchfab | CC-BY-4.0, CC-BY-SA-4.0 and CC-BY-NC-SA-4.0 (per-model credits in the file) |
| `assets/uwuclient/emotes/props/CREDITS.txt` | Emote prop models from Sketchfab | CC-BY-4.0 |
| `assets/uwuclient/fullbright/CREDITS.txt` | Street/wall lamp meshes (`lamps.bin`) | CC-BY-4.0 |
| `assets/uwuclient/fonts/LICENSE-*.txt` | Inter, Fira Sans Extra Condensed, Lilita One, Lucide | SIL OFL 1.1, ISC |
| `assets/uwuclient/sounds/creamy_keys/credits.md` | Keyboard sound recordings | see file |
| `assets/uwuclient/radio/LICENSE-JavaMP3-MIT.txt` | JavaMP3 | MIT |

The CC-BY-NC-SA models may not be used commercially; keep their credits and
license terms intact if you redistribute them.

### Emote music recordings

The original release bundled full third-party music recordings under
`assets/uwuclient/sounds/emote_recordings/`. Those recordings are copyrighted
by their respective artists and are **not** included in this repository.
The client checks whether each recording exists before playing it, so emotes
still work — they are simply silent.

### Original client assets

Textures, models, sounds, shaders, fonts and other art shipped in
`src/main/resources/assets/uwuclient/` originate from the uwu client project
and its credited contributors, except where a per-folder credits/license file
states otherwise.
