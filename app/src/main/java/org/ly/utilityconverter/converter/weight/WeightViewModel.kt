package org.ly.utilityconverter.converter.weight

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.ly.utilityconverter.converter.core.NumberFormatter

data class WeightUiState(
    val inputText: String = "",
    val fromUnit: WeightUnit = WeightUnit.KG,
    val toUnit: WeightUnit = WeightUnit.G,
    val formattedValue: String? = null
)

class WeightViewModel(
    private val converter: WeightConverter = WeightConverter()
) : ViewModel() {
    private val _uiState = MutableStateFlow(WeightUiState())
    val uiState: StateFlow<WeightUiState> = _uiState.asStateFlow()

    fun onInputChange(newText: String) {
        updateState(_uiState.value.copy(inputText = newText))
    }

    fun onFromUnitChange(unit: WeightUnit) {
        updateState(_uiState.value.copy(fromUnit = unit))
    }

    fun onToUnitChange(unit: WeightUnit) {
        updateState(_uiState.value.copy(toUnit = unit))
    }

    fun onSwapUnits() {
        val current = _uiState.value
        updateState(current.copy(fromUnit = current.toUnit, toUnit = current.fromUnit))
    }

    private fun updateState(state: WeightUiState) {
        val formattedValue = computeFormattedValue(state)
        _uiState.value = state.copy(formattedValue = formattedValue)
    }

    private fun computeFormattedValue(state: WeightUiState): String? {
        val inputValue = state.inputText.toDoubleOrNull() ?: return null
        val converted = converter.convert(inputValue, state.fromUnit, state.toUnit)
        return NumberFormatter.format(converted)
    }
}














