package dev.freya02.botcommands.jda.ktx.components

import net.dv8tion.jda.api.components.menu.MenuActionItem
import net.dv8tion.jda.api.components.overflowmenu.OverflowMenuGroup
import net.dv8tion.jda.api.components.overflowmenu.OverflowMenuGroupChildComponent
import net.dv8tion.jda.api.entities.emoji.Emoji

private val DUMMY_OVERFLOW_MENU_GROUP = OverflowMenuGroup.of(MenuActionItem.ofDefault("custom-id", "label"))

@InlineComponentDSL
class InlineOverflowMenuGroup {

    private var group = DUMMY_OVERFLOW_MENU_GROUP

    /** The label displayed at the top, see [OverflowMenuGroup.withLabel] */
    var label: String?
        get() = group.label
        set(value) {
            group = group.withLabel(value)
        }

    val components = mutableListOf<OverflowMenuGroupChildComponent>()

    /** See [MenuActionItem.ofLink] */
    fun linkItem(url: String, label: String, emoji: Emoji? = null, description: String? = null, disabled: Boolean = false) {
        var item = MenuActionItem.ofLink(url, label, emoji, description)
        if (disabled) {
            item = item.asDisabled()
        }
        components += item
    }

    fun build(): OverflowMenuGroup {
        return group.withComponents(components)
    }
}

/**
 * Groups [OverflowMenuGroupChildComponent]s together, with an optional label at the top.
 * Groups also automatically have a separator between them. See [OverflowMenuGroup][net.dv8tion.jda.api.components.overflowmenu.OverflowMenuGroup].
 *
 * @param label      The label of this group, see [OverflowMenuGroup.withLabel]
 * @param block      Lambda allowing further configuration
 */
inline fun OverflowMenuGroup(label: String? = null, block: InlineOverflowMenuGroup.() -> Unit): OverflowMenuGroup =
    InlineOverflowMenuGroup()
        .apply {
            if (label != null)
                this.label = label
            block()
        }
        .build()
