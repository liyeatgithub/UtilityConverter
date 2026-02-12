package org.ly.utilityconverter.converter.core

import java.math.RoundingMode
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols

object NumberFormatter {
    fun format(value: Double): String {
        val symbols = DecimalFormatSymbols.getInstance()
        val formatter = DecimalFormat("0.####", symbols)
        formatter.roundingMode = RoundingMode.HALF_UP
        formatter.isGroupingUsed = false
        return formatter.format(value)
    }
}
