package io.github.freya022.botcommands.internal.components.handler

import io.github.freya022.botcommands.api.components.annotations.JDAButtonListener
import io.github.freya022.botcommands.api.components.annotations.JDAMenuActionItemListener
import io.github.freya022.botcommands.api.components.annotations.JDASelectMenuListener
import io.github.freya022.botcommands.api.components.annotations.RequiresComponents
import io.github.freya022.botcommands.api.components.event.ButtonEvent
import io.github.freya022.botcommands.api.components.event.EntitySelectEvent
import io.github.freya022.botcommands.api.components.event.MenuActionItemEvent
import io.github.freya022.botcommands.api.components.event.StringSelectEvent
import io.github.freya022.botcommands.api.core.service.annotations.BService
import io.github.freya022.botcommands.api.core.utils.findAnnotationRecursive
import io.github.freya022.botcommands.internal.core.BContextImpl
import io.github.freya022.botcommands.internal.core.requiredFilter
import io.github.freya022.botcommands.internal.core.service.FunctionAnnotationsMap
import io.github.freya022.botcommands.internal.utils.*
import net.dv8tion.jda.api.events.interaction.component.GenericSelectMenuInteractionEvent

@BService
@RequiresComponents
internal class ComponentHandlerContainer(context: BContextImpl, functionAnnotationsMap: FunctionAnnotationsMap) {
    private val buttonMap: MutableMap<String, ComponentDescriptor> = hashMapOf()
    private val selectMap: MutableMap<String, ComponentDescriptor> = hashMapOf()
    private val menuActionItems: MutableMap<String, ComponentDescriptor> = hashMapOf()

    init {
        functionAnnotationsMap.get<JDAButtonListener>()
            .requiredFilter(FunctionFilter.nonStatic())
            .requiredFilter(FunctionFilter.firstArg(ButtonEvent::class))
            .forEach {
                val handlerName = FunctionQualifierUtils.getEffectiveName(it.function.findAnnotationRecursive<JDAButtonListener>()!!.name, it.function)

                val descriptor = try {
                    ComponentDescriptor(context, it.function, ButtonEvent::class)
                } catch (e: Exception) {
                    e.rethrowAt("Unable to process button handler", it.function)
                }
                val oldDescriptor = buttonMap.put(handlerName, descriptor)
                if (oldDescriptor != null) {
                    throwArgument("Tried to override a button handler, old method: ${oldDescriptor.function.shortSignature}, new method: ${it.function.shortSignature}")
                }
            }

        functionAnnotationsMap.get<JDASelectMenuListener>()
            .requiredFilter(FunctionFilter.nonStatic())
            .requiredFilter(FunctionFilter.firstArg(StringSelectEvent::class, EntitySelectEvent::class))
            .forEach {
                val handlerName = FunctionQualifierUtils.getEffectiveName(it.function.findAnnotationRecursive<JDASelectMenuListener>()!!.name, it.function)

                val oldDescriptor = try {
                    selectMap.put(handlerName, ComponentDescriptor(context, it.function, GenericSelectMenuInteractionEvent::class))
                } catch (e: Exception) {
                    e.rethrowAt("Unable to process select menu handler", it.function)
                }
                if (oldDescriptor != null) {
                    throwArgument("Tried to override a select menu handler, old method: ${oldDescriptor.function.shortSignature}, new method: ${it.function.shortSignature}")
                }
            }

        functionAnnotationsMap.get<JDAMenuActionItemListener>()
            .requiredFilter(FunctionFilter.nonStatic())
            .requiredFilter(FunctionFilter.firstArg(MenuActionItemEvent::class))
            .forEach {
                val handlerName = FunctionQualifierUtils.getEffectiveName(it.function.findAnnotationRecursive<JDAMenuActionItemListener>()!!.name, it.function)

                val oldDescriptor = try {
                    menuActionItems.put(handlerName, ComponentDescriptor(context, it.function, MenuActionItemEvent::class))
                } catch (e: Exception) {
                    e.rethrowAt("Unable to process menu action item handler", it.function)
                }
                if (oldDescriptor != null) {
                    throwArgument("Tried to override a menu action item handler, old method: ${oldDescriptor.function.shortSignature}, new method: ${it.function.shortSignature}")
                }
            }
    }

    fun getButtonDescriptor(handlerName: String) = buttonMap[handlerName]
    fun getSelectMenuDescriptor(handlerName: String) = selectMap[handlerName]
    fun getMenuActionItemDescriptor(handlerName: String) = menuActionItems[handlerName]
}
