package io.github.freya022.botcommands.internal.components

import io.github.freya022.botcommands.api.components.MenuActionItem
import io.github.freya022.botcommands.api.components.event.MenuActionItemEvent
import io.github.freya022.botcommands.internal.components.controller.ComponentController
import io.github.freya022.botcommands.internal.utils.throwInternal
import net.dv8tion.jda.api.components.menu.MenuActionItem as JDAMenuActionItem
import net.dv8tion.jda.api.components.overflowmenu.OverflowMenuGroupChildComponentUnion
import net.dv8tion.jda.api.entities.emoji.Emoji

internal class MenuActionItemImpl internal constructor(
    componentController: ComponentController,
    override val internalId: Int,
    private val item: JDAMenuActionItem,
) : AbstractAwaitableComponentImpl<MenuActionItemEvent>(componentController, item),
    MenuActionItem,
    JDAMenuActionItem by item,
    OverflowMenuGroupChildComponentUnion {

    override fun withUniqueId(uniqueId: Int): MenuActionItemImpl {
        return MenuActionItemImpl(componentController, internalId, item.withUniqueId(uniqueId))
    }

    override fun withCustomId(customId: String): MenuActionItemImpl {
        return MenuActionItemImpl(componentController, internalId, item.withCustomId(customId))
    }

    override fun withDisabled(disabled: Boolean): MenuActionItemImpl {
        return MenuActionItemImpl(componentController, internalId, item.withDisabled(disabled))
    }

    override fun withEmoji(emoji: Emoji?): MenuActionItemImpl {
        return MenuActionItemImpl(componentController, internalId, item.withEmoji(emoji))
    }

    override fun withLabel(label: String): MenuActionItemImpl {
        return MenuActionItemImpl(componentController, internalId, item.withLabel(label))
    }

    override fun withDescription(description: String?): MenuActionItemImpl {
        return MenuActionItemImpl(componentController, internalId, item.withDescription(description))
    }

    override fun withUrl(url: String): Nothing = super.withUrl(url)

    override fun withStyle(style: JDAMenuActionItem.Style): MenuActionItemImpl {
        return MenuActionItemImpl(componentController, internalId, item.withStyle(style))
    }

    override fun getCustomId(): String = item.customId ?: throwInternal("BC components cannot have null IDs")

    override fun getUrl(): String? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as MenuActionItemImpl

        return item == other.item
    }

    override fun hashCode(): Int {
        return item.hashCode()
    }

    override fun toString(): String {
        return item.toString()
    }
}
