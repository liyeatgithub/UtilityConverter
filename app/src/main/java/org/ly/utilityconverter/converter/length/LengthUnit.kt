package org.ly.utilityconverter.converter.length

enum class LengthUnit(val symbol: String, val toMeters: Double) {
    M("m", 1.0),
    KM("km", 1000.0),
    CM("cm", 0.01),
    MM("mm", 0.001),
    INCH("inch", 0.0254),
    FEET("feet", 0.3048)
}
