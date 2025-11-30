// D:/.../ui/screens/SettingsScreen.kt

package id.antasari.p7_modern_ui_230104040121.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui_230104040121.ui.components.AppTopBar
import id.antasari.p7_modern_ui_230104040121.ui.components.SectionHeader

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    isBiometricEnabled: Boolean,
    onBiometricChange: (Boolean) -> Unit,
    onBackClick: () -> Unit,
    onDeleteAccountClick: () -> Unit
) {
    Scaffold(
        topBar = {
            AppTopBar(
                title = "Settings",
                canNavigateBack = true,
                onNavigateBack = onBackClick
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            // --- 1. Pengaturan Tampilan ---
            item {
                SectionHeader("Appearance", modifier = Modifier.padding(horizontal = 16.dp))
            }
            item {
                SettingsListItem(
                    icon = Icons.Default.Brightness6,
                    title = "Dark Mode",
                    subtitle = "Reduce glare and improve night viewing",
                    control = { Switch(checked = isDarkMode, onCheckedChange = null) }, // onCheckedChange di handle oleh clickable
                    onClick = { onDarkModeChange(!isDarkMode) }
                )
            }

            item { HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp)) }

            // --- 2. Pengaturan Keamanan ---
            item {
                SectionHeader("Security", modifier = Modifier.padding(horizontal = 16.dp))
            }
            item {
                SettingsListItem(
                    icon = Icons.Default.Fingerprint,
                    title = "Biometric Sign-In",
                    subtitle = "Use your fingerprint to sign in faster",
                    control = { Switch(checked = isBiometricEnabled, onCheckedChange = null) },
                    onClick = { onBiometricChange(!isBiometricEnabled) }
                )
            }
            item {
                SettingsListItem(
                    icon = Icons.Default.Notifications,
                    title = "Login Alerts",
                    subtitle = "Get notified about new sign-ins",
                    control = { Switch(checked = true, onCheckedChange = {}) }
                )
            }

            item { HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp)) }

            // --- 3. Pengaturan Akun ---
            item {
                SectionHeader("Account", modifier = Modifier.padding(horizontal = 16.dp))
            }
            item {
                SettingsListItem(
                    icon = Icons.Default.Delete,
                    title = "Delete Account",
                    subtitle = "Permanently delete your account and data",
                    isDestructive = true,
                    onClick = onDeleteAccountClick
                )
            }
        }
    }
}

@Composable
private fun SettingsListItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    isDestructive: Boolean = false,
    control: (@Composable () -> Unit)? = null,
    onClick: (() -> Unit)? = null
) {
    val titleColor = if (isDestructive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
    val iconColor = if (isDestructive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary
    val finalModifier = if (onClick != null) modifier.clickable(onClick = onClick) else modifier

    ListItem(
        modifier = finalModifier,
        headlineContent = { Text(title, color = titleColor) },
        supportingContent = { Text(subtitle) },
        leadingContent = { Icon(icon, contentDescription = null, tint = iconColor) },
        trailingContent = control,
        colors = ListItemDefaults.colors(containerColor = Color.Transparent)
    )
}
