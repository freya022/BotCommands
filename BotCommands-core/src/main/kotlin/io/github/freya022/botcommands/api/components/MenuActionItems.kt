package io.github.freya022.botcommands.api.components

import io.github.freya022.botcommands.api.components.annotations.RequiresComponents
import io.github.freya022.botcommands.api.components.builder.menu.MenuActionItemFactory
import io.github.freya022.botcommands.api.core.service.annotations.BService
import io.github.freya022.botcommands.internal.components.controller.ComponentController
import net.dv8tion.jda.api.components.menu.MenuActionItem
import net.dv8tion.jda.api.entities.emoji.Emoji
import javax.annotation.CheckReturnValue

/**
 * Factory for menu action items, see [Components] for more details.
 *
 * ## Examples
 * ### Persistent menu action items (Kotlin)
 * ```kt
 * @Command
 * @RequiresComponents
 * class SlashUptimePersistent(private val menuActionItems: MenuActionItems) {
 *     @JDASlashCommand(name = "uptime", description = "Sends uptime of the bot")
 *     suspend fun onSlashUptime(event: GuildSlashEvent) {
 *         // An overflow menu with an item to restart the bot
 *         // In a real situation you should use overflow menus when you have multiple items
 *         event.reply_(useComponentsV2 = true, ephemeral = true) {
 *             actionRow {
 *                 overflowMenu {
 *                     group {
 *                         components += menuActionItems.ofDanger("Restart", Emojis.ARROWS_COUNTERCLOCKWISE, "Restarts the bot").persistent {
 *                             singleUse = true // Discard once used
 *                             addUsers(event.user) // Only the caller can use the item
 *                             bindWith(::onRestartClicked)
 *                         }
 *                     }
 *                 }
 *             }
 *         }.await()
 *     }
 *
 *     @JDAMenuActionItemListener
 *     fun onRestartClicked(event: MenuActionItemEvent) {
 *         event.reply("Restarting!").setEphemeral(true).queue()
 *     }
 * }
 * ```
 *
 * ### Ephemeral menu action items (Kotlin)
 * ```kt
 * @Command
 * @RequiresComponents
 * class SlashUptimeEphemeral(private val menuActionItems: MenuActionItems) {
 *     @JDASlashCommand(name = "uptime", description = "Sends uptime of the bot")
 *     suspend fun onSlashUptime(event: GuildSlashEvent) {
 *         // An overflow menu with an item to restart the bot
 *         // In a real situation you should use overflow menus when you have multiple items
 *         event.reply_(useComponentsV2 = true, ephemeral = true) {
 *             actionRow {
 *                 overflowMenu {
 *                     group {
 *                         components += menuActionItems.ofDanger("Restart", Emojis.ARROWS_COUNTERCLOCKWISE, "Restarts the bot").ephemeral {
 *                             singleUse = true // Discard once used
 *                             addUsers(event.user) // Only the caller can use the item
 *                             bindTo { event ->
 *                                 event.reply("Restarting!").setEphemeral(true).queue()
 *                             }
 *                         }
 *                     }
 *                 }
 *             }
 *         }.await()
 *     }
 * }
 * ```
 *
 * ### Persistent menu action items (Java)
 * ```java
 * @Command
 * @RequiresComponents
 * public class SlashUptimePersistent {
 *     private static final String RESTART_ITEM_ID = "SlashUptimePersistent: restart";
 *
 *     private final MenuActionItems menuActionItems;
 *
 *     public SlashUptimePersistent(MenuActionItems menuActionItems) {
 *         this.menuActionItems = menuActionItems;
 *     }
 *
 *     @JDASlashCommand(name = "uptime", description = "Sends uptime of the bot")
 *     public void onSlashUptime(GuildSlashEvent event) {
 *         // An overflow menu with an item to restart the bot
 *         // In a real situation you should use overflow menus when you have multiple items
 *         event
 *                 .replyComponents(
 *                         ActionRow.of(
 *                                 OverflowMenu.ofSingleGroup(
 *                                         menuActionItems.ofDanger("Restart", Emojis.ARROWS_COUNTERCLOCKWISE, "Restarts the bot")
 *                                                 .persistent()
 *                                                 .singleUse(true) // Discard once used
 *                                                 .addUsers(event.getUser()) // Only the caller can use the item
 *                                                 .bindTo(RESTART_ITEM_ID)
 *                                                 .build()
 *                                 )
 *                         )
 *                 )
 *                 .useComponentsV2()
 *                 .setEphemeral(true)
 *                 .queue();
 *     }
 *
 *     @JDAMenuActionItemListener(RESTART_ITEM_ID)
 *     public void onRestartClicked(MenuActionItemEvent event) {
 *         event.reply("Restarting!").setEphemeral(true).queue();
 *     }
 * }
 * ```
 *
 * ### Ephemeral menu action items (Java)
 * ```java
 * @Command
 * @RequiresComponents
 * public class SlashUptimeEphemeral {
 *     private final MenuActionItems menuActionItems;
 *
 *     public SlashUptimeEphemeral(MenuActionItems menuActionItems) {
 *         this.menuActionItems = menuActionItems;
 *     }
 *
 *     @JDASlashCommand(name = "uptime", description = "Sends uptime of the bot")
 *     public void onSlashUptime(GuildSlashEvent event) {
 *         // An overflow menu with an item to restart the bot
 *         // In a real situation you should use overflow menus when you have multiple items
 *         event
 *                 .replyComponents(
 *                         ActionRow.of(
 *                                 OverflowMenu.ofSingleGroup(
 *                                         menuActionItems.ofDanger("Restart", Emojis.ARROWS_COUNTERCLOCKWISE, "Restarts the bot")
 *                                                 .ephemeral()
 *                                                 .singleUse(true) // Discard once used
 *                                                 .addUsers(event.getUser()) // Only the caller can use the item
 *                                                 .bindTo(itemEvent -> {
 *                                                     itemEvent.reply("Restarting!").setEphemeral(true).queue();
 *                                                 })
 *                                                 .build()
 *                                 )
 *                         )
 *                 )
 *                 .useComponentsV2()
 *                 .setEphemeral(true)
 *                 .queue();
 *     }
 * }
 * ```
 *
 * @see RequiresComponents @RequiresComponents
 */
