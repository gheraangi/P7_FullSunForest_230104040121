// D:/.../ui/screens/HomeScreen.kt

package id.antasari.p7_modern_ui_230104040121.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui_230104040121.R
import id.antasari.p7_modern_ui_230104040121.ui.components.AppTopBar
import id.antasari.p7_modern_ui_230104040121.ui.components.SectionHeader

data class QuickAction(val title: String, val icon: @Composable () -> Unit, val onClick: () -> Unit)
data class ActivityLog(val description: String, val timestamp: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    userName: String?,
    onLogoutClick: () -> Unit,
    onViewSecurityClick: () -> Unit,
    onOpenSettingsClick: () -> Unit
) {
    val quickActions = listOf(
        QuickAction("Security Hub", { Icon(Icons.Default.Security, null) }, onViewSecurityClick),
        QuickAction("Settings", { Icon(Icons.Default.Settings, null) }, onOpenSettingsClick)
    )
    val activityLogs = listOf(
        ActivityLog("Successful login from new device.", "2 mins ago"),
        ActivityLog("Password strength checked: Strong.", "1 hour ago"),
        ActivityLog("Biometric login enabled.", "1 day ago")
    )

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Sanctuary",
                canNavigateBack = false,
                actions = {
                    IconButton(onClick = { /* TODO: Notif flow */ }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // --- 1. Header Sapaan yang Diperbarui ---
            item {
                GreetingSection(userName = userName ?: "User")
            }

            // --- 2. Kartu Skor Keamanan Baru ---
            item {
                SecurityScoreCard(score = 92, onCardClick = onViewSecurityClick)
            }

            // --- 3. Aksi Cepat ---
            item {
                SectionHeader(title = "Quick Actions")
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    quickActions.forEach { action ->
                        QuickActionItem(
                            action = action,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // --- 4. Aktivitas Terbaru ---
            item {
                SectionHeader(title = "Recent Activity", actionText = "View All") { /* Nav */ }
            }
            items(activityLogs) { log ->
                ActivityLogItem(log = log)
            }

            // --- 5. Tombol Logout ---
            item {
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedButton(
                    onClick = onLogoutClick,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        brush = SolidColor(MaterialTheme.colorScheme.error)
                    )
                ) {
                    Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Logout & Lock")
                }
            }
        }
    }
}

@Composable
fun GreetingSection(userName: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp), // Sedikit padding untuk simetri
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                "Welcome back,",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                userName,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }
        Image(
            painter = painterResource(id = R.drawable.user_avatar), // Ganti dg avatar asli
            contentDescription = "User Avatar",
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecurityScoreCard(score: Int, onCardClick: () -> Unit) {
    val statusColor = if (score > 85) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onCardClick,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHighest)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    progress = { score / 100f },
                    modifier = Modifier.size(70.dp),
                    strokeWidth = 6.dp,
                    color = statusColor,
                    trackColor = MaterialTheme.colorScheme.surface
                )
                Text(
                    text = score.toString(),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "Excellent Security",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Tap to see details and recommendations",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "View Details")
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuickActionItem(action: QuickAction, modifier: Modifier = Modifier) {
    // Gunakan OutlinedCard agar tidak seberat kartu utama
    OutlinedCard(
        modifier = modifier.height(90.dp),
        onClick = action.onClick
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            action.icon()
            Spacer(Modifier.height(8.dp))
            Text(action.title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun ActivityLogItem(log: ActivityLog) {
    ListItem(
        headlineContent = { Text(log.description, style = MaterialTheme.typography.bodyMedium) },
        trailingContent = {
            Text(
                log.timestamp,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        },
        leadingContent = {
            Icon(Icons.Filled.History, contentDescription = "Activity Log Icon", tint = MaterialTheme.colorScheme.secondary)
        },
        colors = ListItemDefaults.colors(containerColor = Color.Transparent)
    )
}
