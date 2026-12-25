package com.example.playlistmaker.data.repository
import com.example.playlistmaker.data.DatabaseMock
import com.example.playlistmaker.domain.api.TracksRepository
import com.example.playlistmaker.domain.model.Track
class TracksRepositoryImpl(private val database:DatabaseMock):TracksRepository {
 override suspend fun searchTracks(expression:String)=database.searchTracks(expression)
 override fun getTrackByNameAndArtist(track:Track)=database.getTrackByNameAndArtist(track)
 override fun getFavoriteTracks()=database.getFavoriteTracks()
 override suspend fun addTrackToPlaylist(trackId:Long,playlistId:Long)=database.addTrackToPlaylist(trackId,playlistId)
 override suspend fun removeTrackFromPlaylist(trackId:Long,playlistId:Long)=database.removeTrackFromPlaylist(trackId,playlistId)
 override suspend fun updateTrackFavoriteStatus(track:Track,isFavorite:Boolean)=database.updateFavoriteStatus(track.id,isFavorite)
}
