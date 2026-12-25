import com.example.playlistmaker.data.DatabaseMock
import com.example.playlistmaker.data.repository.*
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.first
fun main()=runBlocking {
 val db=DatabaseMock();val tracks=TracksRepositoryImpl(db);val playlists=PlaylistsRepositoryImpl(db);val history=SearchHistoryRepositoryImpl(db)
 check(tracks.searchTracks("beatles").size==8)
 val t=tracks.searchTracks("girl").single();check(t.trackTime=="02:18")
 check(tracks.searchTracks("missing").isEmpty())
 playlists.addNewPlaylist("Test", "Description");val p=playlists.getAllPlaylists().first().last();check(p.name=="Test")
 tracks.addTrackToPlaylist(t.id,p.id);tracks.addTrackToPlaylist(t.id,p.id);check(playlists.getPlaylist(p.id).first()!!.tracks.size==1)
 check(tracks.getTrackByNameAndArtist(t).first()!!.playlistId==p.id)
 tracks.updateTrackFavoriteStatus(t,true);check(tracks.getFavoriteTracks().first().single().id==t.id)
 tracks.updateTrackFavoriteStatus(t,false);check(tracks.getFavoriteTracks().first().isEmpty())
 history.addToHistory("Girl");history.addToHistory("girl");check(history.getHistory().first().count{it.equals("girl",true)}==1)
 history.clearHistory();check(history.getHistory().first().isEmpty())
 playlists.deletePlaylistById(p.id);check(playlists.getPlaylist(p.id).first()==null);check(tracks.getTrackByNameAndArtist(t).first()!!.playlistId==null)
 println("PASS: search, duration, empty result, playlist creation, deduplication, playlistId, favorite on/off, history, deletion")
}
