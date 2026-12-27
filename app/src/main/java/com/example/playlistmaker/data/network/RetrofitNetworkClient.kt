package com.example.playlistmaker.data.network
import com.example.playlistmaker.domain.api.NetworkClient
class RetrofitNetworkClient(private val api:ItunesApi):NetworkClient {
 override suspend fun search(expression:String) = (api.search(expression).results ?: throw java.io.IOException("Missing results")).mapNotNull{it?.toTrack()}.distinctBy{it.id}
}
