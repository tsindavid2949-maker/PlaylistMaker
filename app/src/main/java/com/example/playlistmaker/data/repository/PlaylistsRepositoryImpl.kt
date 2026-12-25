package com.example.playlistmaker.data.repository
import com.example.playlistmaker.data.DatabaseMock
import com.example.playlistmaker.domain.api.PlaylistsRepository
class PlaylistsRepositoryImpl(private val database:DatabaseMock):PlaylistsRepository {
 override fun getPlaylist(id:Long)=database.getPlaylist(id)
 override fun getAllPlaylists()=database.getAllPlaylists()
 override suspend fun addNewPlaylist(name:String,description:String,coverImageUri:String?)=database.addNewPlaylist(name,description,coverImageUri)
 override suspend fun deletePlaylistById(id:Long)=database.deletePlaylistById(id)
}
