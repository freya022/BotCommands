package io.github.freya022.botcommands.api.components

import io.github.freya022.botcommands.api.components.event.MenuActionItemEvent
import net.dv8tion.jda.api.components.menu.MenuActionItem as JDAMenuActionItem
import net.dv8tion.jda.api.entities.emoji.Emoji

interface MenuActionItem : JDAMenuActionItem,
                           AwaitableComponent<MenuActionItemEvent>,
                           IGroupHolder {

    override fun asDisabled(): MenuActionItem = withDisabled(true)

    override fun asEnabled(): MenuActionItem = withDisabled(false)

    override fun withUniqueId(uniqueId: Int): MenuActionItem

    override fun withCustomId(customId: String): MenuActionItem

    override fun withDisabled(disabled: Boolean): MenuActionItem

    override fun withEmoji(emoji: Emoji?): MenuActionItem

    override fun withLabel(label: String): MenuActionItem

    override fun withDescription(description: String?): MenuActionItem

    override fun withUrl(url: String): Nothing =
        throw UnsupportedOperationException("This type of item cannot contain URLs")

    override fun withStyle(style: JDAMenuActionItem.Style): MenuActionItem

    override fun getCustomId(): String
}
