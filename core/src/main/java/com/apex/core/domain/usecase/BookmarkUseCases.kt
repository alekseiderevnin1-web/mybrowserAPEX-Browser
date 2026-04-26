package com.apex.core.domain.usecase

import com.apex.data.repository.BookmarkRepository
import com.apex.core.domain.model.Bookmark
import com.apex.core.domain.model.BookmarkFolder
import kotlinx.coroutines.flow.Flow

class GetBookmarksUseCase(private val repository: BookmarkRepository) {
    operator fun invoke(): Flow<List<Bookmark>> = repository.allBookmarks
}

class GetBookmarksByFolderUseCase(private val repository: BookmarkRepository) {
    operator fun invoke(folderId: String?): Flow<List<Bookmark>> {
        return repository.getBookmarksByFolder(folderId)
    }
}

class AddBookmarkUseCase(private val repository: BookmarkRepository) {
    suspend operator fun invoke(
        url: String,
        title: String? = null,
        faviconUrl: String? = null,
        folderId: String? = null
    ): Bookmark {
        return repository.addBookmark(url, title, faviconUrl, folderId)
    }
}

class DeleteBookmarkUseCase(private val repository: BookmarkRepository) {
    suspend operator fun invoke(bookmark: Bookmark) {
        repository.deleteBookmark(bookmark)
    }
}

class IsBookmarkedUseCase(private val repository: BookmarkRepository) {
    suspend operator fun invoke(url: String): Boolean {
        return repository.isBookmarked(url)
    }
}

class GetBookmarkFoldersUseCase(private val repository: BookmarkRepository) {
    operator fun invoke(): Flow<List<BookmarkFolder>> = repository.allFolders
}

class CreateBookmarkFolderUseCase(private val repository: BookmarkRepository) {
    suspend operator fun invoke(name: String, parentId: String? = null): BookmarkFolder {
        return repository.createFolder(name, parentId)
    }
}
