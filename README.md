# Legacy Hit Color

## Fabric downloads

Install one JAR for your Minecraft version with Fabric API. Remove the older copy first. Mod Menu is optional. Minecraft’s language setting selects English, Spanish, French, German or Japanese. English is the fallback.

[26.4](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B26.4.jar) | [26.3](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B26.3.jar) | [26.2](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B26.2.jar) | [26.1.2](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B26.1.2.jar) | [26.1.1](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B26.1.1.jar) | [26.1](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B26.1.jar) | [1.21.11](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.11.jar) | [1.21.10](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.10.jar) | [1.21.9](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.9.jar) | [1.21.8](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.8.jar) | [1.21.7](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.7.jar) | [1.21.6](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.6.jar) | [1.21.5](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.5.jar) | [1.21.4](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.4.jar) | [1.21.3](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.3.jar) | [1.21.2](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.2.jar) | [1.21.1](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.1.jar) | [1.21](https://github.com/testmaster7/legacy-hit-color/releases/download/v2026.12.17/legacy-hit-color-1.0.3%2B1.21.jar)

A client-side Fabric mod for Minecraft Java Edition **1.21.11**, by **testmaster7**. Choose the color that flashes when a player takes damage.


## Install and use

Install Fabric Loader and Fabric API for Minecraft 1.21.11. Place the Legacy Hit Color JAR in your instance’s `mods` folder and launch the Fabric profile. Other players and the server do not need the mod.

Press **U** in a world to open the transparent menu. The binding can be changed in Minecraft’s Controls settings.

- Select **Profiles 1–7** to switch between seven saved colors and opacity settings.
- Use the hue strip and square picker, or enter an exact six-digit hex color such as `#B79CFF`.
- Adjust **Opacity** from 0% to 100%. Use 30% for the strength of the vanilla flash.
- Select **Player**, **Armor**, or **Both** to choose which parts receive the custom damage flash.
- Switch **Off** to restore the normal damage appearance. Press **Esc** to return to the game.

Settings are stored locally in `config/legacy-hit-color.properties`.

## Build from source

Use Java 21 and run `./gradlew build` (Windows: `gradlew.bat build`). The installable JAR is in `build/libs`.
