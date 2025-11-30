// D:/.../data/AccountStorage.kt (Buat paket baru 'data')

package id.antasari.p7_modern_ui_230104040121.data

import android.content.Context
import androidx.core.content.edit

class AccountStorage(context: Context) {
    private val prefs = context.getSharedPreferences("fullsun_forest_prefs", Context.MODE_PRIVATE)

    fun saveAccount(name: String, email: String, pass: String) {
        prefs.edit {
            putString("user_name", name)
            putString("user_email", email)
            putString("user_password_$email", pass) // Simpan password terenkripsi (idealnya)
        }
    }

    fun getAccountName(): String? = prefs.getString("user_name", null)
    fun getAccountEmail(): String? = prefs.getString("user_email", null)
    fun getPasswordForEmail(email: String): String? = prefs.getString("user_password_$email", null)

    fun setDarkTheme(enabled: Boolean) = prefs.edit { putBoolean("dark_theme", enabled) }
    fun isDarkThemeEnabled(): Boolean = prefs.getBoolean("dark_theme", false)

    fun setBiometricEnabled(enabled: Boolean) = prefs.edit { putBoolean("biometric_enabled", enabled) }
    fun isBiometricEnabled(): Boolean = prefs.getBoolean("biometric_enabled", false)
}
