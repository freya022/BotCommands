package io.github.freya022.botcommands.components

import dev.freya02.botcommands.helpers.AbstractIntegrationTest
import io.github.freya022.botcommands.api.components.Buttons
import io.github.freya022.botcommands.api.components.MenuActionItems
import io.github.freya022.botcommands.api.core.service.getService
import io.github.freya022.botcommands.helpers.db.TestH2Source
import io.github.freya022.botcommands.internal.components.controller.ComponentController
import net.dv8tion.jda.api.components.overflowmenu.OverflowMenu
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

object ComponentTests : AbstractIntegrationTest() {
    private val buttons: Buttons
        get() = context.getService()
    private val menuActionItems: MenuActionItems
        get() = context.getService()
    private val componentController: ComponentController
        get() = context.getService()

    @Test
    suspend fun `Group delete results in owned components deleted`() {
        createTest(components = true) {
            addClass<TestH2Source>()
        }

        val button = buttons.primary("test").persistent { }
        val group = buttons.group(button).ephemeral { }

        buttons.deleteComponents(group)

        assertNull(componentController.getActiveComponent(group.internalId))
        assertNull(componentController.getActiveComponent(button.internalId))
    }

    @Test
    suspend fun `Component delete results in owner group deleted`() {
        createTest(components = true) {
            addClass<TestH2Source>()
        }

        val button = buttons.primary("test").persistent { }
        val group = buttons.group(button).ephemeral { }

        buttons.deleteComponents(button)

        assertNull(componentController.getActiveComponent(group.internalId))
        assertNull(componentController.getActiveComponent(button.internalId))
    }

    // This tests the constraint was properly removed on H2
    @Test
    suspend fun `Insert MenuActionItem`() {
        createTest(components = true) {
            addClass<TestH2Source>()
        }

        val _ = OverflowMenu.ofSingleGroup(menuActionItems.ofDefault("label").persistent { })
    }
}
