// D:/.../ui/screens/SecurityDetailsScreen.kt

package id.antasari.p7_modern_ui_230104040121.ui.screens

import androidx.compose.foundation.layout.*import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.antasari.p7_modern_ui_230104040121.ui.components.AppTopBar
import id.antasari.p7_modern_ui_230104040121.ui.components.SectionHeader

data class SecurityChecklistItemData(
    val icon: ImageVector,
    val title: String,
    val subtitle: String,
    val isSecure: Boolean
)

data class RecommendationItemData(
    val title: String,
    val description: String,
    val actionText: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecurityDetailsScreen(onBackClick: () -> Unit) {
    val securityChecklist = listOf(
        SecurityChecklistItemData(Icons.Default.VpnKey, "Password Strength", "Your password is rated as strong.", true),
        SecurityChecklistItemData(Icons.Default.PhoneAndroid, "Active Devices", "2 devices currently signed in.", true),
        SecurityChecklistItemData(Icons.Default.NotificationsActive, "Login Alerts", "You are receiving alerts for new logins.", true),
        SecurityChecklistItemData(Icons.Default.Factory, "Two-Factor Auth", "Not enabled for your account.", false)
    )
    val recommendations = listOf(
        RecommendationItemData("Enable Two-Factor Auth", "Add an extra layer of security to prevent unauthorized access.", "Enable"),
        RecommendationItemData("Review Signed-in Devices", "Regularly check and remove devices you no longer use.", "Review")
    )

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Security Details",
                canNavigateBack = true,
                onNavigateBack = onBackClick
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(vertical = 20.dp), // Padding horizontal diatur oleh ListItem
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // --- 1. Header Skor ---
            item {
                SecurityScoreHeader(score = 92, modifier = Modifier.padding(horizontal = 16.dp))
            }

            // --- 2. Daftar Periksa Keamanan ---
            item {
                SectionHeader("Security Checklist", modifier = Modifier.padding(horizontal = 16.dp))
            }
            items(securityChecklist) { item ->
                SecurityChecklistItem(item = item)
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
            }

            // --- 3. Rekomendasi ---
            item {
                SectionHeader("Recommendations", modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp))
            }
            items(recommendations) { item ->
                RecommendationItem(item = item, modifier = Modifier.padding(horizontal = 16.dp))
            }
        }
    }
}

@Composable
fun SecurityScoreHeader(score: Int, modifier: Modifier = Modifier) {
    // ... (Implementasi tidak berubah, hanya modifier ditambahkan)
    val statusColor = when {
        score > 85 -> MaterialTheme.colorScheme.primary
        score > 60 -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.error
    }
    val statusText = when {
        score > 85 -> "Excellent"
        score > 60 -> "Good"
        else -> "Needs Attention"
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Your Overall Security Score", style = MaterialTheme.typography.titleMedium)
        Box(contentAlignment = Alignment.Center) {
            CircularProgressIndicator(
                progress = { score / 100f },
                modifier = Modifier.size(140.dp),
                strokeWidth = 10.dp,
                color = statusColor,
                trackColor = MaterialTheme.colorScheme.surfaceContainer
            )
            Text(
                text = score.toString(),
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold
            )
        }
        AssistChip(
            onClick = { },
            label = { Text(statusText) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    modifier = Modifier.size(AssistChipDefaults.IconSize)
                )
            },
            colors = AssistChipDefaults.assistChipColors(
                leadingIconContentColor = statusColor
            )
        )
    }
}

@Composable
fun SecurityChecklistItem(item: SecurityChecklistItemData) {
    // Gunakan ListItem untuk konsistensi dan kebersihan
    ListItem(
        headlineContent = { Text(item.title, fontWeight = FontWeight.SemiBold) },
        supportingContent = { Text(item.subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant) },
        leadingContent = {
            Icon(
                item.icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        },
        trailingContent = {
            Icon(
                imageVector = if (item.isSecure) Icons.Default.CheckCircle else Icons.Default.Warning,
                contentDescription = if (item.isSecure) "Secure" else "Insecure",
                tint = if (item.isSecure) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
            )
        },
        colors = ListItemDefaults.colors(containerColor = Color.Transparent)
    )
}

@Composable
fun RecommendationItem(item: RecommendationItemData, modifier: Modifier = Modifier) {
    // Gunakan warna container yang berbeda untuk menonjol
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(item.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                item.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onTertiaryContainer
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { /* TODO: Handle action */ },
                modifier = Modifier.align(Alignment.End),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiary,
                    contentColor = MaterialTheme.colorScheme.onTertiary
                )
            ) {
                Text(item.actionText)
            }
        }
    }
}
