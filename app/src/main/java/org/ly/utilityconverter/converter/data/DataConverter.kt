package org.ly.utilityconverter.converter.data

class DataConverter {
    fun convert(value: Double, from: DataUnit, to: DataUnit): Double {
        val bytes = value * from.toBytes
        return bytes / to.toBytes
    }
}
