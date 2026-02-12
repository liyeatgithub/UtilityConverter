package org.ly.utilityconverter.converter.core

import androidx.annotation.StringRes
import org.ly.utilityconverter.R

enum class ConverterType(@StringRes val labelRes: Int, val route: String) {
    LENGTH(R.string.converter_length, "length"),
    AREA(R.string.converter_area, "area"),
    VOLUME(R.string.converter_volume, "volume"),
    TEMPERATURE(R.string.converter_temperature, "temperature"),
    WEIGHT(R.string.converter_weight, "weight"),
    TIME(R.string.converter_time, "time"),
    SPEED(R.string.converter_speed, "speed"),
    DATA(R.string.converter_data, "data")
}
