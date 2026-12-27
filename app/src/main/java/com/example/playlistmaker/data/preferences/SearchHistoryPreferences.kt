package com.example.playlistmaker.data.preferences
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import kotlinx.coroutines.flow.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.IOException
class SearchHistoryPreferences(private val dataStore:DataStore<Preferences>){
 private val key=stringPreferencesKey("search_history")
 private val gson=Gson()
 private fun decode(raw:String?):List<String> = try { gson.fromJson<List<String>>(raw,object:TypeToken<List<String>>(){}.type).orEmpty().filterNotNull().take(10) } catch(e:com.google.gson.JsonParseException){emptyList()}
 val entries:Flow<List<String>> = dataStore.data.catch{if(it is IOException)emit(emptyPreferences())else throw it}.map{decode(it[key])}
 suspend fun getEntries():List<String> = entries.first()
 suspend fun addEntry(word:String){val value=word.trim();if(value.isBlank())return;dataStore.edit{p->p[key]=gson.toJson((listOf(value)+decode(p[key]).filterNot{it.equals(value,true)}).take(10))}}
 suspend fun clear(){dataStore.edit{it.remove(key)}}
}
