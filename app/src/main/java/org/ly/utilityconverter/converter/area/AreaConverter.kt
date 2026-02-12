package org.ly.utilityconverter.converter.area

class AreaConverter {
    fun convert(value: Double, from: AreaUnit, to: AreaUnit): Double {
        val squareMeters = value * from.toSquareMeters
        return squareMeters / to.toSquareMeters
    }
}
