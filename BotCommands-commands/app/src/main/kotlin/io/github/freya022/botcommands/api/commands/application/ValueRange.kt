package io.github.freya022.botcommands.api.commands.application

import net.dv8tion.jda.api.interactions.commands.build.OptionData

class ValueRange private constructor(val min: Number, val max: Number) {

    init {
        require(min.toDouble() in OptionData.MIN_NEGATIVE_NUMBER..OptionData.MAX_POSITIVE_NUMBER) {
            "Minimum value must be between ${OptionData.MIN_NEGATIVE_NUMBER} and ${OptionData.MAX_POSITIVE_NUMBER}, provided: $min)"
        }
        require(max.toDouble() in OptionData.MIN_NEGATIVE_NUMBER..OptionData.MAX_POSITIVE_NUMBER) {
            "Maximum value must be between ${OptionData.MIN_NEGATIVE_NUMBER} and ${OptionData.MAX_POSITIVE_NUMBER}, provided: $max)"
        }
    }

    companion {
        fun ofLong(minValue: Long, maxValue: Long) =
            ValueRange(minValue, maxValue)

        fun ofDouble(minValue: Double, maxValue: Double) =
            ValueRange(minValue, maxValue)
    }
}
