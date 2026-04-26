package com.apex.browser.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.apex.browser.ui.BrowserScreen
import com.apex.browser.ui.components.TabSwitcherScreen
import com.apex.browser.ui.components.BookmarksScreen
import com.apex.ai.ui.AiChatScreen
import com.apex.browser.ui.screens.HistoryScreen
import com.apex.browser.ui.screens.SettingsScreen
import com.apex.browser.ui.screens.ReaderModeScreen

@Composable
fun ApexNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Browser.route
    ) {
        composable(Screen.Browser.route) {
            BrowserScreen(
                onNavigateToTabs = { navController.navigate(Screen.Tabs.route) },
                onNavigateToBookmarks = { navController.navigate(Screen.Bookmarks.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) },
                onNavigateToHistory = { navController.navigate(Screen.History.route) },
                onOpenAiChat = { navController.navigate(Screen.AiChat.route) },
                onNavigateToReaderMode = { navController.navigate(Screen.ReaderMode.route) }
            )
        }
        
        composable(Screen.Tabs.route) {
            TabSwitcherScreen(
                onTabSelected = { navController.popBackStack() },
                onNewTab = { navController.popBackStack() },
                onCloseTab = { },
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Bookmarks.route) {
            BookmarksScreen(
                onBookmarkClick = { url -> /* Load URL */ },
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.History.route) {
            HistoryScreen(
                historyList = emptyList(), // TODO: Connect to ViewModel
                onHistoryEntryClick = { url -> /* Load URL */ },
                onClearHistory = { /* TODO: Clear history */ },
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Settings.route) {
            SettingsScreen(
                isAdBlockEnabled = true, // TODO: Connect to ViewModel
                isDarkModeEnabled = true,
                isJavaScriptEnabled = true,
                onAdBlockToggle = { /* TODO: Toggle ad block */ },
                onDarkModeToggle = { /* TODO: Toggle dark mode */ },
                onJavaScriptToggle = { /* TODO: Toggle JavaScript */ },
                onClearHistory = { /* TODO: Clear history */ },
                onClearCache = { /* TODO: Clear cache */ },
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.AiChat.route) {
            AiChatScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.ReaderMode.route) {
            ReaderModeScreen(
                title = "Article Title", // TODO: Connect to ViewModel
                content = "Article content...", // TODO: Connect to ViewModel
                fontSize = 18f,
                onFontSizeIncrease = { /* TODO: Increase font size */ },
                onFontSizeDecrease = { /* TODO: Decrease font size */ },
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
