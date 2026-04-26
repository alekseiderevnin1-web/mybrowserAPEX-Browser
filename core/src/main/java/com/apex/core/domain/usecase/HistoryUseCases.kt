package com.apex.core.domain.usecase

import com.apex.data.repository.HistoryRepository
import com.apex.core.domain.model.HistoryEntry
import kotlinx.coroutines.flow.Flow

class GetHistoryUseCase(private val repository: HistoryRepository) {
    operator fun invoke(): Flow<List<HistoryEntry>> = repository.recentHistory
}

class SearchHistoryUseCase(private val repository: HistoryRepository) {
    operator fun invoke(query: String, limit: Int = 50): Flow<List<HistoryEntry>> {
        return repository.searchHistory(query, limit)
    }
}

class AddHistoryEntryUseCase(private val repository: HistoryRepository) {
    suspend operator fun invoke(
        url: String,
        title: String? = null,
        faviconUrl: String? = null
    ) {
        repository.addHistoryEntry(url, title, faviconUrl)
    }
}

class ClearHistoryUseCase(private val repository: HistoryRepository) {
    suspend operator fun invoke() {
        repository.clearAllHistory()
    }
}

class DeleteOldHistoryUseCase(private val repository: HistoryRepository) {
    suspend operator fun invoke(timestamp: Long) {
        repository.deleteHistoryBefore(timestamp)
    }
}
