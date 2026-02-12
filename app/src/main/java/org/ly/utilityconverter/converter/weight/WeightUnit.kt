package org.ly.utilityconverter.converter.weight

enum class WeightUnit(val symbol: String, val toKilograms: Double) {
    KG("kg", 1.0),
    G("g", 0.001),
    LB("lb", 0.45359237),
    OZ("oz", 0.028349523125)
}
