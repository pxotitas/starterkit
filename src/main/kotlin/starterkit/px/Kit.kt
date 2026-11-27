package starterkit.px

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import org.bukkit.plugin.java.JavaPlugin

class Kit(private val plugin: JavaPlugin) {
    private var items: List<ItemStack> = emptyList()
    private var message: Component = Component.empty()

    fun load() {
        plugin.reloadConfig()
        items = plugin.config.getStringList("items").flatMap(::parse)
        message = MiniMessage.miniMessage().deserialize(plugin.config.getString("message", "")!!)
    }

    fun give(player: Player) {
        val leftover = player.inventory.addItem(*items.map(ItemStack::clone).toTypedArray())
        leftover.values.forEach { player.world.dropItemNaturally(player.location, it) }
        player.sendMessage(message)
    }

    private fun parse(line: String): List<ItemStack> {
        val parts = line.trim().split(Regex("\\s+"))
        val material = Material.matchMaterial(parts[0])
        val amount = parts.getOrNull(1)?.toIntOrNull() ?: 1
        if (material == null || !material.isItem || amount <= 0) {
            plugin.logger.warning("Skipping kit entry \"$line\".")
            return emptyList()
        }
        val stack = material.maxStackSize
        return (0 until amount step stack).map { ItemStack(material, minOf(stack, amount - it)) }
    }
}
