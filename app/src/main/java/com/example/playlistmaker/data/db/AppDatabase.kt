package com.example.playlistmaker.data.db
import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.example.playlistmaker.domain.model.*

@Entity(tableName="tracks")
data class TrackEntity(@PrimaryKey val id:Long,val trackName:String,val artistName:String,val trackTime:String,val image:String,val favorite:Boolean=false)
@Entity(tableName="playlists")
data class PlaylistEntity(@PrimaryKey(autoGenerate=true) val id:Long=0,val name:String,val description:String,val coverImageUri:String?=null)
@Entity(tableName="playlist_tracks",primaryKeys=["playlistId","trackId"],foreignKeys=[ForeignKey(entity=PlaylistEntity::class,parentColumns=["id"],childColumns=["playlistId"],onDelete=ForeignKey.CASCADE),ForeignKey(entity=TrackEntity::class,parentColumns=["id"],childColumns=["trackId"],onDelete=ForeignKey.CASCADE)],indices=[Index("trackId")])
data class PlaylistTrackEntity(val playlistId:Long,val trackId:Long)
data class PlaylistWithTracks(@Embedded val playlist:PlaylistEntity,@Relation(parentColumn="id",entityColumn="id",associateBy=Junction(PlaylistTrackEntity::class,parentColumn="playlistId",entityColumn="trackId")) val tracks:List<TrackEntity>)
fun TrackEntity.toDomain()=Track(id,trackName,artistName,trackTime,image,favorite)
fun Track.toEntity()=TrackEntity(id,trackName,artistName,trackTime,image,favorite)
fun PlaylistWithTracks.toDomain()=Playlist(playlist.id,playlist.name,playlist.description,playlist.coverImageUri,tracks.map{it.toDomain()})
@Dao interface TrackDao {
 @Insert(onConflict=OnConflictStrategy.IGNORE) suspend fun insert(track:TrackEntity):Long
 @Query("UPDATE tracks SET trackName=:name,artistName=:artist,trackTime=:time,image=:image WHERE id=:id") suspend fun updateMetadata(id:Long,name:String,artist:String,time:String,image:String)
 @Query("SELECT * FROM tracks WHERE id=:id") suspend fun find(id:Long):TrackEntity?
 @Query("SELECT * FROM tracks WHERE id=:id") fun observe(id:Long):Flow<TrackEntity?>
 @Query("SELECT * FROM tracks WHERE favorite=1 ORDER BY id") fun favorites():Flow<List<TrackEntity>>
 @Query("UPDATE tracks SET favorite=:favorite WHERE id=:id") suspend fun setFavorite(id:Long,favorite:Boolean)
}
@Dao interface PlaylistDao {
 @Query("SELECT * FROM playlists WHERE id=:id") suspend fun find(id:Long):PlaylistEntity?
 @Insert suspend fun insertPlaylist(playlist:PlaylistEntity):Long
 @Query("DELETE FROM playlists WHERE id=:id") suspend fun delete(id:Long)
 @Transaction @Query("SELECT * FROM playlists ORDER BY id") fun all():Flow<List<PlaylistWithTracks>>
 @Transaction @Query("SELECT * FROM playlists WHERE id=:id") fun observe(id:Long):Flow<PlaylistWithTracks?>
}
@Dao interface PlaylistTrackDao {
 @Query("INSERT OR IGNORE INTO playlist_tracks (playlistId,trackId) SELECT :targetId,trackId FROM playlist_tracks WHERE playlistId=:sourceId") suspend fun copyLinks(sourceId:Long,targetId:Long)
 @Insert(onConflict=OnConflictStrategy.IGNORE) suspend fun add(ref:PlaylistTrackEntity):Long
 @Query("DELETE FROM playlist_tracks WHERE trackId=:trackId AND playlistId=:playlistId") suspend fun remove(trackId:Long,playlistId:Long)
 @Query("SELECT tracks.* FROM tracks INNER JOIN playlist_tracks ON tracks.id=playlist_tracks.trackId WHERE playlist_tracks.playlistId=:playlistId") fun tracks(playlistId:Long):Flow<List<TrackEntity>>
}
@Database(entities=[TrackEntity::class,PlaylistEntity::class,PlaylistTrackEntity::class],version=1,exportSchema=false)
abstract class AppDatabase:RoomDatabase(){
 abstract fun trackDao():TrackDao
 abstract fun playlistDao():PlaylistDao
 abstract fun playlistTrackDao():PlaylistTrackDao
}
