package com.example.playlistmaker
import com.example.playlistmaker.ui.search.SearchViewModel

import android.app.Application
import com.example.playlistmaker.data.di.repositoryModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)
            val viewModelModule = module {
                viewModel { params -> com.example.playlistmaker.ui.playlists.PlaylistViewModel(get(), params.get<Long>()) }
                viewModel { SearchViewModel(get(), get()) }
                viewModel { com.example.playlistmaker.ui.playlists.PlaylistsViewModel(get(), get()) }
            }
            modules(repositoryModule, viewModelModule)
        }
    }
}
