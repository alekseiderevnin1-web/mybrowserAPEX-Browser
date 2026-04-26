package com.apex.data.local

import androidx.room.*
import com.apex.core.domain.model.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "tabs")
data class TabEntity(
    @PrimaryKey val id: String,
    val url: String,
    val title: String?,
    val faviconUrl: String?,
    val createdAt: Long,
    val lastAccessedAt: Long,
    val groupId: String?,
    val isIncognito: Boolean = false
)

@Entity(tableName = "tab_groups")
data class TabGroupEntity(
    @PrimaryKey val id: String,
    val name: String,
    val color: Int,
    val createdAt: Long
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val id: String,
    val url: String,
    val title: String?,
    val faviconUrl: String?,
    val folderId: String?,
    val createdAt: Long,
    val updatedAt: Long
)

@Entity(tableName = "bookmark_folders")
data class BookmarkFolderEntity(
    @PrimaryKey val id: String,
    val name: String,
    val parentId: String?,
    val createdAt: Long
)

@Entity(tableName = "history")
data class HistoryEntryEntity(
    @PrimaryKey val id: String,
    val url: String,
    val title: String?,
    val faviconUrl: String?,
    val visitedAt: Long,
    val visitCount: Int
)

// Type Converters
class Converters {
    @TypeConverter
    fun fromCookieMode(value: CookieMode): String = value.name
    
    @TypeConverter
    fun toCookieMode(value: String): CookieMode = CookieMode.valueOf(value)
    
    @TypeConverter
    fun fromReaderTheme(value: ReaderTheme): String = value.name
    
    @TypeConverter
    fun toReaderTheme(value: String): ReaderTheme = ReaderTheme.valueOf(value)
    
    @TypeConverter
    fun fromMessageRole(value: MessageRole): String = value.name
    
    @TypeConverter
    fun toMessageRole(value: String): MessageRole = MessageRole.valueOf(value)
}

// DAOs
@Dao
interface TabDao {
    @Query("SELECT * FROM tabs ORDER BY lastAccessedAt DESC")
    fun getAllTabs(): Flow<List<TabEntity>>
    
    @Query("SELECT * FROM tabs WHERE id = :id")
    suspend fun getTabById(id: String): TabEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTab(tab: TabEntity)
    
    @Update
    suspend fun updateTab(tab: TabEntity)
    
    @Delete
    suspend fun deleteTab(tab: TabEntity)
    
    @Query("DELETE FROM tabs WHERE id = :id")
    suspend fun deleteTabById(id: String)
    
    @Query("UPDATE tabs SET lastAccessedAt = :timestamp WHERE id = :id")
    suspend fun updateLastAccessed(id: String, timestamp: Long)
}

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarks ORDER BY createdAt DESC")
    fun getAllBookmarks(): Flow<List<BookmarkEntity>>
    
    @Query("SELECT * FROM bookmarks WHERE folderId = :folderId ORDER BY createdAt DESC")
    fun getBookmarksByFolder(folderId: String?): Flow<List<BookmarkEntity>>
    
    @Query("SELECT * FROM bookmark_folders ORDER BY createdAt ASC")
    fun getAllFolders(): Flow<List<BookmarkFolderEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFolder(folder: BookmarkFolderEntity)
    
    @Update
    suspend fun updateBookmark(bookmark: BookmarkEntity)
    
    @Delete
    suspend fun deleteBookmark(bookmark: BookmarkEntity)
    
    @Query("SELECT * FROM bookmarks WHERE url = :url")
    suspend fun getBookmarkByUrl(url: String): BookmarkEntity?
}

@Dao
interface HistoryDao {
    @Query("SELECT * FROM history ORDER BY visitedAt DESC LIMIT :limit")
    fun getRecentHistory(limit: Int = 100): Flow<List<HistoryEntryEntity>>
    
    @Query("SELECT * FROM history WHERE url LIKE :query OR title LIKE :query ORDER BY visitedAt DESC LIMIT :limit")
    fun searchHistory(query: String, limit: Int = 50): Flow<List<HistoryEntryEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistoryEntry(entry: HistoryEntryEntity)
    
    @Query("UPDATE history SET visitCount = visitCount + 1 WHERE url = :url")
    suspend fun incrementVisitCount(url: String)
    
    @Query("DELETE FROM history WHERE visitedAt < :timestamp")
    suspend fun deleteHistoryBefore(timestamp: Long)
    
    @Query("DELETE FROM history")
    suspend fun deleteAllHistory()
}

@Database(
    entities = [
        TabEntity::class,
        TabGroupEntity::class,
        BookmarkEntity::class,
        BookmarkFolderEntity::class,
        HistoryEntryEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class ApexDatabase : RoomDatabase() {
    abstract fun tabDao(): TabDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun historyDao(): HistoryDao
}
