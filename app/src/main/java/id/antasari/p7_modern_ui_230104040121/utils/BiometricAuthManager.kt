package id.antasari.p7_modern_ui_230104040121.utils

import androidx.appcompat.app.AppCompatActivity
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat

class BiometricAuthManager(
    private val activity: AppCompatActivity,
    private val onSuccess: (BiometricPrompt.AuthenticationResult) -> Unit,
    private val onError: (Int, CharSequence) -> Unit,
    private val onFailed: () -> Unit
) {
    private val executor = ContextCompat.getMainExecutor(activity)
    private val biometricPrompt = BiometricPrompt(
        activity, executor,
        object : BiometricPrompt.AuthenticationCallback() {
            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                super.onAuthenticationSucceeded(result)
                onSuccess(result)
            }

            override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                super.onAuthenticationError(errorCode, errString)
                onError(errorCode, errString)
            }

            override fun onAuthenticationFailed() {
                super.onAuthenticationFailed()
                onFailed()
            }
        })

    private val promptInfo = BiometricPrompt.PromptInfo.Builder()
        .setTitle("Biometric Sign-in")
        .setSubtitle("Use your fingerprint or face to sign in")
        .setNegativeButtonText("Use account password")
        .build()

    fun showBiometricPrompt() {
        biometricPrompt.authenticate(promptInfo)
    }
}