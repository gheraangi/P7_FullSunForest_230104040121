package id.antasari.p7_modern_ui_230104040121

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController // <-- TAMBAHKAN impor ini
import id.antasari.p7_modern_ui_230104040121.ui.navigation.AppNavHost
import id.antasari.p7_modern_ui_230104040121.ui.theme.FullsunForestTheme

@Composable// PERBAIKI NAMA FUNGSI: Nama fungsi seharusnya tidak sama dengan nama ViewModel
fun SecureAuthApp(viewModel: AuthViewModel = viewModel()) {
    val darkTheme by viewModel.darkThemeEnabled.collectAsState()

// Gunakan FullsunForestTheme yang sudah ada
    FullsunForestTheme(darkTheme = darkTheme) {
        // PERBAIKI: Tambahkan parameter navController yang hilang
        AppNavHost(
            viewModel = viewModel,
            navController = rememberNavController() // Buat NavController di sini
        )
    }
}


