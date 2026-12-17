package io.github.freya022.botcommands.api.components.annotations

import io.github.freya022.botcommands.api.components.builder.group.ComponentGroupBuilder
import io.github.freya022.botcommands.api.components.builder.timeoutWith
import io.github.freya022.botcommands.api.components.data.GroupTimeoutData
import io.github.freya022.botcommands.api.core.options.annotations.Aggregate
import io.github.freya022.botcommands.api.core.service.annotations.BService

/**
 * Declares this function as a component group timeout handler with the given name.
 *
 * ### Requirements
 * - The declaring class must be annotated with [@BService][BService].
 * - The annotation value to have same name as the one given to [ComponentGroupBuilder.timeout], however,
 * it can be omitted if you use the type-safe [timeoutWith] extensions.
 * - First parameter must be [GroupTimeoutData].
 *
 * ### Option types
 * - User data: Uses [@TimeoutData][TimeoutData].
 * - Service options: No annotation, however, I recommend injecting the service in the class instead.
 *
 * @see ComponentGroupBuilder.timeout
 *
 * @see Aggregate @Aggregate
 */
@Target(AnnotationTarget.FUNCTION)
annotation class GroupTimeoutHandler(
    /**
     * Name of the timeout handler, referenced by [ComponentGroupBuilder.timeout].
     *
     * This can be omitted if you use the type-safe [timeoutWith] extensions.
     *
     * Defaults to `FullyQualifiedClassName.methodName`.
     */
    @get:JvmName("value") val name: String = ""
)
