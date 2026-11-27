# Configuração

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

| Chave | O que faz |
|---|---|
| `items` | Um item por linha, no formato `MATERIAL quantidade`. Use os [nomes de material do Bukkit](https://jd.papermc.io/paper/26.3/org/bukkit/Material.html). Quantidades acima de um pack viram vários packs. Materiais desconhecidos são ignorados com um aviso no console. |
| `message` | Mensagem enviada junto com o kit. Usa [MiniMessage](https://docs.papermc.io/adventure/minimessage/format/). Pode traduzir à vontade. |

Rode `/starterkit reload` depois de editar. Mudar o kit não entrega de novo pra quem já pegou.
