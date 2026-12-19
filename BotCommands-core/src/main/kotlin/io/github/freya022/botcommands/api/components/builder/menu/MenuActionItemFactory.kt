package io.github.freya022.botcommands.api.components.builder.menu

import io.github.freya022.botcommands.api.components.Components
import io.github.freya022.botcommands.api.components.MenuActionItem
import io.github.freya022.botcommands.api.components.MenuActionItems
import io.github.freya022.botcommands.api.utils.EmojiUtils
import io.github.freya022.botcommands.internal.components.builder.InstanceRetriever
import io.github.freya022.botcommands.internal.components.builder.menu.EphemeralMenuActionItemBuilderImpl
import io.github.freya022.botcommands.internal.components.builder.menu.PersistentMenuActionItemBuilderImpl
import io.github.freya022.botcommands.internal.components.controller.ComponentController
import net.dv8tion.jda.api.components.menu.MenuActionItem as JDAMenuActionItem
import net.dv8tion.jda.api.entities.emoji.Emoji
import javax.annotation.CheckReturnValue

/**
 * [MenuActionItem] factory provided by [MenuActionItems].
 */
class MenuActionItemFactory internal constructor(
    private val componentController: ComponentController,
    private val style: JDAMenuActionItem.Style,
    private val label: String,
    private val emoji: Emoji?,
    private val description: String?,
    private val disabled: Boolean,
) {
    init {
        require(label.isNotBlank()) { "The label cannot be blank" }
        if (description != null) {
            require(description.isNotBlank()) { "The description cannot be blank" }
        }
    }

    /**
     * Creates a new menu action item factory with the provided emoji alias / emoji Unicode.
     *
     * ### Example
     * ```kt
     * // Emoji alias
     * withEmoji(":smiley:")
     * // Unicode emoji
     * withEmoji("😃")
     *
     * // Animated custom emoji
     * withEmoji("<a:dance:123456789123456789>")
     * // Not animated custom emoji
     * withEmoji("<:dog:123456789123456789>")
     *
     * // Unicode emoji, escape codes
     * withEmoji("&#92;uD83D&#92;uDE03")
     * // Codepoint notation
     * withEmoji("U+1F602")
     * ```
     */
    @CheckReturnValue
    fun withEmoji(aliasOrUnicode: String?): MenuActionItemFactory {
        val newEmoji = aliasOrUnicode?.let {
            EmojiUtils.resolveJDAEmojiOrNull(it) ?: Emoji.fromFormatted(it)
        }

        return MenuActionItemFactory(componentController, style, label, newEmoji, description, disabled)
    }

    /**
     * Creates a new menu action item factory with the provided JDA emoji.
     */
    @CheckReturnValue
    fun withEmoji(emoji: Emoji?): MenuActionItemFactory = MenuActionItemFactory(componentController, style, label, emoji, description, disabled)

    /**
     * Creates a new menu action item factory with the provided disabled state.
     */
    @CheckReturnValue
    fun withDisabled(disabled: Boolean): MenuActionItemFactory = MenuActionItemFactory(componentController, style, label, emoji, description, disabled)

    /**
     * Creates an ephemeral menu action item builder.
     *
     * As a reminder, a [default timeout][Components.defaultEphemeralTimeout] is set.
     *
     * @see Components
     */
    @CheckReturnValue
    fun ephemeral(): EphemeralMenuActionItemBuilder =
        EphemeralMenuActionItemBuilderImpl(componentController, style, label, emoji, description, disabled, InstanceRetriever())

    /**
     * Creates an ephemeral menu action item.
     *
     * As a reminder, a [default timeout][Components.defaultEphemeralTimeout] is set.
     *
     * @see Components
     */
    @JvmSynthetic
    suspend inline fun ephemeral(block: EphemeralMenuActionItemBuilder.() -> Unit): MenuActionItem =
        (ephemeral().apply(block) as EphemeralMenuActionItemBuilderImpl).buildSuspend()

    /**
     * Creates a persistent menu action item builder.
     *
     * As a reminder, a [default timeout][Components.defaultPersistentTimeout] is set.
     *
     * @see Components
     */
    @CheckReturnValue
    fun persistent(): PersistentMenuActionItemBuilder =
        PersistentMenuActionItemBuilderImpl(componentController, style, label, emoji, description, disabled, InstanceRetriever())

    /**
     * Creates a persistent menu action item.
     *
     * As a reminder, a [default timeout][Components.defaultPersistentTimeout] is set.
     *
     * @see Components
     */
    @JvmSynthetic
    suspend inline fun persistent(block: PersistentMenuActionItemBuilder.() -> Unit): MenuActionItem =
        (persistent().apply(block) as PersistentMenuActionItemBuilderImpl).buildSuspend()
}
