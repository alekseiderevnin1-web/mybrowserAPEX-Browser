package com.apex.browser.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.apex.ui.theme.ApexAccent
import com.apex.ui.theme.ApexBlack
import com.apex.ui.theme.ApexDarkGray
import com.apex.ui.theme.ApexSurface
import com.apex.ui.theme.ApexTextPrimary
import com.apex.ui.theme.ApexTextSecondary

@Composable
fun SettingsScreen(
    isAdBlockEnabled: Boolean,
    isDarkModeEnabled: Boolean,
    isJavaScriptEnabled: Boolean,
    onAdBlockToggle: (Boolean) -> Unit,
    onDarkModeToggle: (Boolean) -> Unit,
    onJavaScriptToggle: (Boolean) -> Unit,
    onClearHistory: () -> Unit,
    onClearCache: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showClearHistoryConfirm by remember { mutableStateOf(false) }
    var showClearCacheConfirm by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize().background(ApexBlack)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top Bar
            Surface(
                color = ApexDarkGray,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(onClick = onNavigateBack) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                tint = ApexTextPrimary
                            )
                        }
                        Text(
                            text = "Settings",
                            style = MaterialTheme.typography.titleLarge,
                            color = ApexTextPrimary
                        )
                    }
                }
            }

            // Settings List
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                // Privacy & Security Section
                item {
                    SettingsSectionTitle(title = "Privacy & Security")
                }
                
                item {
                    SettingsToggleItem(
                        icon = Icons.Default.Shield,
                        title = "Ad Blocker",
                        subtitle = "Block ads and trackers",
                        checked = isAdBlockEnabled,
                        onCheckedChange = onAdBlockToggle
                    )
                }

                item {
                    SettingsToggleItem(
                        icon = Icons.Default.History,
                        title = "Clear Browsing History",
                        subtitle = "Remove all browsing history",
                        onClick = { showClearHistoryConfirm = true }
                    )
                }

                item {
                    SettingsToggleItem(
                        icon = Icons.Default.DeleteSweep,
                        title = "Clear Cache",
                        subtitle = "Remove cached data",
                        onClick = { showClearCacheConfirm = true }
                    )
                }

                // Appearance Section
                item {
                    SettingsSectionTitle(title = "Appearance")
                }

                item {
                    SettingsToggleItem(
                        icon = Icons.Default.Palette,
                        title = "Dark Mode",
                        subtitle = "Use dark theme",
                        checked = isDarkModeEnabled,
                        onCheckedChange = onDarkModeToggle
                    )
                }

                // Advanced Section
                item {
                    SettingsSectionTitle(title = "Advanced")
                }

                item {
                    SettingsToggleItem(
                        icon = Icons.Default.Code,
                        title = "JavaScript",
                        subtitle = "Enable JavaScript for websites",
                        checked = isJavaScriptEnabled,
                        onCheckedChange = onJavaScriptToggle
                    )
                }

                // About Section
                item {
                    SettingsSectionTitle(title = "About")
                }

                item {
                    SettingsInfoItem(
                        icon = Icons.Default.Info,
                        title = "Version",
                        subtitle = "1.0.0 Alpha"
                    )
                }

                item {
                    SettingsInfoItem(
                        icon = Icons.Default.Description,
                        title = "Open Source Licenses",
                        subtitle = "View licenses"
                    )
                }
            }
        }

        // Clear History Confirmation Dialog
        if (showClearHistoryConfirm) {
            AlertDialog(
                onDismissRequest = { showClearHistoryConfirm = false },
                title = { Text("Clear History") },
                text = { Text("Are you sure you want to clear all browsing history?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            onClearHistory()
                            showClearHistoryConfirm = false
                        }
                    ) {
                        Text("Clear", color = Color.Red)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showClearHistoryConfirm = false }) {
                        Text("Cancel")
                    }
                },
                containerColor = ApexSurface
            )
        }

        // Clear Cache Confirmation Dialog
        if (showClearCacheConfirm) {
            AlertDialog(
                onDismissRequest = { showClearCacheConfirm = false },
                title = { Text("Clear Cache") },
                text = { Text("Are you sure you want to clear all cached data?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            onClearCache()
                            showClearCacheConfirm = false
                        }
                    ) {
                        Text("Clear", color = Color.Red)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showClearCacheConfirm = false }) {
                        Text("Cancel")
                    }
                },
                containerColor = ApexSurface
            )
        }
    }
}

@Composable
private fun SettingsSectionTitle(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = ApexTextSecondary,
        modifier = modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    )
}

@Composable
private fun SettingsToggleItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String? = null,
    checked: Boolean = false,
    onCheckedChange: ((Boolean) -> Unit)? = null,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp)
            .then(
                if (onClick != null || onCheckedChange != null) {
                    Modifier.clickable { 
                        onClick?.invoke() 
                    }
                } else {
                    Modifier
                }
            ),
        colors = CardDefaults.cardColors(containerColor = ApexSurface),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = ApexAccent,
                    modifier = Modifier.size(24.dp)
                )
                Column(
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.bodyLarge,
                        color = ApexTextPrimary
                    )
                    if (subtitle != null) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = ApexTextSecondary
                        )
                    }
                }
            }
            
            if (onCheckedChange != null) {
                Switch(
                    checked = checked,
                    onCheckedChange = onCheckedChange,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = ApexBlack,
                        checkedTrackColor = ApexAccent,
                        uncheckedThumbColor = ApexTextSecondary,
                        uncheckedTrackColor = ApexDarkGray
                    )
                )
            } else if (onClick != null) {
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = ApexTextSecondary
                )
            }
        }
    }
}

@Composable
private fun SettingsInfoItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = ApexSurface),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = ApexTextSecondary,
                modifier = Modifier.size(24.dp)
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    color = ApexTextPrimary
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = ApexTextSecondary
                )
            }
        }
    }
}
