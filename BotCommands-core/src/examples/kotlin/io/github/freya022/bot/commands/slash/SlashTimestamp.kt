package io.github.freya022.bot.commands.slash

import io.github.alox1d.dateparser.DateParser
import io.github.freya022.botcommands.api.commands.annotations.Command
import io.github.freya022.botcommands.api.commands.application.CommandScope
import io.github.freya022.botcommands.api.commands.application.slash.GlobalSlashEvent
import io.github.freya022.botcommands.api.commands.application.slash.annotations.JDASlashCommand
import io.github.freya022.botcommands.api.commands.application.slash.annotations.Length
import io.github.freya022.botcommands.api.commands.application.slash.annotations.SlashOption
import io.github.freya022.botcommands.api.commands.application.slash.annotations.TopLevelSlashCommandData
import kotlinx.datetime.IllegalTimeZoneException
import kotlinx.datetime.TimeZone
import net.dv8tion.jda.api.utils.TimeFormat
import java.time.Instant
import java.time.temporal.ChronoUnit
import kotlin.time.toJavaInstant
import kotlin.time.toKotlinInstant

@Command
public class SlashTimestamp {
    @TopLevelSlashCommandData(scope = CommandScope.GLOBAL)
    @JDASlashCommand(name = "timestamp", description = "Create a Discord timestamp that each viewer sees in their own time zone")
    public fun onSlashTimestamp(
        event: GlobalSlashEvent,
        @SlashOption(name = "date", description = "Date and time, e.g. tomorrow at 7pm")
        @Length(max = 100) input: String,
        @SlashOption(name = "zone", description = "Time zone of the date you entered, e.g. Europe/Paris")
        @Length(max = 64) zoneId: String
    ): Unit {
        val reply = timestampReply(input, zoneId, event.timeCreated.toInstant())
        event.reply(reply).setEphemeral(true).queue()
    }
}

internal fun timestampReply(input: String, zoneId: String, reference: Instant): String {
    val zone = try {
        TimeZone.of(zoneId.trim())
    } catch (_: IllegalTimeZoneException) {
        return "Use a time zone such as `Europe/Paris` or `America/New_York`."
    }

    // Resolve "tomorrow" at interaction time in the sender's chosen zone.
    val text = input.trim()
    val minute = reference.truncatedTo(ChronoUnit.MINUTES).toKotlinInstant()
    val result = DateParser().parseDetailed(text, minute, zone).singleOrNull()
    if (result == null || !result.hasExplicitDate || !result.hasExplicitTime ||
        result.matchedRanges.singleOrNull() != text.indices ||
        result.match.endInstant != null || result.match.recurrence != null
    ) {
        return "Enter one date and time, such as `tomorrow at 7pm`."
    }

    val instant = result.match.instant.toJavaInstant()
    val timestamp = TimeFormat.DATE_TIME_LONG.format(instant)
    return "$timestamp (${TimeFormat.RELATIVE.format(instant)})\nCopy this into a message: `$timestamp`"
}
