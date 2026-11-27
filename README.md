<p align="center"><img src="assets/banner.png" alt="starterkit"></p>

# StarterKit documentation

StarterKit gives new players a kit the first time they join. Each IP gets it once, and each account gets it once, so changing IP or making a new account doesn't farm more kits.

[Leia em português](https://github.com/pxotitas/starterkit/tree/docs-pt)

- [Configuration](configuration.md)
- [Commands and permissions](commands.md)

## Requirements

- Paper 26.3
- Java 25
- Internet access on first boot, so Paper can download the Kotlin standard library

## Installing

1. Put `starterkit-1.0.0.jar` in `plugins/`.
2. Restart the server.
3. Edit `plugins/StarterKit/config.yml` if you want a different kit, then run `/starterkit reload`.

## The default kit

- Stone sword, stone axe, stone shovel and stone hoe
- Iron pickaxe
- 96 bread (a stack and a half)

## How it works

1. A player joins.
2. If their IP or their account already claimed the kit, nothing happens.
3. Otherwise both are marked in `plugins/StarterKit/claims.yml` and the kit arrives a second later.
4. Items that don't fit in the inventory drop at their feet.

It works well alongside [IPGuard](https://github.com/pxotitas/ipguard), but doesn't need it.
