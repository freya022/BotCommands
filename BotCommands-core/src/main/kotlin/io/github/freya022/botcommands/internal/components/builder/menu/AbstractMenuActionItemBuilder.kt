package io.github.freya022.botcommands.internal.components.builder.menu

import io.github.freya022.botcommands.api.components.MenuActionItem
import io.github.freya022.botcommands.api.components.builder.menu.MenuActionItemBuilder
import io.github.freya022.botcommands.internal.components.ComponentType
import io.github.freya022.botcommands.internal.components.MenuActionItemImpl
import io.github.freya022.botcommands.internal.components.builder.AbstractComponentBuilder
import io.github.freya022.botcommands.internal.components.builder.InstanceRetriever
import io.github.freya022.botcommands.internal.components.controller.ComponentController
import kotlinx.coroutines.runBlocking
import net.dv8tion.jda.api.components.menu.MenuActionItem as JDAMenuActionItem
import net.dv8tion.jda.api.entities.emoji.Emoji

@PublishedApi
internal sealed class AbstractMenuActionItemBuilder<T : MenuActionItemBuilder<T>>(
    private val componentController: ComponentController,
    private val style: JDAMenuActionItem.Style,
    private val label: String,
    private val emoji: Emoji?,
    private val description: String?,
    private val disabled: Boolean,
    instanceRetriever: InstanceRetriever<T>
) : AbstractComponentBuilder<T>(instanceRetriever),
    MenuActionItemBuilder<T> {

    final override val componentType: ComponentType = ComponentType.MENU_ACTION_ITEM

    private var built = false

    override fun build(): MenuActionItem = runBlocking { buildSuspend() }

    @PublishedApi
    internal suspend fun buildSuspend(): MenuActionItem {
        check(!built) { "Cannot build components more than once" }
        built = true

        return componentController.withNewComponent(this) { internalId, componentId ->
            var item = JDAMenuActionItem.of(style, componentId, label, emoji, description)
            if (disabled) {
                item = item.asDisabled()
            }

            MenuActionItemImpl(componentController, internalId, item)
        }
    }
}
