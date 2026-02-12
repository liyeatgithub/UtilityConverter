package org.ly.utilityconverter.converter.data

enum class DataUnit(val symbol: String, val toBytes: Double) {
    B("B", 1.0),
    KB("KB", 1024.0),
    MB("MB", 1024.0 * 1024.0),
    GB("GB", 1024.0 * 1024.0 * 1024.0),
    TB("TB", 1024.0 * 1024.0 * 1024.0 * 1024.0)
}
