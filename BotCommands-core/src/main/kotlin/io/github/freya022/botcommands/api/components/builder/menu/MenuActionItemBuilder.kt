package io.github.freya022.botcommands.api.components.builder.menu

import io.github.freya022.botcommands.api.components.MenuActionItem
import io.github.freya022.botcommands.api.components.builder.BaseComponentBuilder
import javax.annotation.CheckReturnValue

interface MenuActionItemBuilder<T : MenuActionItemBuilder<T>> : BaseComponentBuilder<T> {
    @CheckReturnValue
    fun build(): MenuActionItem
}
