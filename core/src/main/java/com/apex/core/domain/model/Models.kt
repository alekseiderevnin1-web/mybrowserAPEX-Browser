package com.apex.core.domain.model

data class Tab(
    val id: String,
    val url: String,
    val title: String?,
    val faviconUrl: String?,
    val createdAt: Long,
    val lastAccessedAt: Long,
    val groupId: String? = null,
    val isIncognito: Boolean = false
)

data class TabGroup(
    val id: String,
    val name: String,
    val color: Int,
    val createdAt: Long
)

data class Bookmark(
    val id: String,
    val url: String,
    val title: String?,
    val faviconUrl: String?,
    val folderId: String?,
    val createdAt: Long,
    val updatedAt: Long
)

data class BookmarkFolder(
    val id: String,
    val name: String,
    val parentId: String?,
    val createdAt: Long
)

data class HistoryEntry(
    val id: String,
    val url: String,
    val title: String?,
    val faviconUrl: String?,
    val visitedAt: Long,
    val visitCount: Int
) {
    val timestamp: Long get() = visitedAt
}

data class CookiePolicy(
    val mode: CookieMode,
    val blockedDomains: List<String> = emptyList(),
    val allowedDomains: List<String> = emptyList()
)

enum class CookieMode {
    STANDARD,
    STRICT,
    INCOGNITO,
    CUSTOM
}

data class ReaderModeSettings(
    val isEnabled: Boolean = true,
    val fontSize: Float = 16f,
    val fontFamily: String = "Inter",
    val lineSpacing: Float = 1.4f,
    val theme: ReaderTheme = ReaderTheme.DARK
)

enum class ReaderTheme {
    LIGHT,
    DARK,
    SEPIA
}

data class AiChatMessage(
    val id: String,
    val content: String,
    val role: MessageRole,
    val timestamp: Long,
    val isInProgress: Boolean = false
)

enum class MessageRole {
    USER,
    ASSISTANT,
    SYSTEM
}

data class AiSettings(
    val isEnabled: Boolean = false,
    val accessToken: String? = null,
    val refreshToken: String? = null,
    val tokenExpiry: Long? = null,
    val chatHistory: List<AiChatMessage> = emptyList()
)
