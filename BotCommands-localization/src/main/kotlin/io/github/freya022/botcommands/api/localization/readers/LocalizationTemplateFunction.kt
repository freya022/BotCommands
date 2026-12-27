package io.github.freya022.botcommands.api.localization.readers

import io.github.freya022.botcommands.api.core.BContext
import io.github.freya022.botcommands.api.localization.DefaultLocalizationTemplate
import io.github.freya022.botcommands.api.localization.LocalizationTemplate
import java.util.*

/**
 * Converts a localization template and its locale into a [LocalizationTemplate].
 *
 * @see createDefault
 */
fun interface LocalizationTemplateFunction {

    fun apply(template: String, locale: Locale): LocalizationTemplate

    companion {

        /**
         * Creates a [LocalizationTemplateFunction] returning [DefaultLocalizationTemplate].
         */
        fun createDefault(context: BContext): LocalizationTemplateFunction =
            LocalizationTemplateFunction { template, locale ->
                DefaultLocalizationTemplate(context, template, locale)
            }
    }
}
