package com.example.playlistmaker.data.di
import com.example.playlistmaker.data.db.AppDatabase
import com.example.playlistmaker.data.preferences.SearchHistoryPreferences
import androidx.room.Room
import androidx.datastore.preferences.preferencesDataStore
import android.content.Context
import org.koin.android.ext.koin.androidContext
import com.example.playlistmaker.data.repository.*
import com.example.playlistmaker.domain.api.*
import org.koin.dsl.module
private val Context.historyStore by preferencesDataStore(name="search_history")
val repositoryModule=module {
 single { Room.databaseBuilder(androidContext(),AppDatabase::class.java,"playlist_maker.db").build() }
 single { SearchHistoryPreferences(androidContext().historyStore) }
 single<com.example.playlistmaker.data.network.ItunesApi> {
  retrofit2.Retrofit.Builder().baseUrl("https://itunes.apple.com/")
   .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).build()
   .create(com.example.playlistmaker.data.network.ItunesApi::class.java)
 }
 factory<NetworkClient>{com.example.playlistmaker.data.network.RetrofitNetworkClient(get())}
 factory<TracksRepository>{TracksRepositoryImpl(get(),get())}
 factory<PlaylistsRepository>{PlaylistsRepositoryImpl(get())}
 factory<SearchHistoryRepository>{SearchHistoryRepositoryImpl(get())}
}
