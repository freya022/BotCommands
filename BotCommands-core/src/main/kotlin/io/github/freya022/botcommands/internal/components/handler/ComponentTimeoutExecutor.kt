package io.github.freya022.botcommands.internal.components.handler

import io.github.freya022.botcommands.api.components.annotations.ComponentTimeoutHandler
import io.github.freya022.botcommands.api.components.annotations.GroupTimeoutHandler
import io.github.freya022.botcommands.api.components.annotations.RequiresComponents
import io.github.freya022.botcommands.api.components.data.ComponentTimeoutData
import io.github.freya022.botcommands.api.components.data.GroupTimeoutData
import io.github.freya022.botcommands.api.components.serialization.SerializedComponentData
import io.github.freya022.botcommands.api.core.service.annotations.BService
import io.github.freya022.botcommands.internal.components.ComponentType
import io.github.freya022.botcommands.internal.components.data.ComponentData
import io.github.freya022.botcommands.internal.components.data.ComponentGroupData
import io.github.freya022.botcommands.internal.components.data.timeout.EphemeralTimeout
import io.github.freya022.botcommands.internal.components.data.timeout.PersistentTimeout
import io.github.freya022.botcommands.internal.components.timeout.ComponentTimeoutHandlers
import io.github.freya022.botcommands.internal.components.timeout.GroupTimeoutHandlers
import io.github.freya022.botcommands.internal.components.timeout.TimeoutDescriptor
import io.github.freya022.botcommands.internal.components.timeout.options.TimeoutHandlerOption
import io.github.freya022.botcommands.internal.core.options.OptionImpl
import io.github.freya022.botcommands.internal.core.options.OptionType
import io.github.freya022.botcommands.internal.parameters.ServiceMethodOption
import io.github.freya022.botcommands.internal.utils.*
import io.github.oshai.kotlinlogging.KotlinLogging

private val logger = KotlinLogging.logger { }

@BService
@RequiresComponents
internal class ComponentTimeoutExecutor internal constructor(
    private val groupTimeoutHandlers: GroupTimeoutHandlers,
    private val componentTimeoutHandlers: ComponentTimeoutHandlers,
) {
    internal suspend fun handleTimeout(component: ComponentData) {
        val componentTimeout = component.timeout

        if (componentTimeout is PersistentTimeout) {
            val handlerName = componentTimeout.handlerName
            val descriptor = when (component.componentType) {
                ComponentType.GROUP ->
                    groupTimeoutHandlers[handlerName]
                        ?: return logger.warn { "Missing ${annotationRef<GroupTimeoutHandler>()} named '$handlerName'" }

                else ->
                    componentTimeoutHandlers[handlerName]
                        ?: return logger.warn { "Missing ${annotationRef<ComponentTimeoutHandler>()} named '$handlerName'" }
            }

            val firstParameter: Any = when (component.componentType) {
                ComponentType.GROUP -> GroupTimeoutData((component as ComponentGroupData).componentIds)
                ComponentType.BUTTON, ComponentType.SELECT_MENU, ComponentType.MENU_ACTION_ITEM -> ComponentTimeoutData(component.internalId)
            }

            val userData = componentTimeout.userData
            if (userData.size != descriptor.optionSize) {
                return logger.warn {
                    """
                        Mismatch between component options and ${descriptor.function.shortSignature}
                        Component had ${userData.size} options, function has ${descriptor.optionSize} options
                        Component raw data: $userData
                    """.trimIndent()
                }
            }

            context(descriptor) {
                handlePersistentTimeout(firstParameter, userData.iterator())
            }
        } else if (componentTimeout is EphemeralTimeout) {
            componentTimeout.handler()
        }
    }

    context(descriptor: TimeoutDescriptor<*>)
    private suspend fun handlePersistentTimeout(
        firstArgument: Any,
        userDataIterator: Iterator<SerializedComponentData?>,
    ): Boolean {
        val optionValues = descriptor.parameters.mapOptions { option ->
            if (tryInsertOption(option, this, userDataIterator) == InsertOptionResult.ABORT)
                return false
        }

        val _ = descriptor.methodAccessor.callSuspend(descriptor.parameters.mapFinalParameters(firstArgument, optionValues))

        return true
    }

    private suspend fun tryInsertOption(
        option: OptionImpl,
        optionMap: MutableMap<OptionImpl, Any?>,
        userDataIterator: Iterator<SerializedComponentData?>
    ): InsertOptionResult {
        val value = when (option.optionType) {
            OptionType.OPTION -> {
                option as TimeoutHandlerOption

                userDataIterator.next()?.let { option.resolver.resolveSuspend(option, it) }
            }

            OptionType.SERVICE -> (option as ServiceMethodOption).getService()
            OptionType.CUSTOM, OptionType.GENERATED -> throwInternal("${option.optionType} has not been implemented")
        }

        return tryInsertNullableOption(value, option, optionMap)
    }
}
