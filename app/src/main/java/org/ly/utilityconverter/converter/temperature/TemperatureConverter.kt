package org.ly.utilityconverter.converter.temperature

class TemperatureConverter {
    fun convert(value: Double, from: TemperatureUnit, to: TemperatureUnit): Double {
        val celsius = when (from) {
            TemperatureUnit.C -> value
            TemperatureUnit.F -> (value - 32.0) * 5.0 / 9.0
            TemperatureUnit.K -> value - 273.15
        }
        return when (to) {
            TemperatureUnit.C -> celsius
            TemperatureUnit.F -> celsius * 9.0 / 5.0 + 32.0
            TemperatureUnit.K -> celsius + 273.15
        }
    }
}
