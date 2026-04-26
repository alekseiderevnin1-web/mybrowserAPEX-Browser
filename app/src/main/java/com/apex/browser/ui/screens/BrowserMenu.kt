package com.apex.browser.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
fun ReaderModeScreen(
    title: String,
    content: String,
    fontSize: Float = 18f,
    onFontSizeIncrease: () -> Unit,
    onFontSizeDecrease: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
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
                            text = "Reader Mode",
                            style = MaterialTheme.typography.titleLarge,
                            color = ApexTextPrimary
                        )
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Font size controls
                        IconButton(onClick = onFontSizeDecrease) {
                            Icon(
                                imageVector = Icons.Default.Remove,
                                contentDescription = "Decrease font size",
                                tint = ApexTextPrimary
                            )
                        }
                        Text(
                            text = "${fontSize.toInt()}pt",
                            style = MaterialTheme.typography.bodySmall,
                            color = ApexTextSecondary
                        )
                        IconButton(onClick = onFontSizeIncrease) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Increase font size",
                                tint = ApexTextPrimary
                            )
                        }
                    }
                }
            }

            // Content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp)
            ) {
                if (title.isNotEmpty()) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = ApexTextPrimary,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                }
                
                Text(
                    text = content,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        lineHeight = (fontSize * 1.5).dp
                    ),
                    color = ApexTextPrimary,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun BrowserMenu(
    isBookmarked: Boolean,
    isAdBlockEnabled: Boolean,
    isReaderModeAvailable: Boolean,
    onBookmarkToggle: () -> Unit,
    onAddToHomeScreen: () -> Unit,
    onShare: () -> Unit,
    onFindInPage: () -> Unit,
    onReaderModeToggle: () -> Unit,
    onAdBlockToggle: () -> Unit,
    onDesktopSiteToggle: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToDownloads: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isDesktopSiteEnabled by remember { mutableStateOf(false) }
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f))
            .clickable(onClick = onDismiss)
    ) {
        Surface(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .width(280.dp),
            color = ApexSurface,
            shape = MaterialTheme.shapes.medium
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                // Menu Header
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Menu",
                        style = MaterialTheme.typography.titleLarge,
                        color = ApexTextPrimary
                    )
                }

                HorizontalDivider(color = ApexDarkGray)

                // Menu Items
                MenuItem(
                    icon = if (isBookmarked) Icons.Default.Star else Icons.Default.StarBorder,
                    text = if (isBookmarked) "Remove Bookmark" else "Add Bookmark",
                    onClick = {
                        onBookmarkToggle()
                        onDismiss()
                    }
                )

                MenuItem(
                    icon = Icons.Default.AddToHomeScreen,
                    text = "Add to Home Screen",
                    onClick = {
                        onAddToHomeScreen()
                        onDismiss()
                    }
                )

                MenuItem(
                    icon = Icons.Default.Share,
                    text = "Share",
                    onClick = {
                        onShare()
                        onDismiss()
                    }
                )

                HorizontalDivider(color = ApexDarkGray)

                MenuItem(
                    icon = Icons.Default.Search,
                    text = "Find in Page",
                    onClick = {
                        onFindInPage()
                        onDismiss()
                    }
                )

                if (isReaderModeAvailable) {
                    MenuItem(
                        icon = Icons.Default.Article,
                        text = "Reader Mode",
                        onClick = {
                            onReaderModeToggle()
                            onDismiss()
                        }
                    )
                }

                HorizontalDivider(color = ApexDarkGray)

                MenuItemWithSwitch(
                    icon = Icons.Default.AdBlock,
                    text = "Ad Blocker",
                    checked = isAdBlockEnabled,
                    onCheckedChange = {
                        onAdBlockToggle()
                    }
                )

                MenuItemWithSwitch(
                    icon = Icons.Default.Computer,
                    text = "Desktop Site",
                    checked = isDesktopSiteEnabled,
                    onCheckedChange = { isDesktopSiteEnabled = it }
                )

                HorizontalDivider(color = ApexDarkGray)

                MenuItem(
                    icon = Icons.Default.History,
                    text = "History",
                    onClick = {
                        onNavigateToHistory()
                        onDismiss()
                    }
                )

                MenuItem(
                    icon = Icons.Default.Download,
                    text = "Downloads",
                    onClick = {
                        onNavigateToDownloads()
                        onDismiss()
                    }
                )

                HorizontalDivider(color = ApexDarkGray)

                MenuItem(
                    icon = Icons.Default.Settings,
                    text = "Settings",
                    onClick = {
                        onNavigateToSettings()
                        onDismiss()
                    }
                )
            }
        }
    }
}

@Composable
private fun MenuItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = ApexTextPrimary,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = ApexTextPrimary
        )
    }
}

@Composable
private fun MenuItemWithSwitch(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = ApexTextPrimary,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                color = ApexTextPrimary
            )
        }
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
    }
}
