package com.example.playlistmaker.data
import com.example.playlistmaker.domain.model.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.delay
class DatabaseMock {
 private val tracks = MutableStateFlow(Storage().tracksDto.map { val s=it.trackTimeMillis/1000; Track(it.id.toLong(),it.trackName,it.artistName,java.lang.String.format(java.util.Locale.ROOT,"%02d:%02d",s/60,s%60)) })
 private val playlists = MutableStateFlow(listOf(Playlist(1,"Best songs 2021","My favorite tracks"),Playlist(2,"Summer Party","Beach vibes")))
 private val refs = MutableStateFlow(setOf<Pair<Long,Long>>())
 private val history = MutableStateFlow(listOf("Rammstein","Queen","Bruno Mars"))
 private var nextId=3L
 @Synchronized fun cacheTracks(incoming:List<Track>):List<Track>{
  val old=tracks.value.associateBy{it.id}
  val merged=incoming.map{t->old[t.id]?.let{t.copy(favorite=it.favorite,playlistId=it.playlistId)}?:t}
  tracks.value=(old+merged.associateBy{it.id}).values.toList()
  return merged
 }
 fun getHistory(): StateFlow<List<String>> = history.asStateFlow()
 @Synchronized fun addToHistory(word:String) { if(word.isNotBlank()) history.value=(listOf(word)+history.value.filterNot{it.equals(word,true)}).take(10) }
 @Synchronized fun clearHistory(){history.value=emptyList()}
 fun getAllPlaylists(): Flow<List<Playlist>> = combine(playlists,tracks,refs){ ps,ts,rs -> ps.map { p -> p.copy(tracks=ts.filter { (p.id to it.id) in rs }) } }
 fun getPlaylist(id:Long)=getAllPlaylists().map{ps->ps.find{it.id==id}}
 @Synchronized fun addNewPlaylist(name:String,description:String,coverImageUri:String?=null){playlists.value=playlists.value+Playlist(nextId++,name,description,coverImageUri)}
 @Synchronized fun deletePlaylistById(id:Long){playlists.value=playlists.value.filterNot{it.id==id};refs.value=refs.value.filterNot{it.first==id}.toSet();tracks.value=tracks.value.map{if(it.playlistId==id)it.copy(playlistId=refs.value.firstOrNull{r->r.second==it.id}?.first)else it}}
 @Synchronized fun addTrackToPlaylist(trackId:Long,playlistId:Long){if(playlists.value.none{it.id==playlistId}||tracks.value.none{it.id==trackId})return;refs.value=refs.value+(playlistId to trackId);tracks.value=tracks.value.map{if(it.id==trackId)it.copy(playlistId=playlistId)else it}}
 @Synchronized fun removeTrackFromPlaylist(trackId:Long,playlistId:Long){refs.value=refs.value-(playlistId to trackId);tracks.value=tracks.value.map{if(it.id==trackId&&it.playlistId==playlistId)it.copy(playlistId=refs.value.firstOrNull{r->r.second==trackId}?.first)else it}}
 fun getTrackByNameAndArtist(track:Track)=tracks.map{ts->ts.find{it.id==track.id}}
 @Synchronized fun updateFavoriteStatus(id:Long,favorite:Boolean){tracks.value=tracks.value.map{if(it.id==id)it.copy(favorite=favorite)else it}}
 fun getFavoriteTracks()=tracks.map{ts->ts.filter{it.favorite}}
 suspend fun searchTracks(expression:String):List<Track>{delay(1000);return tracks.value.filter{it.trackName.contains(expression,true)||it.artistName.contains(expression,true)}}
}
