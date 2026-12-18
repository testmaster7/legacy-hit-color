# Legacy Hit Color

Made by testmaster7 · [Discord](https://discord.gg/1989xcpvp) · [Latest release](https://github.com/testmaster7/legacy-hit-color/releases/tag/v2026.12.17)

## Fabric downloads

Choose one JAR for your exact Minecraft version. Remove any older copy from your mods folder. Install the matching [Fabric API](https://modrinth.com/mod/fabric-api). Use Java 21 for 1.21.x or Java 25 for 26.x.

[Mod Menu](https://modrinth.com/mod/modmenu) is optional. Open **Mods → Legacy Hit Color → Configure** to change settings. The interface follows Minecraft’s language setting for Spanish, French, German and Japanese, with English as the fallback.

| Minecraft | Download |
| --- | --- |
| 26.4 | [Download 26.4](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B26.4.jar) |
| 26.3 | [Download 26.3](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B26.3.jar) |
| 26.2 | [Download 26.2](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B26.2.jar) |
| 26.1.2 | [Download 26.1.2](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B26.1.2.jar) |
| 26.1.1 | [Download 26.1.1](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B26.1.1.jar) |
| 26.1 | [Download 26.1](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B26.1.jar) |
| 1.21.11 | [Download 1.21.11](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.11.jar) |
| 1.21.10 | [Download 1.21.10](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.10.jar) |
| 1.21.9 | [Download 1.21.9](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.9.jar) |
| 1.21.8 | [Download 1.21.8](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.8.jar) |
| 1.21.7 | [Download 1.21.7](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.7.jar) |
| 1.21.6 | [Download 1.21.6](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.6.jar) |
| 1.21.5 | [Download 1.21.5](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.5.jar) |
| 1.21.4 | [Download 1.21.4](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.4.jar) |
| 1.21.3 | [Download 1.21.3](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.3.jar) |
| 1.21.2 | [Download 1.21.2](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.2.jar) |
| 1.21.1 | [Download 1.21.1](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.1.jar) |
| 1.21 | [Download 1.21](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.jar) |

A client-side Fabric mod for Minecraft Java Edition **1.21.11**, by **testmaster7**. Choose the color that flashes when a player takes damage.

## Install and use

Press **U** in a world to open the transparent menu. The binding can be changed in Minecraft’s Controls settings.

- Select **Profiles 1–7** to switch between seven saved colors and opacity settings.
- Use the hue strip and square picker, or enter an exact six-digit hex color such as `#B79CFF`.
- Adjust **Opacity** from 0% to 100%. Use 30% for the strength of the vanilla flash.
- Select **Player**, **Armor**, or **Both** to choose which parts receive the custom damage flash.
- Switch **Off** to restore the normal damage appearance. Press **Esc** to return to the game.

Settings are stored locally in `config/legacy-hit-color.properties`.

## Build from source

Use Java 21 and run `./gradlew build` (Windows: `gradlew.bat build`). The installable JAR is in `build/libs`.
