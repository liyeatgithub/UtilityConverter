package org.ly.utilityconverter.converter.weight

class WeightConverter {
    fun convert(value: Double, from: WeightUnit, to: WeightUnit): Double {
        val kilograms = value * from.toKilograms
        return kilograms / to.toKilograms
    }
}
