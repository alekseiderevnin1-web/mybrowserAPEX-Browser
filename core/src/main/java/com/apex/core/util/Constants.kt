package com.apex.core.util

object Constants {
    const val DEEPSEEK_OAUTH_CLIENT_ID = "your_client_id" // Replace with actual client ID
    const val DEEPSEEK_OAUTH_REDIRECT_URI = "com.apex.browser://oauth/callback"
    const val DEEPSEEK_API_BASE_URL = "https://api.deepseek.com/"
    
    const val DEFAULT_SEARCH_ENGINE = "https://www.google.com/search?q="
    const val DEFAULT_HOME_PAGE = "about:blank"
    
    const val DATABASE_NAME = "apex_browser_db"
    const val DATASTORE_NAME = "apex_settings"
    const val ENCRYPTED_PREFS_NAME = "apex_encrypted_prefs"
    
    object Commands {
        const val TRANSLATE = "/tr"
        const val SAVE = "/save"
        const val HELP = "/help"
        const val SUMMARIZE = "/sum"
        const val EXPLAIN = "/explain"
        const val CODE = "/code"
    }
    
    object ReaderMode {
        const val ENABLED_BY_DEFAULT = true
        const val DEFAULT_FONT_SIZE = 16f
        const val DEFAULT_LINE_SPACING = 1.4f
    }
    
    object Privacy {
        const val DEFAULT_COOKIE_MODE = "STANDARD"
        const val AUTO_CLEAR_ON_EXIT = false
    }
}
