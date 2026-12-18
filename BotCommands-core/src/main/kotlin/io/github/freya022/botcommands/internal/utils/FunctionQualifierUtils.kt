package io.github.freya022.botcommands.internal.utils

import io.github.freya022.botcommands.internal.utils.ReflectionUtils.declaringClass
import kotlin.reflect.KFunction

internal object FunctionQualifierUtils {
    internal fun getEffectiveName(name: String, func: KFunction<*>): String {
        return name.ifBlank { "${func.declaringClass.qualifiedName}.${func.name}" }
    }
}
