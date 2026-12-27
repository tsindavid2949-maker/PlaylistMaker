package com.example.playlistmaker.domain.api
import com.example.playlistmaker.domain.model.Track
import kotlinx.coroutines.flow.Flow
interface TracksRepository {
 suspend fun searchTracks(expression:String):List<Track>
 suspend fun searchTracksContains(expression:String)=searchTracks(expression)
 fun getTrackByNameAndArtist(track:Track):Flow<Track?>
 fun getFavoriteTracks():Flow<List<Track>>
 suspend fun addTrackToPlaylist(trackId:Long,playlistId:Long)
 suspend fun removeTrackFromPlaylist(trackId:Long,playlistId:Long)
 suspend fun updateTrackFavoriteStatus(track:Track,isFavorite:Boolean)
}
