package com.example.playlistmaker.data.di
import com.example.playlistmaker.domain.api.TracksRepository
import com.example.playlistmaker.data.Storage
import com.example.playlistmaker.data.repository.TracksRepositoryImpl

import org.koin.dsl.module

val repositoryModule = module {
    single { Storage() }
    factory<TracksRepository> { TracksRepositoryImpl(get()) }
}
