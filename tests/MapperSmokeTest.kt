import com.example.playlistmaker.data.network.*
fun main(){check(ItunesTrack().toTrack()==null);check(ItunesTrack(1).toTrack()!!.trackTime=="--:--");check(ItunesTrack(2,trackTimeMillis=125000).toTrack()!!.trackTime=="02:05");check(ItunesTrack(3,trackTimeMillis=-1).toTrack()!!.trackTime=="00:00");check(ItunesTrack(4).toTrack()!!.image.isEmpty());println("5 mapper checks passed")}
