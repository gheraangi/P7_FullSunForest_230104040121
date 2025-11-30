package id.antasari.p7_modern_ui_230104040121

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import id.antasari.p7_modern_ui_230104040121.ui.navigation.AppNavHost
import id.antasari.p7_modern_ui_230104040121.ui.theme.FullsunForestTheme

@Composable
fun FullsunForestApp(
    viewModel: AuthViewModel,
    navController: NavHostController // Terima NavController dari MainActivity
) {
    val useDarkTheme by viewModel.darkThemeEnabled.collectAsState()

    FullsunForestTheme(darkTheme = useDarkTheme) {
        // Langsung teruskan viewModel dan navController ke AppNavHost
        AppNavHost(
            viewModel = viewModel,
            navController = navController
        )
    }
}
