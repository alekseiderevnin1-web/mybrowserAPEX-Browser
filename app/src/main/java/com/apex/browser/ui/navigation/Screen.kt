package com.apex.browser.ui.navigation

sealed class Screen(val route: String) {
    object Browser : Screen("browser")
    object Tabs : Screen("tabs")
    object Bookmarks : Screen("bookmarks")
    object History : Screen("history")
    object Settings : Screen("settings")
    object AiChat : Screen("ai_chat")
    object ReaderMode : Screen("reader_mode")
}
