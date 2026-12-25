package com.example.playlistmaker.data.di
import com.example.playlistmaker.data.DatabaseMock
import com.example.playlistmaker.data.repository.*
import com.example.playlistmaker.domain.api.*
import org.koin.dsl.module
val repositoryModule=module {
 single { DatabaseMock() }
 factory<TracksRepository>{TracksRepositoryImpl(get())}
 factory<PlaylistsRepository>{PlaylistsRepositoryImpl(get())}
 factory<SearchHistoryRepository>{SearchHistoryRepositoryImpl(get())}
}
