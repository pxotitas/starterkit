package starterkit.px

import com.mojang.brigadier.arguments.StringArgumentType
import io.papermc.paper.command.brigadier.Commands
import io.papermc.paper.command.brigadier.argument.ArgumentTypes
import io.papermc.paper.command.brigadier.argument.resolvers.selector.PlayerSelectorArgumentResolver
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Bukkit

class StarterKitCommand(
    private val kit: Kit,
    private val claims: ClaimStore,
) {
    fun register(commands: Commands) {
        commands.register(
            Commands.literal("starterkit")
                .requires { it.sender.hasPermission("starterkit.admin") }
                .then(Commands.literal("give").then(Commands.argument("player", ArgumentTypes.player()).executes { ctx ->
                    val player = ctx.getArgument("player", PlayerSelectorArgumentResolver::class.java)
                        .resolve(ctx.source).first()
                    kit.give(player)
                    ctx.source.sender.sendMessage(Component.text("Gave the starter kit to ${player.name}.", NamedTextColor.GRAY))
                    1
                }))
                .then(Commands.literal("reset").then(Commands.argument("target", StringArgumentType.word()).executes { ctx ->
                    val target = StringArgumentType.getString(ctx, "target")
                    val reset = if (target.contains('.') || target.contains(':')) {
                        claims.resetIp(target)
                    } else {
                        Bukkit.getOfflinePlayerIfCached(target)?.uniqueId?.let(claims::resetAccount) ?: false
                    }
                    ctx.source.sender.sendMessage(Component.text(
                        if (reset) "$target can get the starter kit again." else "$target hasn't claimed the kit.",
                        NamedTextColor.GRAY,
                    ))
                    1
                }))
                .then(Commands.literal("reload").executes { ctx ->
                    kit.load()
                    ctx.source.sender.sendMessage(Component.text("StarterKit reloaded.", NamedTextColor.GRAY))
                    1
                })
                .build(),
            "Manage the starter kit.",
        )
    }
}
