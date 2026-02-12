package org.ly.utilityconverter.converter.area

enum class AreaUnit(val symbol: String, val toSquareMeters: Double) {
    M2("m²", 1.0),
    KM2("km²", 1_000_000.0),
    CM2("cm²", 0.0001),
    MM2("mm²", 0.000001),
    HECTARE("ha", 10_000.0),
    ACRE("ac", 4046.8564224)
}
