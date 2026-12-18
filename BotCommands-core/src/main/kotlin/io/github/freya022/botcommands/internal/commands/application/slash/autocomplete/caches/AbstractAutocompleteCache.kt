package io.github.freya022.botcommands.internal.commands.application.slash.autocomplete.caches

import io.github.freya022.botcommands.internal.commands.application.slash.autocomplete.AutocompleteHandler
import io.github.freya022.botcommands.internal.commands.application.slash.autocomplete.AutocompleteInfo
import net.dv8tion.jda.api.events.interaction.command.CommandAutoCompleteInteractionEvent
import net.dv8tion.jda.api.interactions.commands.Command

internal sealed class AbstractAutocompleteCache {
    abstract suspend fun retrieveAndCall(
        handler: AutocompleteHandler,
        event: CommandAutoCompleteInteractionEvent,
        valueComputer: suspend (CommandAutoCompleteInteractionEvent) -> List<Command.Choice>
    ): List<Command.Choice>

    abstract fun invalidate()

    companion {
        //In case more caches are to come
        internal fun fromMode(autocompleteInfo: AutocompleteInfo): AbstractAutocompleteCache {
            val autocompleteCache = autocompleteInfo.autocompleteCache ?: return NoCacheAutocomplete
            return ConstantByKeyAutocompleteCache(autocompleteCache)
        }
    }
}
