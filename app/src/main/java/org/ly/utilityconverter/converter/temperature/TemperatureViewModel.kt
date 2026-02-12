package org.ly.utilityconverter.converter.temperature

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.ly.utilityconverter.converter.core.NumberFormatter

data class TemperatureUiState(
    val inputText: String = "",
    val fromUnit: TemperatureUnit = TemperatureUnit.C,
    val toUnit: TemperatureUnit = TemperatureUnit.F,
    val formattedValue: String? = null
)

class TemperatureViewModel(
    private val converter: TemperatureConverter = TemperatureConverter()
) : ViewModel() {
    private val _uiState = MutableStateFlow(TemperatureUiState())
    val uiState: StateFlow<TemperatureUiState> = _uiState.asStateFlow()

    fun onInputChange(newText: String) {
        updateState(_uiState.value.copy(inputText = newText))
    }

    fun onFromUnitChange(unit: TemperatureUnit) {
        updateState(_uiState.value.copy(fromUnit = unit))
    }

    fun onToUnitChange(unit: TemperatureUnit) {
        updateState(_uiState.value.copy(toUnit = unit))
    }

    fun onSwapUnits() {
        val current = _uiState.value
        updateState(current.copy(fromUnit = current.toUnit, toUnit = current.fromUnit))
    }

    private fun updateState(state: TemperatureUiState) {
        val formattedValue = computeFormattedValue(state)
        _uiState.value = state.copy(formattedValue = formattedValue)
    }

    private fun computeFormattedValue(state: TemperatureUiState): String? {
        val inputValue = state.inputText.toDoubleOrNull() ?: return null
        val converted = converter.convert(inputValue, state.fromUnit, state.toUnit)
        return NumberFormatter.format(converted)
    }
}














