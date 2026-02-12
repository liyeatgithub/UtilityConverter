package org.ly.utilityconverter.converter.area

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.ly.utilityconverter.converter.core.NumberFormatter

data class AreaUiState(
    val inputText: String = "",
    val fromUnit: AreaUnit = AreaUnit.M2,
    val toUnit: AreaUnit = AreaUnit.KM2,
    val formattedValue: String? = null
)

class AreaViewModel(
    private val converter: AreaConverter = AreaConverter()
) : ViewModel() {
    private val _uiState = MutableStateFlow(AreaUiState())
    val uiState: StateFlow<AreaUiState> = _uiState.asStateFlow()

    fun onInputChange(newText: String) {
        updateState(_uiState.value.copy(inputText = newText))
    }

    fun onFromUnitChange(unit: AreaUnit) {
        updateState(_uiState.value.copy(fromUnit = unit))
    }

    fun onToUnitChange(unit: AreaUnit) {
        updateState(_uiState.value.copy(toUnit = unit))
    }

    fun onSwapUnits() {
        val current = _uiState.value
        updateState(current.copy(fromUnit = current.toUnit, toUnit = current.fromUnit))
    }

    private fun updateState(state: AreaUiState) {
        val formattedValue = computeFormattedValue(state)
        _uiState.value = state.copy(formattedValue = formattedValue)
    }

    private fun computeFormattedValue(state: AreaUiState): String? {
        val inputValue = state.inputText.toDoubleOrNull() ?: return null
        val converted = converter.convert(inputValue, state.fromUnit, state.toUnit)
        return NumberFormatter.format(converted)
    }
}














