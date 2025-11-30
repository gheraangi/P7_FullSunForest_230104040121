// D:/P7_FullSunForest_230104040121/app/src/main/java/id/antasari/p7_modern_ui_230104040121/ui/navigation/AppNavHost.kt

package id.antasari.p7_modern_ui_230104040121.ui.navigation

import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import id.antasari.p7_modern_ui_230104040121.AuthEvent
import id.antasari.p7_modern_ui_230104040121.AuthViewModel
import id.antasari.p7_modern_ui_230104040121.ui.screens.*
import id.antasari.p7_modern_ui_230104040121.utils.BiometricAuthManager

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object CreateAccount : Screen("create_account")
    object Home : Screen("home")
    object SecurityDetails : Screen("security_details")
    object Settings : Screen("settings")
}

@Composable
fun AppNavHost(
    viewModel: AuthViewModel,
    navController: NavHostController, // Terima NavController untuk App Lock
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val activity = LocalContext.current as AppCompatActivity

    // Efek untuk menangani event sekali jalan dari ViewModel
    LaunchedEffect(key1 = Unit) {
        viewModel.authEvents.collect { event ->
            when (event) {
                is AuthEvent.ShowBiometricPrompt -> {
                    val biometricAuthManager = BiometricAuthManager(
                        activity = activity,
                        onSuccess = { viewModel.onBiometricSignInSuccess() },
                        onError = { _, _ -> /* Bisa ditambahkan logika untuk menampilkan Snackbar/Toast */ },
                        onFailed = { /* Bisa ditambahkan logika untuk menampilkan Snackbar/Toast */ }
                    )
                    biometricAuthManager.showBiometricPrompt()
                }
            }
        }
    }

    // Efek untuk menangani navigasi setelah login/signup sukses
    LaunchedEffect(uiState.loginSuccess) {
        if (uiState.loginSuccess) {
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Login.route) { inclusive = true }
            }
            viewModel.onLoginNavigated()
        }
    }

    LaunchedEffect(uiState.signUpSuccess) {
        if (uiState.signUpSuccess) {
            navController.popBackStack()
            viewModel.onSignUpNavigated()
        }
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route,
        modifier = modifier
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onSignInClick = viewModel::onSignInClick,
                onCreateAccountClick = { navController.navigate(Screen.CreateAccount.route) },
                onBiometricClick = viewModel::onBiometricSignInRequested,
                errorMessage = uiState.errorMessage,
                isBiometricAvailable = uiState.isBiometricAvailable
            )
        }

        composable(Screen.CreateAccount.route) {
            CreateAccountScreen(
                onSignUpClick = viewModel::onSignUpClick,
                onSignInClick = { navController.popBackStack() },
                errorMessage = uiState.errorMessage
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                userName = uiState.currentUserName,
                onLogoutClick = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                },
                onViewSecurityClick = { navController.navigate(Screen.SecurityDetails.route) },
                onOpenSettingsClick = { navController.navigate(Screen.Settings.route) }
            )
        }

        composable(Screen.SecurityDetails.route) {
            SecurityDetailsScreen(onBackClick = { navController.popBackStack() })
        }

        composable(Screen.Settings.route) {
            val isDarkMode by viewModel.darkThemeEnabled.collectAsState()
            val isBiometricOn by viewModel.isBiometricEnabled.collectAsState()

            SettingsScreen(
                isDarkMode = isDarkMode,
                onDarkModeChange = viewModel::setDarkTheme,
                isBiometricEnabled = isBiometricOn,
                onBiometricChange = viewModel::setBiometricEnabled,
                onBackClick = { navController.popBackStack() },
                onDeleteAccountClick = { /* TODO: Tampilkan dialog konfirmasi */ }
            )
        }
    }
}
