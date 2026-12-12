package io.github.freya022.botcommands.api.components.builder.menu

import io.github.freya022.botcommands.api.components.builder.IEphemeralActionableComponent
import io.github.freya022.botcommands.api.components.builder.IEphemeralTimeoutableComponent
import io.github.freya022.botcommands.api.components.event.MenuActionItemEvent

interface EphemeralMenuActionItemBuilder : MenuActionItemBuilder<EphemeralMenuActionItemBuilder>,
                                           IEphemeralActionableComponent<EphemeralMenuActionItemBuilder, MenuActionItemEvent>,
                                           IEphemeralTimeoutableComponent<EphemeralMenuActionItemBuilder>
