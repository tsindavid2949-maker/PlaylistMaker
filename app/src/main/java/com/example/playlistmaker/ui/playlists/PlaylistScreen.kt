package com.example.playlistmaker.ui.playlists
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.res.*
import androidx.compose.ui.unit.dp
import com.example.playlistmaker.R
import com.example.playlistmaker.domain.model.Track
import com.example.playlistmaker.ui.ScreenLayout
import com.example.playlistmaker.ui.search.TrackListItem
@Composable fun PlaylistScreen(modifier:Modifier=Modifier,playlistViewModel:PlaylistViewModel,navigateToTrack:(Track)->Unit,navigateBack:()->Unit){
 val playlist by playlistViewModel.playlist.collectAsState(null)
 ScreenLayout(R.string.pm_playlists,navigateBack){
  val p=playlist
  if(p==null){Box(Modifier.fillMaxSize(),contentAlignment=Alignment.Center){Text(stringResource(R.string.pm_playlist_unavailable))}}
  else LazyColumn(modifier.fillMaxSize(),contentPadding=PaddingValues(16.dp)){
   item { Column(Modifier.fillMaxWidth(),horizontalAlignment=Alignment.CenterHorizontally){Image(painterResource(R.drawable.ic_music),null,Modifier.size(200.dp));Spacer(Modifier.height(16.dp));Text(p.name,style=MaterialTheme.typography.headlineSmall);Text(p.description);Text(stringResource(R.string.pm_track_count,p.tracks.size));Spacer(Modifier.height(16.dp))} }
   items(p.tracks,key={it.id}){track->TrackListItem(track){navigateToTrack(track)};HorizontalDivider()}
  }
 }
}
