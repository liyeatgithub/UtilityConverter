package org.ly.utilityconverter.converter.length

class LengthConverter {
    fun convert(value: Double, from: LengthUnit, to: LengthUnit): Double {
        val meters = value * from.toMeters
        return meters / to.toMeters
    }
}
