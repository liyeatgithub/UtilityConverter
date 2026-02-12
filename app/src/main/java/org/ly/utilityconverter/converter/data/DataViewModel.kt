package org.ly.utilityconverter.converter.data

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.ly.utilityconverter.converter.core.NumberFormatter

data class DataUiState(
    val inputText: String = "",
    val fromUnit: DataUnit = DataUnit.MB,
    val toUnit: DataUnit = DataUnit.GB,
    val formattedValue: String? = null
)

class DataViewModel(
    private val converter: DataConverter = DataConverter()
) : ViewModel() {
    private val _uiState = MutableStateFlow(DataUiState())
    val uiState: StateFlow<DataUiState> = _uiState.asStateFlow()

    fun onInputChange(newText: String) {
        updateState(_uiState.value.copy(inputText = newText))
    }

    fun onFromUnitChange(unit: DataUnit) {
        updateState(_uiState.value.copy(fromUnit = unit))
    }

    fun onToUnitChange(unit: DataUnit) {
        updateState(_uiState.value.copy(toUnit = unit))
    }

    fun onSwapUnits() {
        val current = _uiState.value
        updateState(current.copy(fromUnit = current.toUnit, toUnit = current.fromUnit))
    }

    private fun updateState(state: DataUiState) {
        val formattedValue = computeFormattedValue(state)
        _uiState.value = state.copy(formattedValue = formattedValue)
    }

    private fun computeFormattedValue(state: DataUiState): String? {
        val inputValue = state.inputText.toDoubleOrNull() ?: return null
        val converted = converter.convert(inputValue, state.fromUnit, state.toUnit)
        return NumberFormatter.format(converted)
    }
}














