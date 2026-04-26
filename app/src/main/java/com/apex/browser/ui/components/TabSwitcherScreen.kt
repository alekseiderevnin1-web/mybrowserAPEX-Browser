package com.apex.browser.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.apex.core.domain.model.Tab
import com.apex.ui.theme.ApexAccent
import com.apex.ui.theme.ApexBlack
import com.apex.ui.theme.ApexDarkGray
import com.apex.ui.theme.ApexTextPrimary
import com.apex.ui.theme.ApexTextSecondary
import com.apex.ui.theme.DarkLoftCard

@Composable
fun TabSwitcherScreen(
    tabs: List<Tab> = emptyList(),
    onTabSelected: (Tab) -> Unit = {},
    onTabClosed: (Tab) -> Unit = {},
    onNewTab: () -> Unit = {},
    onNavigateBack: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ApexBlack)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = ApexTextPrimary
                )
            }
            
            Text(
                text = "Tabs (${tabs.size})",
                style = androidx.compose.material3.MaterialTheme.typography.headlineSmall,
                color = ApexTextPrimary
            )
            
            IconButton(
                onClick = onNewTab,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "New Tab",
                    tint = ApexAccent,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
        
        // Tabs Grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(tabs, key = { it.id }) { tab ->
                TabCard(
                    tab = tab,
                    onSelect = { onTabSelected(tab) },
                    onClose = { onTabClosed(tab) }
                )
            }
            
            if (tabs.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillParentMaxSize()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No tabs open\nTap + to create a new tab",
                            style = androidx.compose.material3.MaterialTheme.typography.bodyLarge,
                            color = ApexTextSecondary,
                            align = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TabCard(
    tab: Tab,
    onSelect: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    DarkLoftCard(
        modifier = modifier
            .aspectRatio(0.75f)
            .clickable(onClick = onSelect),
        backgroundColor = ApexDarkGray,
        borderColor = ApexAccent.copy(alpha = 0.3f),
        cornerRadius = 12.dp
    ) {
        Box {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
            ) {
                // Favicon or placeholder
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(ApexBlack),
                    contentAlignment = Alignment.Center
                ) {
                    if (tab.faviconUrl != null) {
                        AsyncImage(
                            model = tab.faviconUrl,
                            contentDescription = tab.title ?: tab.url,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(4.dp),
                            contentScale = ContentScale.Fit
                        )
                    } else {
                        Text(
                            text = tab.url.replace("https://", "")
                                .replace("http://", "")
                                .take(1)
                                .uppercase(),
                            style = androidx.compose.material3.MaterialTheme.typography.displaySmall,
                            color = ApexTextSecondary
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                // Title/URL
                Text(
                    text = tab.title ?: tab.url
                        .replace("https://", "")
                        .replace("http://", "")
                        .trimEnd('/'),
                    style = androidx.compose.material3.MaterialTheme.typography.bodyMedium,
                    color = ApexTextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            
            // Close button
            IconButton(
                onClick = onClose,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(28.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close tab",
                    tint = ApexTextSecondary,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}
