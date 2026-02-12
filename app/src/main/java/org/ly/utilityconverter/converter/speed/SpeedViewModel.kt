package org.ly.utilityconverter.converter.speed

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.ly.utilityconverter.converter.core.NumberFormatter

data class SpeedUiState(
    val inputText: String = "",
    val fromUnit: SpeedUnit = SpeedUnit.MPS,
    val toUnit: SpeedUnit = SpeedUnit.KMPH,
    val formattedValue: String? = null
)

class SpeedViewModel(
    private val converter: SpeedConverter = SpeedConverter()
) : ViewModel() {
    private val _uiState = MutableStateFlow(SpeedUiState())
    val uiState: StateFlow<SpeedUiState> = _uiState.asStateFlow()

    fun onInputChange(newText: String) {
        updateState(_uiState.value.copy(inputText = newText))
    }

    fun onFromUnitChange(unit: SpeedUnit) {
        updateState(_uiState.value.copy(fromUnit = unit))
    }

    fun onToUnitChange(unit: SpeedUnit) {
        updateState(_uiState.value.copy(toUnit = unit))
    }

    fun onSwapUnits() {
        val current = _uiState.value
        updateState(current.copy(fromUnit = current.toUnit, toUnit = current.fromUnit))
    }

    private fun updateState(state: SpeedUiState) {
        val formattedValue = computeFormattedValue(state)
        _uiState.value = state.copy(formattedValue = formattedValue)
    }

    private fun computeFormattedValue(state: SpeedUiState): String? {
        val inputValue = state.inputText.toDoubleOrNull() ?: return null
        val converted = converter.convert(inputValue, state.fromUnit, state.toUnit)
        return NumberFormatter.format(converted)
    }
}














