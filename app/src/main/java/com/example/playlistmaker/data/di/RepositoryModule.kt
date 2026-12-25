package com.example.playlistmaker.data.di
import com.example.playlistmaker.data.DatabaseMock
import com.example.playlistmaker.data.repository.*
import com.example.playlistmaker.domain.api.*
import org.koin.dsl.module
val repositoryModule=module {
 single { DatabaseMock() }
 single<com.example.playlistmaker.data.network.ItunesApi> {
  retrofit2.Retrofit.Builder().baseUrl("https://itunes.apple.com/")
   .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).build()
   .create(com.example.playlistmaker.data.network.ItunesApi::class.java)
 }
 factory<TracksRepository>{TracksRepositoryImpl(get(),get())}
 factory<PlaylistsRepository>{PlaylistsRepositoryImpl(get())}
 factory<SearchHistoryRepository>{SearchHistoryRepositoryImpl(get())}
}
