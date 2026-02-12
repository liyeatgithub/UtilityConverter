package org.ly.utilityconverter.converter.core

private val inputPattern = Regex("""^-?\d*(\.\d*)?$""")

fun filterNumericInput(current: String, candidate: String): String {
    return if (candidate.isEmpty() || inputPattern.matches(candidate)) {
        candidate
    } else {
        current
    }
}
