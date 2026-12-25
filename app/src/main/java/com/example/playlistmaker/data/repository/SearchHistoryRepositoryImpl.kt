package com.example.playlistmaker.data.repository
import com.example.playlistmaker.data.DatabaseMock
import com.example.playlistmaker.domain.api.SearchHistoryRepository
class SearchHistoryRepositoryImpl(private val database:DatabaseMock):SearchHistoryRepository {
 override fun getHistory()=database.getHistory()
 override suspend fun addToHistory(word:String)=database.addToHistory(word)
 override suspend fun clearHistory()=database.clearHistory()
}
