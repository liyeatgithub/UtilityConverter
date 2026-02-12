package org.ly.utilityconverter.converter.speed

enum class SpeedUnit(val symbol: String, val toMetersPerSecond: Double) {
    MPS("m/s", 1.0),
    KMPH("km/h", 0.2777777778),
    MPH("mph", 0.44704),
    FPS("ft/s", 0.3048),
    KNOT("kn", 0.514444)
}
