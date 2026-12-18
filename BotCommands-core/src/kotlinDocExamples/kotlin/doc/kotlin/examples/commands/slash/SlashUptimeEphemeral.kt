package doc.kotlin.examples.commands.slash

import dev.freya02.botcommands.jda.ktx.coroutines.await
import dev.freya02.botcommands.jda.ktx.messages.reply_
import dev.freya02.jda.emojis.unicode.Emojis
import io.github.freya022.botcommands.api.commands.annotations.Command
import io.github.freya022.botcommands.api.commands.application.slash.GuildSlashEvent
import io.github.freya022.botcommands.api.commands.application.slash.annotations.JDASlashCommand
import io.github.freya022.botcommands.api.components.MenuActionItems
import io.github.freya022.botcommands.api.components.annotations.RequiresComponents

@Command
@RequiresComponents
class SlashUptimeEphemeral(private val menuActionItems: MenuActionItems) {
    @JDASlashCommand(name = "uptime", description = "Sends uptime of the bot")
    suspend fun onSlashUptime(event: GuildSlashEvent) {
        // An overflow menu with an item to restart the bot
        // In a real situation you should use overflow menus when you have multiple items
        event.reply_(useComponentsV2 = true, ephemeral = true) {
            actionRow {
                overflowMenu {
                    group {
                        components += menuActionItems.ofDanger("Restart", Emojis.ARROWS_COUNTERCLOCKWISE, "Restarts the bot").ephemeral {
                            singleUse = true // Discard once used
                            addUsers(event.user) // Only the caller can use the item
                            bindTo { event ->
                                event.reply("Restarting!").setEphemeral(true).queue()
                            }
                        }
                    }
                }
            }
        }.await()
    }
}
