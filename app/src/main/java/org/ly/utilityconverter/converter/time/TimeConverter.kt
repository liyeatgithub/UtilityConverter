package org.ly.utilityconverter.converter.time

class TimeConverter {
    fun convert(value: Double, from: TimeUnit, to: TimeUnit): Double {
        val seconds = value * from.toSeconds
        return seconds / to.toSeconds
    }
}
