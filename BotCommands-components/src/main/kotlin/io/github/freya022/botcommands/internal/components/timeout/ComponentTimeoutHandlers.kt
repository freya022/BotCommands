package io.github.freya022.botcommands.internal.components.timeout

import io.github.freya022.botcommands.api.components.annotations.ComponentTimeoutHandler
import io.github.freya022.botcommands.api.components.annotations.RequiresComponents
import io.github.freya022.botcommands.api.components.data.ComponentTimeoutData
import io.github.freya022.botcommands.api.core.service.annotations.BService
import io.github.freya022.botcommands.api.core.utils.findAnnotationRecursive
import io.github.freya022.botcommands.internal.core.BContextImpl
import io.github.freya022.botcommands.internal.core.reflection.toMemberParamFunction
import io.github.freya022.botcommands.internal.core.requiredFilter
import io.github.freya022.botcommands.internal.core.service.FunctionAnnotationsMap
import io.github.freya022.botcommands.internal.utils.FunctionFilter
import io.github.freya022.botcommands.internal.utils.FunctionQualifierUtils

@BService
@RequiresComponents
internal class ComponentTimeoutHandlers(context: BContextImpl, functionAnnotationsMap: FunctionAnnotationsMap) : TimeoutHandlerContainer {
    private val map: Map<String, TimeoutDescriptor<ComponentTimeoutData>> =
        functionAnnotationsMap.get<ComponentTimeoutHandler>()
            .requiredFilter(FunctionFilter.nonStatic())
            .requiredFilter(FunctionFilter.firstArg(ComponentTimeoutData::class))
            .associate {
                val function = it.function
                val componentTimeoutHandler = function.findAnnotationRecursive<ComponentTimeoutHandler>()!!

                val effectiveName = FunctionQualifierUtils.getEffectiveName(componentTimeoutHandler.name, function)
                val descriptor = TimeoutDescriptor(context, it.toMemberParamFunction<ComponentTimeoutData>(), ComponentTimeoutData::class)

                effectiveName to descriptor
            }

    override operator fun get(handlerName: String) = map[handlerName]
}
