// D:/P7_FullSunForest_230104040121/app/src/main/java/id/antasari/p7_modern_ui_230104040121/AuthViewModel.kt

package id.antasari.p7_modern_ui_230104040121

import android.content.Context
import android.util.Patterns
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricManager.Authenticators.BIOMETRIC_STRONG
import androidx.biometric.BiometricManager.Authenticators.DEVICE_CREDENTIAL
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import id.antasari.p7_modern_ui_230104040121.data.AccountStorage
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update

data class AuthUiState(
    val errorMessage: String? = null,
    val isBiometricAvailable: Boolean = false,
    val loginSuccess: Boolean = false,
    val signUpSuccess: Boolean = false,
    val currentUserName: String? = null
)

// Definisikan event yang bisa dikirim ViewModel ke UI
sealed class AuthEvent {
    object ShowBiometricPrompt : AuthEvent()
}

class AuthViewModel(
    private val storage: AccountStorage,
    private val biometricManager: BiometricManager
) : ViewModel() {

    private val _darkThemeEnabled = MutableStateFlow(storage.isDarkThemeEnabled())
    val darkThemeEnabled: StateFlow<Boolean> = _darkThemeEnabled.asStateFlow()

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val _isBiometricEnabled = MutableStateFlow(storage.isBiometricEnabled())
    val isBiometricEnabled: StateFlow<Boolean> = _isBiometricEnabled.asStateFlow()

    // Channel untuk mengirim event sekali jalan, seperti menampilkan dialog
    private val _eventChannel = Channel<AuthEvent>()
    val authEvents = _eventChannel.receiveAsFlow()

    init {
        checkBiometricAvailability()
        loadCurrentUserData()
    }

    private fun loadCurrentUserData() {
        val name = storage.getAccountName()
        if (name != null) {
            _uiState.update { it.copy(currentUserName = name) }
        }
    }

    fun setDarkTheme(enabled: Boolean) {
        _darkThemeEnabled.value = enabled
        storage.setDarkTheme(enabled)
    }

    fun setBiometricEnabled(enabled: Boolean) {
        _isBiometricEnabled.value = enabled
        storage.setBiometricEnabled(enabled)
    }

    fun onSignInClick(email: String, pass: String) {
        if (email.isBlank() || pass.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Email and password cannot be empty.") }
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _uiState.update { it.copy(errorMessage = "Invalid email format.") }
            return
        }

        val storedPassword = storage.getPasswordForEmail(email)

        if (storedPassword == null) {
            _uiState.update { it.copy(errorMessage = "Account not registered.") }
        } else if (storedPassword != pass) {
            _uiState.update { it.copy(errorMessage = "Incorrect password.") }
        } else {
            val name = storage.getAccountName()
            _uiState.update {
                it.copy(
                    errorMessage = null,
                    loginSuccess = true,
                    currentUserName = name
                )
            }
        }
    }

    fun onSignUpClick(name: String, email: String, pass: String, confirmPass: String) {
        if (name.isBlank() || email.isBlank() || pass.isBlank() || confirmPass.isBlank()) {
            _uiState.update { it.copy(errorMessage = "All fields are required.") }
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _uiState.update { it.copy(errorMessage = "Invalid email format.") }
            return
        }
        if (pass.length < 6) {
            _uiState.update { it.copy(errorMessage = "Password must be at least 6 characters.") }
            return
        }
        if (pass != confirmPass) {
            _uiState.update { it.copy(errorMessage = "Passwords do not match.") }
            return
        }
        if (storage.getPasswordForEmail(email) != null) {
            _uiState.update { it.copy(errorMessage = "This email is already registered.") }
            return
        }

        storage.saveAccount(name, email, pass)
        _uiState.update { it.copy(errorMessage = null, signUpSuccess = true) }
    }

    fun onBiometricSignInRequested() {
        if (storage.getAccountEmail() == null) {
            _uiState.update { it.copy(errorMessage = "No account is set up for biometric sign-in.") }
            return
        }
        if (storage.isBiometricEnabled()) {
            _eventChannel.trySend(AuthEvent.ShowBiometricPrompt)
        } else {
            _uiState.update { it.copy(errorMessage = "Please enable biometric sign-in in Settings first.") }
        }
    }

    fun onBiometricSignInSuccess() {
        val name = storage.getAccountName()
        _uiState.update {
            it.copy(
                errorMessage = null,
                loginSuccess = true,
                currentUserName = name
            )
        }
    }

    fun onLoginNavigated() {
        _uiState.update { it.copy(loginSuccess = false) }
    }

    fun onSignUpNavigated() {
        _uiState.update { it.copy(signUpSuccess = false, errorMessage = null) }
    }

    private fun checkBiometricAvailability() {
        val canAuthenticate = biometricManager.canAuthenticate(BIOMETRIC_STRONG or DEVICE_CREDENTIAL)
        val isAvailable = canAuthenticate == BiometricManager.BIOMETRIC_SUCCESS
        _uiState.update { it.copy(isBiometricAvailable = isAvailable) }
    }
}

class AuthViewModelFactory(
    private val storage: AccountStorage,
    private val context: Context
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            val biometricManager = BiometricManager.from(context)
            @Suppress("UNCHECKED_CAST")
            return AuthViewModel(storage, biometricManager) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
