package org.ly.utilityconverter.converter.volume

enum class VolumeUnit(val symbol: String, val toCubicMeters: Double) {
    M3("m³", 1.0),
    L("L", 0.001),
    ML("mL", 0.000001),
    CM3("cm³", 0.000001),
    IN3("in³", 0.000016387064),
    FT3("ft³", 0.028316846592)
}
