# Configuration

`plugins/StarterKit/config.yml`:

```yaml
items:
  - STONE_SWORD 1
  - STONE_AXE 1
  - STONE_SHOVEL 1
  - STONE_HOE 1
  - IRON_PICKAXE 1
  - BREAD 96

message: "<gray>Welcome! You got a starter kit.</gray>"
```

| Key | What it does |
|---|---|
| `items` | One item per line, as `MATERIAL amount`. Use [Bukkit material names](https://jd.papermc.io/paper/26.3/org/bukkit/Material.html). Amounts above a stack are split into full stacks. Unknown materials are skipped with a warning in the console. |
| `message` | Sent with the kit. Uses [MiniMessage](https://docs.papermc.io/adventure/minimessage/format/). |

Run `/starterkit reload` after editing. Changing the kit doesn't give it again to people who already claimed it.
