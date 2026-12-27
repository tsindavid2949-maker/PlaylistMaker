package com.example.playlistmaker.ui.playlists
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.*
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.playlistmaker.R
import com.example.playlistmaker.ui.ScreenLayout
import com.example.playlistmaker.domain.model.Playlist
import com.example.playlistmaker.domain.model.Track
import com.example.playlistmaker.ui.search.TrackListItem

@Composable fun PlaylistCover(uri:String?,modifier:Modifier=Modifier){
 val placeholder=painterResource(R.drawable.ic_music)
 AsyncImage(model=uri,contentDescription=stringResource(R.string.pm_cover),modifier=modifier,placeholder=placeholder,error=placeholder,fallback=placeholder,contentScale=ContentScale.Crop)
}
@OptIn(ExperimentalFoundationApi::class)
@Composable fun PlaylistListItem(playlist:Playlist,onLongClick:(()->Unit)?=null,onClick:()->Unit){
 Row(Modifier.fillMaxWidth().combinedClickable(onClick=onClick,onLongClick=onLongClick).padding(12.dp),verticalAlignment=Alignment.CenterVertically){
  PlaylistCover(playlist.coverImageUri,Modifier.size(48.dp));Spacer(Modifier.width(12.dp));Column{Text(playlist.name);Text(stringResource(R.string.pm_track_count,playlist.tracks.size),color=Color.Gray)}
 }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable fun PlaylistsScreen(vm:PlaylistsViewModel,add:()->Unit,open:(Long)->Unit,back:()->Unit){
 val playlists by vm.playlists.collectAsState(emptyList())
 var sourceId by rememberSaveable{mutableStateOf<Long?>(null)}
 var busy by remember{mutableStateOf(false)}
 var actionId by rememberSaveable{mutableStateOf<Long?>(null)}
 val context=LocalContext.current
 ScreenLayout(R.string.pm_playlists,back){Box(Modifier.fillMaxSize()){
  LazyColumn(contentPadding=PaddingValues(bottom=96.dp)){items(playlists,key={it.id}){p->PlaylistListItem(p,onLongClick={actionId=p.id}){open(p.id)};HorizontalDivider()}}
  FloatingActionButton(onClick=add,modifier=Modifier.align(Alignment.BottomEnd).padding(32.dp),shape=CircleShape,containerColor=Color.Gray,contentColor=Color.White){Text("+",style=MaterialTheme.typography.headlineMedium)}
 }}
 val action=playlists.firstOrNull{it.id==actionId}
 if(action!=null) AlertDialog(onDismissRequest={if(!busy)actionId=null},title={Text(action.name)},text={Text(stringResource(R.string.pm_playlist_actions))},confirmButton={TextButton(enabled=!busy,onClick={busy=true;vm.deletePlaylist(action.id){ok->busy=false;actionId=null;Toast.makeText(context,if(ok)R.string.pm_playlist_deleted else R.string.pm_operation_error,Toast.LENGTH_SHORT).show()}}){Text(stringResource(R.string.pm_delete_playlist))}},dismissButton={Row{TextButton(enabled=!busy,onClick={actionId=null;sourceId=action.id}){Text(stringResource(R.string.pm_merge_title))};TextButton(enabled=!busy,onClick={actionId=null}){Text(stringResource(R.string.pm_cancel))}}})
 val source=playlists.firstOrNull{it.id==sourceId}
 if(source!=null){ModalBottomSheet(onDismissRequest={if(!busy)sourceId=null}){
  Text(stringResource(R.string.pm_merge_title),Modifier.padding(16.dp),style=MaterialTheme.typography.titleLarge)
  val targets=playlists.filter{it.id!=source.id}
  if(targets.isEmpty())Text(stringResource(R.string.pm_merge_empty),Modifier.padding(16.dp))
  LazyColumn(Modifier.heightIn(max=400.dp)){items(targets,key={it.id}){target->PlaylistListItem(target){if(!busy){busy=true;vm.merge(source.id,target.id){ok->busy=false;sourceId=null;Toast.makeText(context,if(ok)context.getString(R.string.pm_merge_success,source.name,target.name) else context.getString(R.string.pm_operation_error),Toast.LENGTH_SHORT).show()}}}}}
  Spacer(Modifier.height(24.dp))
 }}
}
@Composable fun NewPlaylistScreen(vm:PlaylistsViewModel,back:()->Unit){
 var name by rememberSaveable{mutableStateOf("")};var description by rememberSaveable{mutableStateOf("")};var cover by rememberSaveable{mutableStateOf<String?>(null)};var saving by remember{mutableStateOf(false)}
 val context=LocalContext.current
 val picker=rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()){uri->if(uri!=null){try{context.contentResolver.takePersistableUriPermission(uri,Intent.FLAG_GRANT_READ_URI_PERMISSION);cover=uri.toString()}catch(e:SecurityException){Toast.makeText(context,R.string.pm_operation_error,Toast.LENGTH_SHORT).show()}}}
 ScreenLayout(R.string.pm_new_playlist,back){Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
  PlaylistCover(cover,Modifier.align(Alignment.CenterHorizontally).size(205.dp).clickable{picker.launch(arrayOf("image/*"))})
  TextButton(onClick={picker.launch(arrayOf("image/*"))}){Text(stringResource(R.string.pm_select_cover))}
  OutlinedTextField(name,{name=it},label={Text(stringResource(R.string.pm_playlist_name))},singleLine=true,modifier=Modifier.fillMaxWidth())
  OutlinedTextField(description,{description=it},label={Text(stringResource(R.string.pm_playlist_description))},modifier=Modifier.fillMaxWidth())
  Button(enabled=name.isNotBlank()&&!saving,onClick={saving=true;vm.createNewPlaylist(name,description,cover){ok->saving=false;if(ok)back() else Toast.makeText(context,R.string.pm_operation_error,Toast.LENGTH_SHORT).show()}}){Text(stringResource(R.string.pm_save))}
 }}
}
@Composable fun FavoritesScreen(vm:PlaylistsViewModel,open:(Track)->Unit,back:()->Unit){
 val tracks by vm.favoriteList.collectAsState(emptyList())
 val context=LocalContext.current
 ScreenLayout(R.string.pm_favorites,back){
  if(tracks.isEmpty()) Box(Modifier.fillMaxSize(),contentAlignment=Alignment.Center){
   Column(horizontalAlignment=Alignment.CenterHorizontally){
    Image(painterResource(R.drawable.pm_empty),null,Modifier.size(112.dp),colorFilter=androidx.compose.ui.graphics.ColorFilter.tint(Color.Gray))
    Spacer(Modifier.height(16.dp));Text(stringResource(R.string.pm_favorites_empty))
   }
  } else LazyColumn(Modifier.padding(horizontal=16.dp)){
   items(tracks,key={it.id}){track->TrackListItem(track,onLongClick={vm.toggleFavorite(track,false){ok->if(!ok)Toast.makeText(context,R.string.pm_operation_error,Toast.LENGTH_SHORT).show()}}){open(track)};HorizontalDivider(thickness=0.5.dp)}
  }
 }
}
