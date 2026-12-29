package dev.freya02.botcommands.jda.ktx.components

import net.dv8tion.jda.api.components.menu.MenuActionItem
import net.dv8tion.jda.api.components.overflowmenu.OverflowMenu
import net.dv8tion.jda.api.components.overflowmenu.OverflowMenuGroup
import net.dv8tion.jda.api.components.overflowmenu.OverflowMenuGroupChildComponent

private val DUMMY_OVERFLOW_MENU = OverflowMenu.ofSingleGroup(MenuActionItem.ofDefault("custom-id", "label"))

class InlineOverflowMenu : InlineComponent {

    private var overflowMenu = DUMMY_OVERFLOW_MENU

    override var uniqueId: Int
        get() = overflowMenu.uniqueId
        set(value) {
            overflowMenu = overflowMenu.withUniqueId(value)
        }

    val groups = mutableListOf<OverflowMenuGroup>()

    /**
     * Groups [OverflowMenuGroupChildComponent]s together, with an optional label at the top.
     * Groups also automatically have a separator between them. See [OverflowMenuGroup][net.dv8tion.jda.api.components.overflowmenu.OverflowMenuGroup].
     *
     * The constructed group is added automatically.
     *
     * @param components The components of the group
     * @param label      The label of this group, see [OverflowMenuGroup.withLabel]
     * @param block      Lambda allowing further configuration
     */
    inline fun group(
        label: String? = null,
        vararg components: OverflowMenuGroupChildComponent,
        block: InlineOverflowMenuGroup.() -> Unit = {},
    ) {
        this.groups += OverflowMenuGroup(label) {
            this.components += components
            block()
        }
    }

    /**
     * Groups [OverflowMenuGroupChildComponent]s together, with an optional label at the top.
     * Groups also automatically have a separator between them. See [OverflowMenuGroup][net.dv8tion.jda.api.components.overflowmenu.OverflowMenuGroup].
     *
     * The constructed group is added automatically.
     *
     * @param components The components of the group
     * @param label      The label of this group, see [OverflowMenuGroup.withLabel]
     * @param block      Lambda allowing further configuration
     */
    inline fun group(
        label: String? = null,
        components: Collection<OverflowMenuGroupChildComponent> = emptyList(),
        block: InlineOverflowMenuGroup.() -> Unit = {},
    ) {
        this.groups += OverflowMenuGroup(label) {
            this.components += components
            block()
        }
    }

    fun build(): OverflowMenu {
        return overflowMenu.withGroups(groups)
    }
}

/**
 * Small button-looking component with three dots, displays a pop-up with items when clicked.
 * See [OverflowMenu][net.dv8tion.jda.api.components.overflowmenu.OverflowMenu].
 *
 * This requires [Components V2][net.dv8tion.jda.api.utils.messages.MessageRequest.useComponentsV2] to be enabled.
 *
 * @param uniqueId    Unique identifier of this component
 * @param block       Lambda allowing further configuration
 */
inline fun OverflowMenu(uniqueId: Int = -1, block: InlineOverflowMenu.() -> Unit): OverflowMenu =
    InlineOverflowMenu()
        .apply {
            if (uniqueId != -1)
                this.uniqueId = uniqueId
            block()
        }
        .build()
