package doc.java.examples.commands.slash;

import dev.freya02.jda.emojis.unicode.Emojis;
import io.github.freya022.botcommands.api.commands.annotations.Command;
import io.github.freya022.botcommands.api.commands.application.slash.GuildSlashEvent;
import io.github.freya022.botcommands.api.commands.application.slash.annotations.JDASlashCommand;
import io.github.freya022.botcommands.api.components.MenuActionItems;
import io.github.freya022.botcommands.api.components.annotations.RequiresComponents;
import net.dv8tion.jda.api.components.actionrow.ActionRow;
import net.dv8tion.jda.api.components.overflowmenu.OverflowMenu;

@Command
@RequiresComponents
public class SlashUptimeEphemeral {
    private final MenuActionItems menuActionItems;

    public SlashUptimeEphemeral(MenuActionItems menuActionItems) {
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
                                                .ephemeral()
                                                .singleUse(true) // Discard once used
                                                .addUsers(event.getUser()) // Only the caller can use the item
                                                .bindTo(itemEvent -> {
                                                    itemEvent.reply("Restarting!").setEphemeral(true).queue();
                                                })
                                                .build()
                                )
                        )
                )
                .useComponentsV2()
                .setEphemeral(true)
                .queue();
    }
}
