package com.example.playlistmaker.data.network
import com.example.playlistmaker.domain.model.Track
import java.util.Locale
data class ItunesResponse(val results:List<ItunesTrack?>?=null)
data class ItunesTrack(val trackId:Long?=null,val trackName:String?=null,val artistName:String?=null,val trackTimeMillis:Long?=null,val artworkUrl100:String?=null)
fun ItunesTrack.toTrack():Track? {
 val id=trackId?.takeIf{it>0}?:return null
 val seconds=trackTimeMillis?.coerceAtLeast(0)?.div(1000)
 return Track(id,trackName.orEmpty(),artistName.orEmpty(),seconds?.let{String.format(Locale.ROOT,"%02d:%02d",it/60,it%60)}?:"--:--",artworkUrl100.orEmpty())
}
