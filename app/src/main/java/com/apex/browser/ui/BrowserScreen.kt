package com.apex.browser.ui

import android.annotation.SuppressLint
import android.webkit.WebView
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboard
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.apex.browser.ui.screens.BrowserMenu
import com.apex.engine.BrowserEngine
import com.apex.ui.theme.ApexAccent
import com.apex.ui.theme.ApexBlack
import com.apex.ui.theme.ApexDarkGray
import com.apex.ui.theme.ApexSurface
import com.apex.ui.theme.ApexTextPrimary
import com.apex.ui.theme.ApexTextSecondary
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BrowserViewModel @Inject constructor(
    private val browserEngine: BrowserEngine
) : ViewModel() {
    private val _uiState = MutableStateFlow(BrowserUiState())
    val uiState: StateFlow<BrowserUiState> = _uiState
    
    private var webView: WebView? = null
    
    fun loadUrl(url: String) {
        val formattedUrl = if (url.startsWith("http://") || url.startsWith("https://")) {
            url
        } else if (url.contains(".") && !url.contains(" ")) {
            "https://$url"
        } else {
            "https://www.google.com/search?q=${url.encodeToByteArray().decodeToString()}"
        }
        
        browserEngine.loadUrl(formattedUrl)
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                currentUrl = formattedUrl,
                isLoading = true,
                urlInput = formattedUrl
            )
        }
    }
    
    fun goBack() {
        if (browserEngine.canGoBack()) {
            browserEngine.goBack()
            updateNavigationState()
        }
    }
    
    fun goForward() {
        if (browserEngine.canGoForward()) {
            browserEngine.goForward()
            updateNavigationState()
        }
    }
    
    fun reload() {
        browserEngine.reload()
    }
    
    fun setWebView(webView: WebView) {
        this.webView = webView
    }
    
    fun updateLoading(progress: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                loadingProgress = progress,
                isLoading = progress < 100
            )
        }
    }
    
    fun updateUrl(url: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(urlInput = url)
        }
    }
    
    fun clearUrlInput() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(urlInput = "")
        }
    }
    
    fun navigateTo(url: String) {
        loadUrl(url)
    }
    
    fun toggleBookmark() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isBookmarked = !_uiState.value.isBookmarked
            )
        }
    }
    
    fun toggleAdBlock() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isAdBlockEnabled = !_uiState.value.isAdBlockEnabled
            )
        }
    }
    
    private fun updateNavigationState() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                canGoBack = browserEngine.canGoBack(),
                canGoForward = browserEngine.canGoForward()
            )
        }
    }
    
    override fun onCleared() {
        super.onCleared()
        browserEngine.destroy()
    }
}

data class BrowserUiState(
    val currentUrl: String = "",
    val urlInput: String = "",
    val loadingProgress: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null,
    val canGoBack: Boolean = false,
    val canGoForward: Boolean = false,
    val isBookmarked: Boolean = false,
    val isAdBlockEnabled: Boolean = true,
    val isReaderModeAvailable: Boolean = false
)

