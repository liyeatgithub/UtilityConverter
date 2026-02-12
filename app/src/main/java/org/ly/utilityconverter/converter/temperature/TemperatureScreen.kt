package org.ly.utilityconverter.converter.temperature

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import org.ly.utilityconverter.R
import org.ly.utilityconverter.converter.core.UnitDropdown
import org.ly.utilityconverter.converter.core.filterNumericInput
import org.ly.utilityconverter.ui.theme.UtilityConverterTheme

@Composable
fun TemperatureScreen(
    onBack: () -> Unit,
    viewModel: TemperatureViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    TemperatureContent(
        uiState = uiState,
        onInputChange = viewModel::onInputChange,
        onFromUnitChange = viewModel::onFromUnitChange,
        onToUnitChange = viewModel::onToUnitChange,
        onSwapUnits = viewModel::onSwapUnits,
        onBack = onBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TemperatureContent(
    uiState: TemperatureUiState,
    onInputChange: (String) -> Unit,
    onFromUnitChange: (TemperatureUnit) -> Unit,
    onToUnitChange: (TemperatureUnit) -> Unit,
    onSwapUnits: () -> Unit,
    onBack: () -> Unit
) {
    val resultText = uiState.formattedValue?.let { formattedValue ->
        stringResource(R.string.result_format, formattedValue, uiState.toUnit.symbol)
    } ?: stringResource(R.string.result_placeholder)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.title_temperature_converter)) },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text(stringResource(R.string.action_back))
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = uiState.inputText,
                onValueChange = { onInputChange(filterNumericInput(uiState.inputText, it)) },
                label = { Text(stringResource(R.string.label_input_value)) },
                singleLine = true,
                maxLines = 1,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                UnitDropdown(
                    label = stringResource(R.string.label_input_unit),
                    selected = uiState.fromUnit,
                    options = TemperatureUnit.values(),
                    optionLabel = { it.symbol },
                    onSelected = onFromUnitChange,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onSwapUnits) {
                    Icon(
                        imageVector = Icons.Default.SwapHoriz,
                        contentDescription = stringResource(R.string.action_swap)
                    )
                }
                UnitDropdown(
                    label = stringResource(R.string.label_target_unit),
                    selected = uiState.toUnit,
                    options = TemperatureUnit.values(),
                    optionLabel = { it.symbol },
                    onSelected = onToUnitChange,
                    modifier = Modifier.weight(1f)
                )
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(stringResource(R.string.label_result), style = MaterialTheme.typography.labelLarge)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        resultText,
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TemperaturePreview() {
    UtilityConverterTheme {
        TemperatureContent(
            uiState = TemperatureUiState(
                inputText = "36.6",
                fromUnit = TemperatureUnit.C,
                toUnit = TemperatureUnit.F,
                formattedValue = "97.88"
            ),
            onInputChange = {},
            onFromUnitChange = {},
            onToUnitChange = {},
            onSwapUnits = {},
            onBack = {}
        )
    }
}









