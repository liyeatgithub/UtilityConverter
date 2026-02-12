package org.ly.utilityconverter.converter.time

enum class TimeUnit(val symbol: String, val toSeconds: Double) {
    S("s", 1.0),
    MIN("min", 60.0),
    H("h", 3600.0),
    DAY("day", 86_400.0),
    WEEK("week", 604_800.0)
}
