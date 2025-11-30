// D:/.../ui/screens/LoginScreen.kt

package id.antasari.p7_modern_ui_230104040121.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui_230104040121.R
import id.antasari.p7_modern_ui_230104040121.ui.components.AppTextField
import id.antasari.p7_modern_ui_230104040121.ui.components.PrimaryButton
import id.antasari.p7_modern_ui_230104040121.ui.components.SecondaryOutlineButton

@Composable
fun LoginScreen(
    onSignInClick: (String, String) -> Unit,
    onCreateAccountClick: () -> Unit,
    onBiometricClick: () -> Unit,
    errorMessage: String?,
    isBiometricAvailable: Boolean
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.surface,
                        MaterialTheme.colorScheme.background
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding() // Agar UI naik saat keyboard muncul
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(80.dp))

            // 1. Logo Aplikasi
            Image(
                painter = painterResource(id = R.drawable.forest_logo), // Ganti dengan logo Anda
                contentDescription = "Fullsun Forest Logo",
                modifier = Modifier.size(100.dp)
            )
            Spacer(Modifier.height(16.dp))

            // 2. Header
            Text(
                "Welcome Back",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                "Sign in to your digital sanctuary",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(40.dp))

            // 3. Form Fields
            AppTextField(
                value = email,
                onValueChange = { email = it },
                label = "Email",
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email Icon") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            AppTextField(
                value = password,
                onValueChange = { password = it },
                label = "Password",
                isPasswordField = true,
                modifier = Modifier.fillMaxWidth()
            )

            if (!errorMessage.isNullOrBlank()) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 8.dp).fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = { /* TODO: Forgot Password Flow */ }) {
                    Text("Forgot password?")
                }
                if (isBiometricAvailable) {
                    IconButton(onClick = onBiometricClick) {
                        Icon(
                            imageVector = Icons.Default.Fingerprint,
                            contentDescription = "Use Biometric",
                            modifier = Modifier.size(36.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 4. Tombol Aksi
            PrimaryButton(
                text = "Sign In",
                onClick = { onSignInClick(email, password) }
            )
            Spacer(modifier = Modifier.height(12.dp))
            SecondaryOutlineButton(
                text = "Create a New Account",
                onClick = onCreateAccountClick
            )

            Spacer(modifier = Modifier.weight(1f)) // Dorong footer ke bawah

            // 5. Footer
            Text(
                "Secure your world, one tree at a time.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 24.dp)
            )
        }
    }
}
