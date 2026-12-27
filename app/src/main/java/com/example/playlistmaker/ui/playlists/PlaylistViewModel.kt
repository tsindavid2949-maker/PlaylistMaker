package com.example.playlistmaker.ui.playlists
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.domain.api.PlaylistsRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
class PlaylistViewModel(private val repository:PlaylistsRepository, private val playlistId:Long):ViewModel(){
 val playlist=repository.getPlaylist(playlistId)
 fun delete(onResult:(Boolean)->Unit){viewModelScope.launch{try{repository.deletePlaylistById(playlistId);onResult(true)}catch(e:CancellationException){throw e}catch(e:Exception){onResult(false)}}}
}
