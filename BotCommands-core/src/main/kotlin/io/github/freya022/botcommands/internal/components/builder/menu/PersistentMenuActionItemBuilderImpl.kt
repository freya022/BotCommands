package io.github.freya022.botcommands.internal.components.builder.menu

import io.github.freya022.botcommands.api.components.builder.menu.PersistentMenuActionItemBuilder
import io.github.freya022.botcommands.internal.components.ComponentType
import io.github.freya022.botcommands.internal.components.LifetimeType
import io.github.freya022.botcommands.internal.components.builder.InstanceRetriever
import io.github.freya022.botcommands.internal.components.builder.mixin.IPersistentActionableComponentMixin
import io.github.freya022.botcommands.internal.components.builder.mixin.IPersistentTimeoutableComponentMixin
import io.github.freya022.botcommands.internal.components.builder.mixin.impl.PersistentActionableComponentImpl
import io.github.freya022.botcommands.internal.components.builder.mixin.impl.PersistentTimeoutableComponentImpl
import io.github.freya022.botcommands.internal.components.controller.ComponentController
import net.dv8tion.jda.api.components.menu.MenuActionItem
import net.dv8tion.jda.api.entities.emoji.Emoji

@PublishedApi
internal class PersistentMenuActionItemBuilderImpl internal constructor(
    componentController: ComponentController,
    style: MenuActionItem.Style,
    label: String,
    emoji: Emoji?,
    description: String?,
    disabled: Boolean,
    instanceRetriever: InstanceRetriever<PersistentMenuActionItemBuilder>
) : AbstractMenuActionItemBuilder<PersistentMenuActionItemBuilder>(componentController, style, label, emoji, description, disabled, instanceRetriever),
    PersistentMenuActionItemBuilder,
    IPersistentActionableComponentMixin<PersistentMenuActionItemBuilder> by PersistentActionableComponentImpl(componentController.context, ComponentType.MENU_ACTION_ITEM, instanceRetriever),
    IPersistentTimeoutableComponentMixin<PersistentMenuActionItemBuilder> by PersistentTimeoutableComponentImpl(componentController.context, ComponentType.MENU_ACTION_ITEM, instanceRetriever) {

    override val lifetimeType: LifetimeType get() = LifetimeType.PERSISTENT
    override val instance: PersistentMenuActionItemBuilderImpl get() = this

    init {
        instanceRetriever.instance = this
    }
}
