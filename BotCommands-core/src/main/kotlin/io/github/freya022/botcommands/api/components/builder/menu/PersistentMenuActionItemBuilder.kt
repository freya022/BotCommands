package io.github.freya022.botcommands.api.components.builder.menu

import io.github.freya022.botcommands.api.components.builder.IPersistentActionableComponent
import io.github.freya022.botcommands.api.components.builder.IPersistentTimeoutableComponent

interface PersistentMenuActionItemBuilder : MenuActionItemBuilder<PersistentMenuActionItemBuilder>,
                                            IPersistentActionableComponent<PersistentMenuActionItemBuilder>,
                                            IPersistentTimeoutableComponent<PersistentMenuActionItemBuilder>
