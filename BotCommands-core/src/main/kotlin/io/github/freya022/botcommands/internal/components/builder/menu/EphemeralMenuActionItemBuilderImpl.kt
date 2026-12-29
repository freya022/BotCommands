package io.github.freya022.botcommands.internal.components.builder.menu

import io.github.freya022.botcommands.api.components.builder.menu.EphemeralMenuActionItemBuilder
import io.github.freya022.botcommands.api.components.event.MenuActionItemEvent
import io.github.freya022.botcommands.internal.components.LifetimeType
import io.github.freya022.botcommands.internal.components.builder.InstanceRetriever
import io.github.freya022.botcommands.internal.components.builder.mixin.IEphemeralActionableComponentMixin
import io.github.freya022.botcommands.internal.components.builder.mixin.IEphemeralTimeoutableComponentMixin
import io.github.freya022.botcommands.internal.components.builder.mixin.impl.EphemeralActionableComponentImpl
import io.github.freya022.botcommands.internal.components.builder.mixin.impl.EphemeralTimeoutableComponentImpl
import io.github.freya022.botcommands.internal.components.controller.ComponentController
import net.dv8tion.jda.api.components.menu.MenuActionItem
import net.dv8tion.jda.api.entities.emoji.Emoji

@PublishedApi
internal class EphemeralMenuActionItemBuilderImpl internal constructor(
    componentController: ComponentController,
    style: MenuActionItem.Style,
    label: String,
    emoji: Emoji?,
    description: String?,
    disabled: Boolean,
    instanceRetriever: InstanceRetriever<EphemeralMenuActionItemBuilder>
) : AbstractMenuActionItemBuilder<EphemeralMenuActionItemBuilder>(componentController, style, label, emoji, description, disabled, instanceRetriever),
    EphemeralMenuActionItemBuilder,
    IEphemeralActionableComponentMixin<EphemeralMenuActionItemBuilder, MenuActionItemEvent> by EphemeralActionableComponentImpl(componentController.context, instanceRetriever),
    IEphemeralTimeoutableComponentMixin<EphemeralMenuActionItemBuilder> by EphemeralTimeoutableComponentImpl(instanceRetriever) {

    override val lifetimeType: LifetimeType get() = LifetimeType.EPHEMERAL
    override val instance: EphemeralMenuActionItemBuilderImpl get() = this

    init {
        instanceRetriever.instance = this
    }
}
