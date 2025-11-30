// D:/P7_FullSunForest_230104040121/app/src/main/java/id/antasari/p7_modern_ui_230104040121/MainActivity.kt

package id.antasari.p7_modern_ui_230104040121

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity // <-- GANTI KE AppCompatActivity
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import id.antasari.p7_modern_ui_230104040121.data.AccountStorage
import id.antasari.p7_modern_ui_230104040121.ui.navigation.AppNavHost
import id.antasari.p7_modern_ui_230104040121.ui.navigation.Screen
import id.antasari.p7_modern_ui_230104040121.ui.theme.FullsunForestTheme

class MainActivity : AppCompatActivity(), LifecycleEventObserver { // <-- Gunakan AppCompatActivity

    private var navController: NavController? = null
    private var needsLock = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycle.addObserver(this)

        // --- Inisialisasi ViewModel dengan benar ---
        val accountStorage = AccountStorage(applicationContext)
        val authViewModelFactory = AuthViewModelFactory(accountStorage, applicationContext)
        val authViewModel: AuthViewModel by viewModels { authViewModelFactory }

        setContent {
            // --- Ambil state tema dari ViewModel ---
            val useDarkTheme by authViewModel.darkThemeEnabled.collectAsState()

            // --- Buat NavController di sini ---
            val appNavController = rememberNavController()
            navController = appNavController // Simpan referensi untuk LifecycleObserver

            // --- Terapkan tema dan panggil AppNavHost ---
            FullsunForestTheme(darkTheme = useDarkTheme) {
                AppNavHost(
                    viewModel = authViewModel,
                    navController = appNavController
                )
            }
        }
    }

    override fun onStateChanged(source: LifecycleOwner, event: Lifecycle.Event) {
        if (event == Lifecycle.Event.ON_STOP) {
            // Tandai aplikasi perlu dikunci saat kembali, jika pengguna sudah login
            val currentRoute = navController?.currentBackStackEntry?.destination?.route
            if (currentRoute != null && currentRoute != Screen.Login.route && currentRoute != Screen.CreateAccount.route) {
                needsLock = true
            }
        }

        if (event == Lifecycle.Event.ON_START) {
            if (needsLock) {
                // Kunci aplikasi dengan kembali ke LoginScreen dan menghapus semua backstack
                navController?.navigate(Screen.Login.route) {
                    popUpTo(0) { inclusive = true }
                }
                needsLock = false // Reset flag
            }
        }
    }
}
