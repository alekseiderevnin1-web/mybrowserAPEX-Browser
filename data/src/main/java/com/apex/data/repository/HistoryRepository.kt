package com.apex.data.repository

import com.apex.core.domain.model.HistoryEntry
import com.apex.data.local.ApexDatabase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HistoryRepository(private val database: ApexDatabase) {
    
    private val historyDao = database.historyDao()
    
    val recentHistory: Flow<List<HistoryEntry>> = 
        historyDao.getRecentHistory(100).map { entities ->
            entities.map { it.toDomainModel() }
        }
    
    fun searchHistory(query: String, limit: Int = 50): Flow<List<HistoryEntry>> {
        return historyDao.searchHistory("%$query%", limit).map { entities ->
            entities.map { it.toDomainModel() }
        }
    }
    
    suspend fun addHistoryEntry(
        url: String,
        title: String? = null,
        faviconUrl: String? = null
    ) {
        // Check if entry exists and increment count, or create new
        val existingEntry = historyDao.getRecentHistory(1)
            .map { list -> list.find { it.url == url } }
        
        if (existingEntry != null) {
            historyDao.incrementVisitCount(url)
        } else {
            val entry = HistoryEntry(
                id = System.currentTimeMillis().toString(),
                url = url,
                title = title,
                faviconUrl = faviconUrl,
                visitedAt = System.currentTimeMillis(),
                visitCount = 1
            )
            historyDao.insertHistoryEntry(entry.toEntity())
        }
    }
    
    suspend fun deleteHistoryBefore(timestamp: Long) {
        historyDao.deleteHistoryBefore(timestamp)
    }
    
    suspend fun clearAllHistory() {
        historyDao.deleteAllHistory()
    }
}

// Extension functions for mapping
private fun com.apex.data.local.HistoryEntryEntity.toDomainModel(): HistoryEntry {
    return HistoryEntry(
        id = id,
        url = url,
        title = title,
        faviconUrl = faviconUrl,
        visitedAt = visitedAt,
        visitCount = visitCount
    )
}

private fun HistoryEntry.toEntity(): com.apex.data.local.HistoryEntryEntity {
    return com.apex.data.local.HistoryEntryEntity(
        id = id,
        url = url,
        title = title,
        faviconUrl = faviconUrl,
        visitedAt = visitedAt,
        visitCount = visitCount
    )
}
