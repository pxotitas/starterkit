package starterkit.px

import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.plugin.java.JavaPlugin

class JoinListener(
    private val plugin: JavaPlugin,
    private val kit: Kit,
    private val claims: ClaimStore,
) : Listener {

    @EventHandler
    fun onJoin(event: PlayerJoinEvent) {
        val player = event.player
        val ip = player.address?.address?.hostAddress
        if (claims.claimed(ip, player.uniqueId)) return
        claims.claim(ip, player.uniqueId)
        plugin.server.scheduler.runTaskLater(plugin, Runnable {
            if (player.isOnline) kit.give(player)
        }, 20L)
    }
}