@OptIn(ExperimentalComposeUiApi::class)
@SuppressLint("SetJavaScriptEnabled", "UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun BrowserScreen(
    viewModel: BrowserViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
    onNavigateToTabs: () -> Unit = {},
    onNavigateToBookmarks: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {},
    onNavigateToHistory: () -> Unit = {},
    onOpenAiChat: () -> Unit = {},
    onNavigateToReaderMode: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val keyboard = LocalSoftwareKeyboard.current
    val focusRequester = remember { FocusRequester() }
    
    Box(modifier = modifier.fillMaxSize().background(ApexBlack)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top Bar - URL Input and Controls
            Surface(
                color = ApexDarkGray,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    // URL Bar Row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Back button
                        IconButton(
                            onClick = { viewModel.goBack() },
                            enabled = uiState.canGoBack,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                tint = if (uiState.canGoBack) ApexTextPrimary else ApexTextSecondary
                            )
                        }
                        
                        // Forward button
                        IconButton(
                            onClick = { viewModel.goForward() },
                            enabled = uiState.canGoForward,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ArrowForward,
                                contentDescription = "Forward",
                                tint = if (uiState.canGoForward) ApexTextPrimary else ApexTextSecondary
                            )
                        }
                        
                        // URL Input Field
                        OutlinedTextField(
                            value = uiState.urlInput,
                            onValueChange = { viewModel.updateUrl(it) },
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp)
                                .focusRequester(focusRequester),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = ApexAccent,
                                unfocusedBorderColor = Color.Transparent,
                                focusedTextColor = ApexTextPrimary,
                                unfocusedTextColor = ApexTextPrimary,
                                cursorColor = ApexAccent,
                                focusedContainerColor = ApexSurface,
                                unfocusedContainerColor = ApexSurface
                            ),
                            shape = RoundedCornerShape(8.dp),
                            singleLine = true,
                            textStyle = LocalTextStyle.current.copy(
                                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                            ),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Uri,
                                imeAction = ImeAction.Go
                            ),
                            keyboardActions = KeyboardActions(
                                onGo = {
                                    keyboard?.hide()
                                    viewModel.navigateTo(uiState.urlInput)
                                }
                            ),
                            placeholder = {
                                Text(
                                    text = "Search or enter address",
                                    color = ApexTextSecondary,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = null,
                                    tint = ApexTextSecondary,
                                    modifier = Modifier.size(18.dp)
                                )
                            },
                            trailingIcon = {
                                if (uiState.urlInput.isNotEmpty()) {
                                    IconButton(
                                        onClick = { viewModel.clearUrlInput() },
                                        modifier = Modifier.size(24.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Clear",
                                            tint = ApexTextSecondary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        )
                        
                        // Reload button
                        IconButton(
                            onClick = { viewModel.reload() },
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Reload",
                                tint = ApexTextPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        
                        // Tabs button
                        IconButton(
                            onClick = onNavigateToTabs,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ContentCopy,
                                contentDescription = "Tabs",
                                tint = ApexTextPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        
                        // Menu button
                        var showMenu by remember { mutableStateOf(false) }
                        IconButton(
                            onClick = { showMenu = true },
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "Menu",
                                tint = ApexTextPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        
                        if (showMenu) {
                            BrowserMenu(
                                isBookmarked = uiState.isBookmarked,
                                isAdBlockEnabled = uiState.isAdBlockEnabled,
                                isReaderModeAvailable = uiState.isReaderModeAvailable,
                                onBookmarkToggle = { viewModel.toggleBookmark() },
                                onAddToHomeScreen = { /* TODO: Add to home screen */ },
                                onShare = { /* TODO: Share URL */ },
                                onFindInPage = { /* TODO: Find in page */ },
                                onReaderModeToggle = { onNavigateToReaderMode() },
                                onAdBlockToggle = { viewModel.toggleAdBlock() },
                                onDesktopSiteToggle = { /* TODO: Toggle desktop site */ },
                                onNavigateToHistory = onNavigateToHistory,
                                onNavigateToDownloads = { /* TODO: Navigate to downloads */ },
                                onNavigateToSettings = onNavigateToSettings,
                                onDismiss = { showMenu = false }
                            )
                        }
                    }
                    
                    // Loading indicator
                    if (uiState.isLoading) {
                        LinearProgressIndicator(
                            progress = uiState.loadingProgress / 100f,
                            modifier = Modifier.fillMaxWidth(),
                            color = ApexAccent,
                            trackColor = ApexDarkGray
                        )
                    }
                }
            }
            
            // WebView
            AndroidView(
                factory = { context ->
                    WebView(context).apply {
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        settings.loadWithOverviewMode = true
                        settings.useWideViewPort = true
                        settings.builtInZoomControls = true
                        settings.displayZoomControls = false
                        webViewClient = WebViewClient()
                        
                        webChromeClient = object : android.webkit.WebChromeClient() {
                            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                                viewModel.updateLoading(newProgress)
                            }
                            
                            override fun onReceivedTitle(view: WebView?, title: String?) {
                                // Update title in tab manager
                            }
                            
                            override fun onReceivedIcon(view: WebView?, icon: android.graphics.Bitmap?) {
                                // Update favicon
                            }
                        }
                        
                        viewModel.setWebView(this)
                    }
                },
                modifier = Modifier.weight(1f)
            )
        }
        
        // Error state
        uiState.error?.let { error ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(ApexBlack),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = error,
                    color = ApexTextSecondary
                )
            }
        }
        
        // AI Chat FAB
        FloatingActionButton(
            onClick = onOpenAiChat,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = ApexAccent,
            contentColor = ApexBlack
        ) {
            Icon(
                imageVector = Icons.Default.AutoAwesome,
                contentDescription = "AI Chat",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
