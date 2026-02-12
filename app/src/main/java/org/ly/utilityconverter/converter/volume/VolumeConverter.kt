package org.ly.utilityconverter.converter.volume

class VolumeConverter {
    fun convert(value: Double, from: VolumeUnit, to: VolumeUnit): Double {
        val cubicMeters = value * from.toCubicMeters
        return cubicMeters / to.toCubicMeters
    }
}
