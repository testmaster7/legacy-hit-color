# Legacy Hit Color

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

[Community Discord](https://discord.gg/1989xcpvp)
