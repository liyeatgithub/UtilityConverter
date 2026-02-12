package org.ly.utilityconverter.converter.speed

class SpeedConverter {
    fun convert(value: Double, from: SpeedUnit, to: SpeedUnit): Double {
        val metersPerSecond = value * from.toMetersPerSecond
        return metersPerSecond / to.toMetersPerSecond
    }
}
