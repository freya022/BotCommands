package io.github.freya022.botcommands.internal.components.controller

import io.github.freya022.botcommands.api.components.ComponentInteractionFilter
import io.github.freya022.botcommands.api.components.annotations.RequiresComponents
import io.github.freya022.botcommands.api.core.service.annotations.BService
import io.github.freya022.botcommands.api.core.utils.unmodifiableView
import io.github.oshai.kotlinlogging.KotlinLogging

private val logger = KotlinLogging.logger { }

@BService
@RequiresComponents
internal class ComponentFilters internal constructor(filters: List<ComponentInteractionFilter>) {
    private val filters: Map<String, ComponentInteractionFilter> = filters.associateBy { it.javaClass.name }

    internal fun getFilters(qualifiedNames: Array<out String>): List<ComponentInteractionFilter> {
        return qualifiedNames.map { qualifiedName ->
            filters[qualifiedName] ?: return run {
                logger.warn { "Ignoring component interaction due to missing filter: '$qualifiedName'" }
                INVALID_FILTERS
            }
        }
    }

    companion {
        /**
         * As the component rejection handler is user-managed, we can't make our own filter.
         * So we return this sentinel value, which gets special handling by the listener.
         */
        private val INVALID_FILTERS: List<ComponentInteractionFilter> = ArrayList<ComponentInteractionFilter>(0).unmodifiableView()

        internal fun isInvalidFilters(filters: List<ComponentInteractionFilter>): Boolean {
            return filters === INVALID_FILTERS
        }
    }
}
