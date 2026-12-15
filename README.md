# Legacy Hit Color · Fabric 26.3

[Download legacy-hit-color-1.0.2+26.3.jar](https://github.com/testmaster7/legacy-hit-color/releases/download/v1.0.2-mc26.3/legacy-hit-color-1.0.2%2B26.3.jar) · [Discord](https://discord.gg/1989xcpvp) · [Other releases](https://github.com/testmaster7/legacy-hit-color/releases)

Customize the damage flash on players, armor, or both. Press U to open seven saved color profiles, a square color picker, and exact hex input. discord.gg/1989xcpvp

U opens hit color settings.

## Install

Use Minecraft Java 26.3, Java 25, Fabric Loader 0.20.1 or newer and [Fabric API for 26.3](https://modrinth.com/mod/fabric-api/versions?g=26.3&l=fabric). Place the matching JAR and Fabric API in the profile's mods folder. Keep one version per mod. Rebind overlapping shortcuts under Controls.

## Build

Run `python3 build.py` with JDK 25, Python 3.10+ and curl. The script checks dependency hashes and writes the client JAR to `build/`. The Linux launch check uses Xvfb and a separate test-only entrypoint.

26.3 port by testmaster7. [Original source](https://github.com/testmaster7/legacy-hit-color/tree/39a60eb89df0e9f0d5de1d1c678f1511c9997fac)
