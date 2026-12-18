package dev.freya02.botcommands.jda.ktx.components

import net.dv8tion.jda.api.components.collapsible.Collapsible
import net.dv8tion.jda.api.components.collapsible.CollapsibleItem
import net.dv8tion.jda.api.components.collapsible.CollapsibleItemChildComponent
import net.dv8tion.jda.api.components.textdisplay.TextDisplay

private val DUMMY = Collapsible.of(CollapsibleItem.of("label", TextDisplay.of("a")))

class InlineCollapsible : InlineComponent {

    private var collapsible = DUMMY

    override var uniqueId: Int
        get() = collapsible.uniqueId
        set(value) {
            collapsible = collapsible.withUniqueId(value)
        }

    val items = mutableListOf<CollapsibleItem>()

    /**
     * See [CollapsibleItem][net.dv8tion.jda.api.components.collapsible.CollapsibleItem].
     *
     * This requires [Components V2][net.dv8tion.jda.api.utils.messages.MessageRequest.useComponentsV2] to be enabled.
     *
     * @param label       The label of this item, see [CollapsibleItem.withLabel]
     * @param description The description of this item. See [CollapsibleItem.withDescription]
     * @param expanded    Whether this collapsible item should be expanded by default. See [CollapsibleItem.withExpanded].
     * @param components  The components of this item
     * @param block       Lambda allowing further configuration
     *
     * @see CollapsibleItemChildComponent
     */
    inline fun item(
        label: String,
        description: String? = null,
        expanded: Boolean = false,
        vararg components: CollapsibleItemChildComponent,
        block: InlineCollapsibleItem.() -> Unit = {},
    ) {
        this.items += CollapsibleItem(label, description, expanded) {
            this.components += components
            block()
        }
    }

    /**
     * See [CollapsibleItem][net.dv8tion.jda.api.components.collapsible.CollapsibleItem].
     *
     * This requires [Components V2][net.dv8tion.jda.api.utils.messages.MessageRequest.useComponentsV2] to be enabled.
     *
     * @param label       The label of this item, see [CollapsibleItem.withLabel]
     * @param description The description of this item. See [CollapsibleItem.withDescription]
     * @param expanded    Whether this collapsible item should be expanded by default. See [CollapsibleItem.withExpanded].
     * @param components  The components of this item
     * @param block       Lambda allowing further configuration
     *
     * @see CollapsibleItemChildComponent
     */
    inline fun item(
        label: String,
        description: String? = null,
        expanded: Boolean = false,
        components: Collection<CollapsibleItemChildComponent>,
        block: InlineCollapsibleItem.() -> Unit = {},
    ) {
        this.items += CollapsibleItem(label, description, expanded) {
            this.components += components
            block()
        }
    }

    fun build(): Collapsible {
        return collapsible.withItems(items)
    }
}

/**
 * See [Collapsible][net.dv8tion.jda.api.components.collapsible.Collapsible].
 *
 * This requires [Components V2][net.dv8tion.jda.api.utils.messages.MessageRequest.useComponentsV2] to be enabled.
 *
 * @param uniqueId Unique identifier of this component
 * @param block    Lambda allowing further configuration
 *
 * @see CollapsibleItem
 */
inline fun Collapsible(uniqueId: Int = -1, block: InlineCollapsible.() -> Unit): Collapsible =
    InlineCollapsible()
        .apply {
            if (uniqueId != -1)
                this.uniqueId = uniqueId
            block()
        }
        .build()
