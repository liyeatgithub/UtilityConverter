package org.ly.utilityconverter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.ly.utilityconverter.converter.area.AreaScreen
import org.ly.utilityconverter.converter.core.ConverterType
import org.ly.utilityconverter.converter.data.DataScreen
import org.ly.utilityconverter.converter.length.LengthScreen
import org.ly.utilityconverter.converter.speed.SpeedScreen
import org.ly.utilityconverter.converter.temperature.TemperatureScreen
import org.ly.utilityconverter.converter.time.TimeScreen
import org.ly.utilityconverter.converter.volume.VolumeScreen
import org.ly.utilityconverter.converter.weight.WeightScreen
import org.ly.utilityconverter.ui.theme.UtilityConverterTheme

private const val HOME_ROUTE = "home"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UtilityConverterTheme {
                UtilityConverterApp()
            }
        }
    }
}

@Composable
fun UtilityConverterApp() {
    val navController = rememberNavController()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        NavHost(navController = navController, startDestination = HOME_ROUTE) {
            composable(HOME_ROUTE) {
                HomeScreen(onSelect = { type ->
                    navController.navigate(type.route)
                })
            }
            composable(ConverterType.LENGTH.route) {
                LengthScreen(onBack = { navController.popBackStack() })
            }
            composable(ConverterType.AREA.route) {
                AreaScreen(onBack = { navController.popBackStack() })
            }
            composable(ConverterType.VOLUME.route) {
                VolumeScreen(onBack = { navController.popBackStack() })
            }
            composable(ConverterType.TEMPERATURE.route) {
                TemperatureScreen(onBack = { navController.popBackStack() })
            }
            composable(ConverterType.WEIGHT.route) {
                WeightScreen(onBack = { navController.popBackStack() })
            }
            composable(ConverterType.TIME.route) {
                TimeScreen(onBack = { navController.popBackStack() })
            }
            composable(ConverterType.SPEED.route) {
                SpeedScreen(onBack = { navController.popBackStack() })
            }
            composable(ConverterType.DATA.route) {
                DataScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun UtilityConverterAppPreview() {
    UtilityConverterTheme {
        UtilityConverterApp()
    }
}
