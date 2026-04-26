package com.apex.browser.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CreateNewFolder
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.apex.core.domain.model.Bookmark
import com.apex.core.domain.model.BookmarkFolder
import com.apex.ui.theme.ApexAccent
import com.apex.ui.theme.ApexBlack
import com.apex.ui.theme.ApexDarkGray
import com.apex.ui.theme.ApexTextPrimary
import com.apex.ui.theme.ApexTextSecondary

@Composable
fun BookmarksScreen(
    bookmarks: List<Bookmark> = emptyList(),
    folders: List<BookmarkFolder> = emptyList(),
    onBookmarkSelected: (Bookmark) -> Unit = {},
    onBookmarkClick: (String) -> Unit = {},
    onFolderSelected: (BookmarkFolder) -> Unit = {},
    onCreateFolder: () -> Unit = {},
    onNavigateBack: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var currentFolderId by remember { mutableStateOf<String?>(null) }
    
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
                text = "Bookmarks",
                style = MaterialTheme.typography.headlineSmall,
                color = ApexTextPrimary
            )
            
            IconButton(
                onClick = onCreateFolder,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.CreateNewFolder,
                    contentDescription = "New Folder",
                    tint = ApexAccent,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
        
        // Content
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Folders section
            if (folders.isNotEmpty()) {
                items(folders, key = { it.id }) { folder ->
                    FolderItem(
                        folder = folder,
                        onClick = { onFolderSelected(folder) }
                    )
                }
                
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
            
            // Bookmarks section
            if (bookmarks.isEmpty() && folders.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillParentMaxSize()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No bookmarks yet\nAdd pages to view them here",
                            style = MaterialTheme.typography.bodyLarge,
                            color = ApexTextSecondary,
                            align = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            } else {
                items(bookmarks, key = { it.id }) { bookmark ->
                    BookmarkItem(
                        bookmark = bookmark,
                        onClick = { 
                            onBookmarkSelected(bookmark)
                            onBookmarkClick(bookmark.url)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun FolderItem(
    folder: BookmarkFolder,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Folder,
            contentDescription = null,
            tint = ApexAccent,
            modifier = Modifier.size(24.dp)
        )
        
        Text(
            text = folder.name,
            style = MaterialTheme.typography.bodyLarge,
            color = ApexTextPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun BookmarkItem(
    bookmark: Bookmark,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Bookmark,
            contentDescription = null,
            tint = ApexTextSecondary,
            modifier = Modifier.size(20.dp)
        )
        
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = bookmark.title ?: bookmark.url,
                style = MaterialTheme.typography.bodyMedium,
                color = ApexTextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            
            Text(
                text = bookmark.url
                    .replace("https://", "")
                    .replace("http://", "")
                    .trimEnd('/'),
                style = MaterialTheme.typography.bodySmall,
                color = ApexTextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
