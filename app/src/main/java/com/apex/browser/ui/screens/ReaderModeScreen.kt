package com.apex.browser.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.apex.core.domain.model.ReaderTheme
import com.apex.ui.theme.ApexBlack
import com.apex.ui.theme.ApexDarkGray
import com.apex.ui.theme.ApexTextPrimary
import com.apex.ui.theme.ApexTextSecondary

@Composable
fun ReaderModeScreen(
    title: String,
    content: String,
    fontSize: Float = 18f,
    readerTheme: ReaderTheme = ReaderTheme.DARK,
    onFontSizeIncrease: () -> Unit,
    onFontSizeDecrease: () -> Unit,
    onThemeChange: (ReaderTheme) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when (readerTheme) {
        ReaderTheme.LIGHT -> Color(0xFFF5F5F5)
        ReaderTheme.DARK -> ApexBlack
        ReaderTheme.SEPIA -> Color(0xFFF4ECD8)
    }
    
    val textColor = when (readerTheme) {
        ReaderTheme.LIGHT -> Color(0xFF1A1A1A)
        ReaderTheme.DARK -> ApexTextPrimary
        ReaderTheme.SEPIA -> Color(0xFF5B4636)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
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
                        
                        Spacer(modifier = Modifier.width(8.dp))
                        
                        // Theme selector
                        ThemeSelector(
                            currentTheme = readerTheme,
                            onThemeSelected = onThemeChange
                        )
                    }
                }
            }

            // Article Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium.copy(fontSize = (fontSize * 1.5).sp),
                    color = textColor,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                
                Text(
                    text = content,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontSize = fontSize.sp,
                        lineHeight = (fontSize * 1.6).sp
                    ),
                    color = textColor,
                    lineHeight = (fontSize * 1.6).sp
                )
            }
        }
    }
}

@Composable
private fun ThemeSelector(
    currentTheme: ReaderTheme,
    onThemeSelected: (ReaderTheme) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ReaderTheme.entries.forEach { theme ->
            val isSelected = currentTheme == theme
            Box(
                modifier = modifier
                    .size(32.dp)
                    .background(
                        color = when (theme) {
                            ReaderTheme.LIGHT -> Color(0xFFF5F5F5)
                            ReaderTheme.DARK -> Color(0xFF1A1A1A)
                            ReaderTheme.SEPIA -> Color(0xFFF4ECD8)
                        },
                        shape = MaterialTheme.shapes.small
                    )
                    .then(
                        if (isSelected) {
                            Modifier.padding(2.dp)
                        } else {
                            Modifier
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(ApexTextPrimary, shape = MaterialTheme.shapes.small)
                    )
                }
            }
        }
    }
}
