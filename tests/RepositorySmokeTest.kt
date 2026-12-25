import com.example.playlistmaker.data.Storage
import com.example.playlistmaker.data.repository.TracksRepositoryImpl
import kotlinx.coroutines.*
fun main() = runBlocking {
 val r = TracksRepositoryImpl(Storage())
 coroutineScope {
 listOf("Beatles" to 8, "girl" to 1, "Metallica" to 0, "Yesterday" to 1).map { (q,n) -> async { val result=r.searchTracksContains(q); check(result.size==n); check(result.all { it.trackTime.matches(Regex("[0-9]{2}:[0-9]{2}")) }); println("PASS $q: ${result.size}") } }.awaitAll()
 }
 check(r.searchTracksContains("Girl").single().trackTime=="02:18")
 val job=launch { r.searchTracksContains("Beatles"); error("not cancelled") }; delay(50); job.cancelAndJoin(); check(job.isCancelled); println("PASS cancellation and duration")
}
