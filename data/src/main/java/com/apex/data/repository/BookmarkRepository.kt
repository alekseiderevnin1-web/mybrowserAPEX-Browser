package com.apex.data.repository

import com.apex.core.domain.model.Bookmark
import com.apex.core.domain.model.BookmarkFolder
import com.apex.data.local.ApexDatabase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BookmarkRepository(private val database: ApexDatabase) {
    
    private val bookmarkDao = database.bookmarkDao()
    
    val allBookmarks: Flow<List<Bookmark>> = bookmarkDao.getAllBookmarks().map { entities ->
        entities.map { it.toDomainModel() }
    }
    
    fun getBookmarksByFolder(folderId: String?): Flow<List<Bookmark>> {
        return bookmarkDao.getBookmarksByFolder(folderId).map { entities ->
            entities.map { it.toDomainModel() }
        }
    }
    
    val allFolders: Flow<List<BookmarkFolder>> = bookmarkDao.getAllFolders().map { entities ->
        entities.map { it.toDomainModel() }
    }
    
    suspend fun addBookmark(
        url: String,
        title: String? = null,
        faviconUrl: String? = null,
        folderId: String? = null
    ): Bookmark {
        // Check if bookmark already exists
        val existing = bookmarkDao.getBookmarkByUrl(url)
        if (existing != null) {
            return existing.toDomainModel()
        }
        
        val bookmark = Bookmark(
            id = System.currentTimeMillis().toString(),
            url = url,
            title = title,
            faviconUrl = faviconUrl,
            folderId = folderId,
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis()
        )
        bookmarkDao.insertBookmark(bookmark.toEntity())
        return bookmark
    }
    
    suspend fun updateBookmark(bookmark: Bookmark) {
        bookmarkDao.updateBookmark(bookmark.toEntity())
    }
    
    suspend fun deleteBookmark(bookmark: Bookmark) {
        bookmarkDao.deleteBookmark(bookmark.toEntity())
    }
    
    suspend fun deleteBookmarkById(id: String) {
        val bookmark = bookmarkDao.getBookmarkByUrl("") // TODO: Better lookup
        // For now, use direct approach
    }
    
    suspend fun isBookmarked(url: String): Boolean {
        return bookmarkDao.getBookmarkByUrl(url) != null
    }
    
    suspend fun createFolder(name: String, parentId: String? = null): BookmarkFolder {
        val folder = BookmarkFolder(
            id = System.currentTimeMillis().toString(),
            name = name,
            parentId = parentId,
            createdAt = System.currentTimeMillis()
        )
        bookmarkDao.insertFolder(folder.toEntity())
        return folder
    }
}

// Extension functions for mapping
private fun com.apex.data.local.BookmarkEntity.toDomainModel(): Bookmark {
    return Bookmark(
        id = id,
        url = url,
        title = title,
        faviconUrl = faviconUrl,
        folderId = folderId,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

private fun Bookmark.toEntity(): com.apex.data.local.BookmarkEntity {
    return com.apex.data.local.BookmarkEntity(
        id = id,
        url = url,
        title = title,
        faviconUrl = faviconUrl,
        folderId = folderId,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

private fun com.apex.data.local.BookmarkFolderEntity.toDomainModel(): BookmarkFolder {
    return BookmarkFolder(
        id = id,
        name = name,
        parentId = parentId,
        createdAt = createdAt
    )
}

private fun BookmarkFolder.toEntity(): com.apex.data.local.BookmarkFolderEntity {
    return com.apex.data.local.BookmarkFolderEntity(
        id = id,
        name = name,
        parentId = parentId,
        createdAt = createdAt
    )
}
