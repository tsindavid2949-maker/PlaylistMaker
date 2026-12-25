package com.example.playlistmaker.data.repository
import com.example.playlistmaker.data.db.*
import androidx.room.withTransaction
import com.example.playlistmaker.domain.api.PlaylistsRepository
import kotlinx.coroutines.flow.map
class PlaylistsRepositoryImpl(private val database:AppDatabase):PlaylistsRepository {
 private val dao=database.playlistDao()
 override fun getPlaylist(id:Long)=dao.observe(id).map{it?.toDomain()}
 override fun getAllPlaylists()=dao.all().map{list->list.map{it.toDomain()}}
 override suspend fun addNewPlaylist(name:String,description:String,coverImageUri:String?){dao.insertPlaylist(PlaylistEntity(name=name,description=description,coverImageUri=coverImageUri))}
 override suspend fun mergePlaylists(sourceId:Long,targetId:Long) {
  require(sourceId != targetId)
  database.withTransaction {
   checkNotNull(dao.find(sourceId)); checkNotNull(dao.find(targetId))
   database.playlistTrackDao().copyLinks(sourceId,targetId)
   dao.delete(sourceId)
  }
 }
 override suspend fun deletePlaylistById(id:Long)=dao.delete(id)
}
