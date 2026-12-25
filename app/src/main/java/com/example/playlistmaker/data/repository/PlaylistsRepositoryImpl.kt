package com.example.playlistmaker.data.repository
import com.example.playlistmaker.data.db.*
import com.example.playlistmaker.domain.api.PlaylistsRepository
import kotlinx.coroutines.flow.map
class PlaylistsRepositoryImpl(database:AppDatabase):PlaylistsRepository {
 private val dao=database.playlistDao()
 override fun getPlaylist(id:Long)=dao.observe(id).map{it?.toDomain()}
 override fun getAllPlaylists()=dao.all().map{list->list.map{it.toDomain()}}
 override suspend fun addNewPlaylist(name:String,description:String,coverImageUri:String?){dao.insertPlaylist(PlaylistEntity(name=name,description=description,coverImageUri=coverImageUri))}
 override suspend fun deletePlaylistById(id:Long)=dao.delete(id)
}
