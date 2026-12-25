package com.example.playlistmaker.data.network
import retrofit2.http.GET
import retrofit2.http.Query
interface ItunesApi {
 @GET("search") suspend fun search(@Query("term") term:String, @Query("entity") entity:String="song", @Query("limit") limit:Int=50): ItunesResponse
}
