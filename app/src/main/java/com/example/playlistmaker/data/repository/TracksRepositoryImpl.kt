package com.example.playlistmaker.data.repository
import androidx.room.withTransaction
import com.example.playlistmaker.data.db.*
import com.example.playlistmaker.data.network.*
import com.example.playlistmaker.domain.api.TracksRepository
import com.example.playlistmaker.domain.model.Track
import kotlinx.coroutines.flow.map
class TracksRepositoryImpl(private val database:AppDatabase,private val api:ItunesApi):TracksRepository {
 private val dao=database.trackDao()
 override suspend fun searchTracks(expression:String):List<Track>{
  if(expression.isBlank())return emptyList()
  val results=api.search(expression.trim()).results ?: throw java.io.IOException("Missing results")
  val tracks=results.mapNotNull{it?.toTrack()}.distinctBy{it.id}
  return database.withTransaction { tracks.map { t ->
   dao.insert(t.toEntity().copy(favorite=false))
   dao.updateMetadata(t.id,t.trackName,t.artistName,t.trackTime,t.image)
   checkNotNull(dao.find(t.id)).toDomain()
  } }
 }
 override fun getTrackByNameAndArtist(track:Track)=dao.observe(track.id).map{it?.toDomain()}
 override fun getFavoriteTracks()=dao.favorites().map{list->list.map{it.toDomain()}}
 override suspend fun addTrackToPlaylist(trackId:Long,playlistId:Long){database.playlistTrackDao().add(PlaylistTrackEntity(playlistId,trackId))}
 override suspend fun removeTrackFromPlaylist(trackId:Long,playlistId:Long)=database.playlistTrackDao().remove(trackId,playlistId)
 override suspend fun updateTrackFavoriteStatus(track:Track,isFavorite:Boolean){database.withTransaction{dao.insert(track.toEntity());dao.setFavorite(track.id,isFavorite)}}
}