@BService
@RequiresComponents
class MenuActionItems internal constructor(componentController: ComponentController) : AbstractComponentFactory(componentController) {
    /**
     * Creates a menu action item factory with the provided style, label and emoji.
     *
     * You can use [MenuActionItemFactory.persistent] or [MenuActionItemFactory.ephemeral] to then start building a menu action item.
     *
     * @throws IllegalArgumentException If a string is blank
     */
    @JvmOverloads
    @CheckReturnValue
    fun of(style: MenuActionItem.Style, label: String, emoji: Emoji? = null, description: String? = null, disabled: Boolean = false): MenuActionItemFactory =
        MenuActionItemFactory(componentController, style, label, emoji, description, disabled)

    /**
     * Creates a default menu action item factory with the provided emoji.
     *
     * You can use [MenuActionItemFactory.persistent] or [MenuActionItemFactory.ephemeral] to then start building a menu action item.
     *
     * @throws IllegalArgumentException If a string is blank
     */
    @JvmOverloads
    @CheckReturnValue
    fun ofDefault(label: String, emoji: Emoji? = null, description: String? = null): MenuActionItemFactory =
        of(MenuActionItem.Style.DEFAULT, label, emoji, description)

    /**
     * Creates a danger menu action item factory with the provided label.
     *
     * You can use [MenuActionItemFactory.persistent] or [MenuActionItemFactory.ephemeral] to then start building a menu action item.
     *
     * @throws IllegalArgumentException If a string is blank
     */
    @JvmOverloads
    @CheckReturnValue
    fun ofDanger(label: String, emoji: Emoji? = null, description: String? = null): MenuActionItemFactory =
        of(MenuActionItem.Style.DANGER, label, emoji, description)
}
