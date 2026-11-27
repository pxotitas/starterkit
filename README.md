<p align="center"><img src="assets/banner.png" alt="starterkit"></p>

<p align="center">
  <a href="https://github.com/pxotitas/starterkit/tree/docs">Documentation</a> ·
  <a href="https://github.com/pxotitas/starterkit/tree/docs-pt">Documentação</a>
</p>

StarterKit gives new players a kit the first time they join a Paper server, once per IP and once per account. Written in Kotlin.

- **Default kit:** stone sword, axe, shovel and hoe, an iron pickaxe and 96 bread.
- **No farming.** Neither a new account on the same IP nor the same account on a new IP gets another kit.
- **Configurable** as plain `MATERIAL amount` lines.
- **Admin commands** to give the kit or let someone claim it again.

## Requirements

- Paper 26.3
- Java 25

## Build

```
./gradlew build
```

The jar ends up in `build/libs`. The Kotlin standard library isn't bundled; Paper downloads it on first boot through `plugin.yml` `libraries`.

## Layout

```
src/main/kotlin/starterkit/px
├── StarterKitPlugin.kt    wiring
├── Kit.kt                 reads the kit from config.yml and hands it out
├── ClaimStore.kt          who already claimed, claims.yml
├── JoinListener.kt        gives the kit on first join
└── StarterKitCommand.kt   /starterkit
```
