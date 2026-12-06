package io.github.freya022.botcommands.api.components.annotations

import io.github.freya022.botcommands.api.commands.annotations.Command
import io.github.freya022.botcommands.api.components.Components
import io.github.freya022.botcommands.api.components.builder.bindWith
import io.github.freya022.botcommands.api.components.builder.menu.PersistentMenuActionItemBuilder
import io.github.freya022.botcommands.api.components.event.MenuActionItemEvent
import io.github.freya022.botcommands.api.core.annotations.Handler
import io.github.freya022.botcommands.api.core.options.annotations.Aggregate
import io.github.freya022.botcommands.api.localization.annotations.LocalizationBundle
import io.github.freya022.botcommands.api.localization.context.AppLocalizationContext
import io.github.freya022.botcommands.api.parameters.resolvers.ICustomResolver
import io.github.freya022.botcommands.internal.utils.ReflectionUtils.declaringClass
import kotlin.reflect.KFunction

/**
 * Declares this function as a menu action item listener with the given name.
 *
 * ### Requirements
 * - The declaring class must be annotated with [@Handler][Handler] or [@Command][Command].
 * - The annotation value to have same name as the one given to [PersistentMenuActionItemBuilder.bindTo], however,
 * it can be omitted if you use the type-safe [bindWith] extensions.
 * - First parameter must be [MenuActionItemEvent].
 *
 * ### Option types
 * - User data: Uses [@ComponentData][ComponentData], the order must match the data passed when creating the menu action item.
 * - [AppLocalizationContext]: Uses [@LocalizationBundle][LocalizationBundle].
 * - Custom options: No annotation, additional types can be added by implementing [ICustomResolver].
 * - Service options: No annotation, however, I recommend injecting the service in the class instead.
 *
 * ### Type-safe bindings in Kotlin
 * You can use the [bindWith] extensions to safely pass data,
 * in this case you don't need to set the listener name:
 * ```kt
 * @Command
 * @RequiresComponents
 * class SlashTypeSafeMenuActionItems(private val menuActionItems: MenuActionItems) {
 *     @JDASlashCommand(name = "type_safe_menu_action_items", description = "Demo of Kotlin type-safe bindings")
 *     suspend fun onSlashTypeSafeMenuActionItems(event: GuildSlashEvent, @SlashOption argument: String) {
 *         val menu = OverflowMenu {
 *             group {
 *                 components += menuActionItems.ofDefault("Click me").persistent {
 *                     bindWith(::onClick, argument)
 *                 }
 *             }
 *         }
 *
 *         event.replyComponents(menu.into()).await()
 *     }
 *
 *     @JDAMenuActionItemListener
 *     suspend fun onClick(event: MenuActionItemEvent, @ComponentData argument: String) {
 *         event.reply_("The argument was: $argument", ephemeral = true).await()
 *     }
 * }
 * ```
 *
 * @see Components
 * @see Aggregate @Aggregate
 */
@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class JDAMenuActionItemListener(
    /**
     * Name of the menu action item listener, referenced by [PersistentMenuActionItemBuilder.bindTo].
     *
     * This can be omitted if you use the type-safe [bindWith] extensions.
     *
     * Defaults to `FullyQualifiedClassName.methodName`.
     */
    @get:JvmName("value") val name: String = ""
)

internal fun JDAMenuActionItemListener.getEffectiveName(func: KFunction<*>): String {
    return name.ifBlank { "${func.declaringClass.qualifiedName}.${func.name}" }
}
