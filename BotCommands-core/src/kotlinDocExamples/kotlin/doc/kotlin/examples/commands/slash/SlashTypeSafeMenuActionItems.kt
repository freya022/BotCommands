package doc.kotlin.examples.commands.slash

import dev.freya02.botcommands.jda.ktx.components.OverflowMenu
import dev.freya02.botcommands.jda.ktx.components.into
import dev.freya02.botcommands.jda.ktx.coroutines.await
import dev.freya02.botcommands.jda.ktx.messages.reply_
import io.github.freya022.botcommands.api.commands.annotations.Command
import io.github.freya022.botcommands.api.commands.application.slash.GuildSlashEvent
import io.github.freya022.botcommands.api.commands.application.slash.annotations.JDASlashCommand
import io.github.freya022.botcommands.api.commands.application.slash.annotations.SlashOption
import io.github.freya022.botcommands.api.components.MenuActionItems
import io.github.freya022.botcommands.api.components.annotations.ComponentData
import io.github.freya022.botcommands.api.components.annotations.JDAMenuActionItemListener
import io.github.freya022.botcommands.api.components.annotations.RequiresComponents
import io.github.freya022.botcommands.api.components.builder.bindWith
import io.github.freya022.botcommands.api.components.event.MenuActionItemEvent

@Command
@RequiresComponents
class SlashTypeSafeMenuActionItems(private val menuActionItems: MenuActionItems) {
    @JDASlashCommand(name = "type_safe_menu_action_items", description = "Demo of Kotlin type-safe bindings")
    suspend fun onSlashTypeSafeMenuActionItems(event: GuildSlashEvent, @SlashOption argument: String) {
        val menu = OverflowMenu {
            group {
                components += menuActionItems.ofDefault("Click me").persistent {
                    bindWith(::onClick, argument)
                }
            }
        }

        event.replyComponents(menu.into()).await()
    }

    @JDAMenuActionItemListener
    suspend fun onClick(event: MenuActionItemEvent, @ComponentData argument: String) {
        event.reply_("The argument was: $argument", ephemeral = true).await()
    }
}
