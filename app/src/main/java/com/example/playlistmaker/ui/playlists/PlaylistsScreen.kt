package com.example.playlistmaker.ui.playlists
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.*
import androidx.compose.ui.unit.dp
import com.example.playlistmaker.R
import com.example.playlistmaker.ui.ScreenLayout
import com.example.playlistmaker.domain.model.Playlist
@Composable fun PlaylistListItem(playlist:Playlist,onClick:()->Unit){Row(Modifier.fillMaxWidth().clickable(onClick=onClick).padding(12.dp),verticalAlignment=Alignment.CenterVertically){Image(painterResource(R.drawable.ic_music),null,Modifier.size(48.dp));Spacer(Modifier.width(12.dp));Column{Text(playlist.name);Text(stringResource(R.string.pm_track_count,playlist.tracks.size),color=Color.Gray)}}}
@Composable fun PlaylistsScreen(vm:PlaylistsViewModel,add:()->Unit,open:(Long)->Unit,back:()->Unit){val playlists by vm.playlists.collectAsState(emptyList());ScreenLayout(R.string.pm_playlists,back){Box(Modifier.fillMaxSize()){LazyColumn(contentPadding=PaddingValues(bottom=96.dp)){items(playlists,key={it.id}){PlaylistListItem(it){open(it.id)};HorizontalDivider()}};FloatingActionButton(onClick=add,modifier=Modifier.align(Alignment.BottomEnd).padding(32.dp),shape=CircleShape,containerColor=Color.Gray,contentColor=Color.White){Text("+",style=MaterialTheme.typography.headlineMedium)}}}}
@Composable fun NewPlaylistScreen(vm:PlaylistsViewModel,back:()->Unit){var name by rememberSaveable{mutableStateOf("")};var description by rememberSaveable{mutableStateOf("")};var saving by remember{mutableStateOf(false)};ScreenLayout(R.string.pm_new_playlist,back){Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){OutlinedTextField(name,{name=it},label={Text(stringResource(R.string.pm_playlist_name))},singleLine=true,modifier=Modifier.fillMaxWidth());OutlinedTextField(description,{description=it},label={Text(stringResource(R.string.pm_playlist_description))},modifier=Modifier.fillMaxWidth());Button(enabled=name.isNotBlank()&&!saving,onClick={saving=true;vm.createNewPlaylist(name,description,back)}){Text(stringResource(R.string.pm_save))}}}}
@Composable fun PlaylistDetailsScreen(id:Long,vm:PlaylistsViewModel,back:()->Unit){val flow=remember(id,vm){vm.playlist(id)};val playlist by flow.collectAsState(null);ScreenLayout(R.string.pm_playlists,back){playlist?.let{p->Column(Modifier.padding(16.dp)){Text(p.name,style=MaterialTheme.typography.headlineSmall);Text(p.description);LazyColumn{items(p.tracks,key={it.id}){Text(it.trackName,Modifier.padding(vertical=8.dp))}}}}}}
@Composable fun FavoritesScreen(vm:PlaylistsViewModel,open:(com.example.playlistmaker.domain.model.Track)->Unit,back:()->Unit){
 val tracks by vm.favoriteList.collectAsState(emptyList())
 ScreenLayout(R.string.pm_favorites,back){LazyColumn{items(tracks,key={it.id}){track->com.example.playlistmaker.ui.search.TrackListItem(track){open(track)};HorizontalDivider()}}}
}
