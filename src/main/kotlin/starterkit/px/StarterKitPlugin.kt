package starterkit.px

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents
import org.bukkit.plugin.java.JavaPlugin

class StarterKitPlugin : JavaPlugin() {
    override fun onEnable() {
        saveDefaultConfig()
        val kit = Kit(this).apply { load() }
        val claims = ClaimStore(this).apply { load() }

        server.pluginManager.registerEvents(JoinListener(this, kit, claims), this)
        lifecycleManager.registerEventHandler(LifecycleEvents.COMMANDS) {
            StarterKitCommand(kit, claims).register(it.registrar())
        }
    }
}
