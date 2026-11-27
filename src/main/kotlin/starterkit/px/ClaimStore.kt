package starterkit.px

import org.bukkit.configuration.file.YamlConfiguration
import org.bukkit.plugin.java.JavaPlugin
import java.io.File
import java.util.UUID

class ClaimStore(plugin: JavaPlugin) {
    private val file = File(plugin.dataFolder, "claims.yml")
    private val ips = mutableSetOf<String>()
    private val accounts = mutableSetOf<UUID>()

    fun load() {
        val yaml = YamlConfiguration.loadConfiguration(file)
        ips.clear()
        ips += yaml.getStringList("ips")
        accounts.clear()
        accounts += yaml.getStringList("accounts").mapNotNull { runCatching { UUID.fromString(it) }.getOrNull() }
    }

    fun claimed(ip: String?, uuid: UUID) = uuid in accounts || (ip != null && ip in ips)

    fun claim(ip: String?, uuid: UUID) {
        accounts += uuid
        if (ip != null) ips += ip
        save()
    }

    fun resetAccount(uuid: UUID) = accounts.remove(uuid).also { if (it) save() }

    fun resetIp(ip: String) = ips.remove(ip).also { if (it) save() }

    private fun save() {
        val yaml = YamlConfiguration()
        yaml.set("ips", ips.sorted())
        yaml.set("accounts", accounts.map(UUID::toString).sorted())
        file.parentFile.mkdirs()
        yaml.save(file)
    }
}
