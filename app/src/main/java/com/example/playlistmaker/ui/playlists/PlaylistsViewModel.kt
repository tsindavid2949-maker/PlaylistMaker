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
 fun createNewPlaylist(name:String,description:String,cover:String?,onResult:(Boolean)->Unit){viewModelScope.launch{try { withContext(Dispatchers.IO){playlistsRepository.addNewPlaylist(name.trim(),description.trim(),cover)};onResult(true) } catch(e:CancellationException){throw e} catch(e:Exception){onResult(false)}}}
 fun merge(source:Long,target:Long,onResult:(Boolean)->Unit){viewModelScope.launch{try{playlistsRepository.mergePlaylists(source,target);onResult(true)}catch(e:CancellationException){throw e}catch(e:Exception){onResult(false)}}}
 fun deletePlaylist(id:Long,onResult:(Boolean)->Unit){viewModelScope.launch{try{playlistsRepository.deletePlaylistById(id);onResult(true)}catch(e:CancellationException){throw e}catch(e:Exception){onResult(false)}}}
 fun toggleFavorite(track:Track,value:Boolean,onResult:(Boolean)->Unit={}){viewModelScope.launch{try{tracksRepository.updateTrackFavoriteStatus(track,value);onResult(true)}catch(e:CancellationException){throw e}catch(e:Exception){onResult(false)}}}
 fun addTrackToPlaylist(trackId:Long,playlistId:Long){viewModelScope.launch{tracksRepository.addTrackToPlaylist(trackId,playlistId)}}
 fun toggleFavorite(track:Track){viewModelScope.launch{tracksRepository.updateTrackFavoriteStatus(track,!track.favorite)}}
}
