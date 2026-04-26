package com.apex.browser.di

import android.app.Application
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Room
import com.apex.core.util.Constants
import com.apex.data.local.ApexDatabase
import com.apex.data.repository.TabRepository
import com.apex.data.repository.BookmarkRepository
import com.apex.data.repository.HistoryRepository
import com.apex.core.domain.usecase.*
import com.apex.engine.BrowserEngine
import com.apex.engine.AdBlocker

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    private val Application.dataStore: DataStore<Preferences> by preferencesDataStore(name = Constants.DATASTORE_NAME)

    @Provides
    @Singleton
    fun provideDataStore(application: Application): DataStore<Preferences> {
        return application.dataStore
    }

    @Provides
    @Singleton
    fun provideDatabase(application: Application): ApexDatabase {
        return Room.databaseBuilder(
            application,
            ApexDatabase::class.java,
            Constants.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideTabDao(database: ApexDatabase) = database.tabDao()

    @Provides
    @Singleton
    fun provideBookmarkDao(database: ApexDatabase) = database.bookmarkDao()

    @Provides
    @Singleton
    fun provideHistoryDao(database: ApexDatabase) = database.historyDao()
    
    // Repositories
    @Provides
    @Singleton
    fun provideTabRepository(database: ApexDatabase): TabRepository {
        return TabRepository(database)
    }
    
    @Provides
    @Singleton
    fun provideBookmarkRepository(database: ApexDatabase): BookmarkRepository {
        return BookmarkRepository(database)
    }
    
    @Provides
    @Singleton
    fun provideHistoryRepository(database: ApexDatabase): HistoryRepository {
        return HistoryRepository(database)
    }
    
    // Use Cases - Tabs
    @Provides
    @Singleton
    fun provideGetTabsUseCase(repository: TabRepository): GetTabsUseCase {
        return GetTabsUseCase(repository)
    }
    
    @Provides
    @Singleton
    fun provideCreateTabUseCase(repository: TabRepository): CreateTabUseCase {
        return CreateTabUseCase(repository)
    }
    
    @Provides
    @Singleton
    fun provideCloseTabUseCase(repository: TabRepository): CloseTabUseCase {
        return CloseTabUseCase(repository)
    }
    
    @Provides
    @Singleton
    fun provideUpdateTabUseCase(repository: TabRepository): UpdateTabUseCase {
        return UpdateTabUseCase(repository)
    }
    
    // Use Cases - Bookmarks
    @Provides
    @Singleton
    fun provideGetBookmarksUseCase(repository: BookmarkRepository): GetBookmarksUseCase {
        return GetBookmarksUseCase(repository)
    }
    
    @Provides
    @Singleton
    fun provideAddBookmarkUseCase(repository: BookmarkRepository): AddBookmarkUseCase {
        return AddBookmarkUseCase(repository)
    }
    
    @Provides
    @Singleton
    fun provideDeleteBookmarkUseCase(repository: BookmarkRepository): DeleteBookmarkUseCase {
        return DeleteBookmarkUseCase(repository)
    }
    
    @Provides
    @Singleton
    fun provideIsBookmarkedUseCase(repository: BookmarkRepository): IsBookmarkedUseCase {
        return IsBookmarkedUseCase(repository)
    }
    
    // Use Cases - History
    @Provides
    @Singleton
    fun provideGetHistoryUseCase(repository: HistoryRepository): GetHistoryUseCase {
        return GetHistoryUseCase(repository)
    }
    
    @Provides
    @Singleton
    fun provideAddHistoryEntryUseCase(repository: HistoryRepository): AddHistoryEntryUseCase {
        return AddHistoryEntryUseCase(repository)
    }
    
    @Provides
    @Singleton
    fun provideClearHistoryUseCase(repository: HistoryRepository): ClearHistoryUseCase {
        return ClearHistoryUseCase(repository)
    }
    
    // Browser Engine
    @Provides
    @Singleton
    fun provideAdBlocker(): AdBlocker {
        return AdBlocker()
    }
    
    @Provides
    @Singleton
    fun provideBrowserEngine(application: Application, adBlocker: AdBlocker): BrowserEngine {
        return BrowserEngine(application, adBlocker)
    }
}
