package com.example.playlistmaker.domain.api
import com.example.playlistmaker.domain.model.Playlist
import kotlinx.coroutines.flow.Flow
interface PlaylistsRepository {
 fun getPlaylist(id:Long):Flow<Playlist?>
 fun getAllPlaylists():Flow<List<Playlist>>
 suspend fun addNewPlaylist(name:String,description:String,coverImageUri:String?=null)
 suspend fun mergePlaylists(sourceId:Long,targetId:Long)
 suspend fun deletePlaylistById(id:Long)
}
