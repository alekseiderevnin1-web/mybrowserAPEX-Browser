package com.apex.core.domain.usecase

import com.apex.data.repository.TabRepository
import com.apex.core.domain.model.Tab
import kotlinx.coroutines.flow.Flow

class GetTabsUseCase(private val repository: TabRepository) {
    operator fun invoke(): Flow<List<Tab>> = repository.allTabs
}

class CreateTabUseCase(private val repository: TabRepository) {
    suspend operator fun invoke(
        url: String,
        title: String? = null,
        faviconUrl: String? = null,
        groupId: String? = null,
        isIncognito: Boolean = false
    ): Tab {
        return repository.createTab(url, title, faviconUrl, groupId, isIncognito)
    }
}

class CloseTabUseCase(private val repository: TabRepository) {
    suspend operator fun invoke(tabId: String) {
        repository.closeTab(tabId)
    }
}

class UpdateTabUseCase(private val repository: TabRepository) {
    suspend operator fun invoke(tab: Tab) {
        repository.updateTab(tab)
    }
}

class GetActiveTabUseCase(private val repository: TabRepository) {
    suspend operator fun invoke(tabId: String): Tab? {
        return repository.getTabById(tabId)
    }
}
