package dev.freya02.botcommands.jda.ktx.components

import dev.freya02.botcommands.jda.ktx.hex
import dev.freya02.botcommands.jda.ktx.hsb
import dev.freya02.botcommands.jda.ktx.rgb
import net.dv8tion.jda.api.components.colorpicker.ColorPicker

class InlineColorPicker(private var picker: ColorPicker) : InlineComponent {

    override var uniqueId: Int
        get() = picker.uniqueId
        set(value) {
            picker = picker.withUniqueId(value)
        }

    /** The custom ID, it can be used to pass data, then be read from an interaction */
    var customId: String
        get() = picker.customId
        set(value) {
            picker = picker.withCustomId(value)
        }

    /**
     * Whether the user must select a color.
     *
     * @see [ColorPicker.withRequired].
     */
    var required: Boolean
        get() = picker.isRequired
        set(value) {
            picker = picker.withRequired(value)
        }

    /**
     * The default color of this picker, does not support an alpha channel.
     *
     * You can use [rgb], [hsb] or [hex] for it.
     *
     * @see ColorPicker.withDefault
     */
    var default: Int?
        get() = picker.defaultRaw
        set(value) {
            picker = picker.withDefault(value)
        }

    fun build(): ColorPicker {
        return picker
    }
}

/**
 * Component that lets users pick a color. Does not support alpha channel.
 *
 * @param customId Custom identifier of this component, see [ColorPicker.withCustomId]
 * @param uniqueId Unique identifier of this component, see [ColorPicker.withUniqueId]
 * @param required Whether the user must select a color
 * @param default  The default color, does not support an alpha channel, you can use [rgb], [hsb] or [hex] for it
 * @param block    Lambda allowing further configuration
 *
 * @see net.dv8tion.jda.api.components.colorpicker.ColorPicker
 */
inline fun ColorPicker(
    customId: String,
    uniqueId: Int = -1,
    required: Boolean = true,
    default: Int = -1,
    block: InlineColorPicker.() -> Unit = {},
): ColorPicker {
    return InlineColorPicker(ColorPicker.of(customId))
        .apply {
            if (uniqueId != -1)
                this.uniqueId = uniqueId
            if (!required)
                this.required = false
            if (default != -1)
                this.default = default
            block()
        }
        .build()
}
