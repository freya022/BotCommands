package doc.java.examples.commands.slash;

import dev.freya02.jda.emojis.unicode.Emojis;
import io.github.freya022.botcommands.api.commands.annotations.Command;
import io.github.freya022.botcommands.api.commands.application.slash.GuildSlashEvent;
import io.github.freya022.botcommands.api.commands.application.slash.annotations.JDASlashCommand;
import io.github.freya022.botcommands.api.components.MenuActionItems;
import io.github.freya022.botcommands.api.components.annotations.JDAMenuActionItemListener;
import io.github.freya022.botcommands.api.components.annotations.RequiresComponents;
import io.github.freya022.botcommands.api.components.event.MenuActionItemEvent;
import net.dv8tion.jda.api.components.actionrow.ActionRow;
import net.dv8tion.jda.api.components.overflowmenu.OverflowMenu;

@Command
@RequiresComponents
public class SlashUptimePersistent {
    private static final String RESTART_ITEM_ID = "SlashUptimePersistent: restart";

    private final MenuActionItems menuActionItems;

    public SlashUptimePersistent(MenuActionItems menuActionItems) {
        this.menuActionItems = menuActionItems;
    }

    @JDASlashCommand(name = "uptime", description = "Sends uptime of the bot")
    public void onSlashUptime(GuildSlashEvent event) {
        // An overflow menu with an item to restart the bot
        // In a real situation you should use overflow menus when you have multiple items
        event
                .replyComponents(
                        ActionRow.of(
                                OverflowMenu.ofSingleGroup(
                                        menuActionItems.ofDanger("Restart", Emojis.ARROWS_COUNTERCLOCKWISE, "Restarts the bot")
                                                .persistent()
                                                .singleUse(true) // Discard once used
                                                .addUsers(event.getUser()) // Only the caller can use the item
                                                .bindTo(RESTART_ITEM_ID)
                                                .build()
                                )
                        )
                )
                .useComponentsV2()
                .setEphemeral(true)
                .queue();
    }

    @JDAMenuActionItemListener(RESTART_ITEM_ID)
    public void onRestartClicked(MenuActionItemEvent event) {
        event.reply("Restarting!").setEphemeral(true).queue();
    }
}
