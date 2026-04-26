package com.apex.data.repository

import com.apex.core.domain.model.*
import com.apex.data.local.ApexDatabase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TabRepository(private val database: ApexDatabase) {
    
    private val tabDao = database.tabDao()
    
    val allTabs: Flow<List<Tab>> = tabDao.getAllTabs().map { entities ->
        entities.map { it.toDomainModel() }
    }
    
    suspend fun getTabById(id: String): Tab? {
        return tabDao.getTabById(id)?.toDomainModel()
    }
    
    suspend fun createTab(
        url: String,
        title: String? = null,
        faviconUrl: String? = null,
        groupId: String? = null,
        isIncognito: Boolean = false
    ): Tab {
        val tab = Tab(
            id = System.currentTimeMillis().toString(),
            url = url,
            title = title,
            faviconUrl = faviconUrl,
            createdAt = System.currentTimeMillis(),
            lastAccessedAt = System.currentTimeMillis(),
            groupId = groupId,
            isIncognito = isIncognito
        )
        tabDao.insertTab(tab.toEntity())
        return tab
    }
    
    suspend fun updateTab(tab: Tab) {
        tabDao.updateTab(tab.toEntity())
    }
    
    suspend fun deleteTab(tabId: String) {
        tabDao.deleteTabById(tabId)
    }
    
    suspend fun closeTab(tabId: String) {
        tabDao.deleteTabById(tabId)
    }
    
    suspend fun updateLastAccessed(tabId: String) {
        tabDao.updateLastAccessed(tabId, System.currentTimeMillis())
    }
    
    suspend fun createGroup(name: String, color: Int): TabGroup {
        val group = TabGroup(
            id = System.currentTimeMillis().toString(),
            name = name,
            color = color,
            createdAt = System.currentTimeMillis()
        )
        // TODO: Add TabGroupDao and implement
        return group
    }
}

// Extension functions for mapping between Entity and Domain model
private fun TabEntity.toDomainModel(): Tab {
    return Tab(
        id = id,
        url = url,
        title = title,
        faviconUrl = faviconUrl,
        createdAt = createdAt,
        lastAccessedAt = lastAccessedAt,
        groupId = groupId,
        isIncognito = isIncognito
    )
}

private fun Tab.toEntity(): TabEntity {
    return TabEntity(
        id = id,
        url = url,
        title = title,
        faviconUrl = faviconUrl,
        createdAt = createdAt,
        lastAccessedAt = lastAccessedAt,
        groupId = groupId,
        isIncognito = isIncognito
    )
}
