package com.example.playlistmaker.ui.playlists
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.domain.api.*
import com.example.playlistmaker.domain.model.Track
import kotlinx.coroutines.*
class PlaylistsViewModel(private val playlistsRepository:PlaylistsRepository,private val tracksRepository:TracksRepository):ViewModel(){
 val playlists=playlistsRepository.getAllPlaylists()
 val favoriteList=tracksRepository.getFavoriteTracks()
 fun playlist(id:Long)=playlistsRepository.getPlaylist(id)
 fun track(track:Track)=tracksRepository.getTrackByNameAndArtist(track)
 fun createNewPlaylist(name:String,description:String,onSaved:()->Unit){viewModelScope.launch{withContext(Dispatchers.IO){playlistsRepository.addNewPlaylist(name.trim(),description.trim())};onSaved()}}
 fun addTrackToPlaylist(trackId:Long,playlistId:Long){viewModelScope.launch{tracksRepository.addTrackToPlaylist(trackId,playlistId)}}
 fun toggleFavorite(track:Track){viewModelScope.launch{tracksRepository.updateTrackFavoriteStatus(track,!track.favorite)}}
}
