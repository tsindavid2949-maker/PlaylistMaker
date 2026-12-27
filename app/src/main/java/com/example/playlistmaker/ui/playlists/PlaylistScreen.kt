package com.example.playlistmaker.ui.playlists
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.res.*
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast
import androidx.compose.ui.unit.dp
import com.example.playlistmaker.R
import com.example.playlistmaker.domain.model.Track
import com.example.playlistmaker.ui.ScreenLayout
import com.example.playlistmaker.ui.search.TrackListItem
@Composable fun PlaylistScreen(modifier:Modifier=Modifier,playlistViewModel:PlaylistViewModel,navigateToTrack:(Track)->Unit,navigateBack:()->Unit){
 val context=LocalContext.current
 var confirming by remember{mutableStateOf(false)}
 var busy by remember{mutableStateOf(false)}
 val playlist by playlistViewModel.playlist.collectAsState(null)
 ScreenLayout(R.string.pm_playlists,navigateBack){
  val p=playlist
  if(p==null){Box(Modifier.fillMaxSize(),contentAlignment=Alignment.Center){Text(stringResource(R.string.pm_playlist_unavailable))}}
  else LazyColumn(modifier.fillMaxSize(),contentPadding=PaddingValues(16.dp)){
   item { Column(Modifier.fillMaxWidth(),horizontalAlignment=Alignment.CenterHorizontally){PlaylistCover(p.coverImageUri,Modifier.size(205.dp));Spacer(Modifier.height(16.dp));Text(p.name,style=MaterialTheme.typography.headlineSmall);Text(p.description);Text(stringResource(R.string.pm_track_count,p.tracks.size));Spacer(Modifier.height(16.dp));OutlinedButton(enabled=!busy,onClick={confirming=true}){Text(stringResource(R.string.pm_delete_playlist))}} }
   items(p.tracks,key={it.id}){track->TrackListItem(track){navigateToTrack(track)};HorizontalDivider()}
  }
 }
 if(confirming) AlertDialog(onDismissRequest={if(!busy)confirming=false},title={Text(stringResource(R.string.pm_delete_playlist))},text={Text(stringResource(R.string.pm_delete_confirm))},confirmButton={TextButton(enabled=!busy,onClick={busy=true;playlistViewModel.delete{ok->busy=false;confirming=false;Toast.makeText(context,if(ok)R.string.pm_playlist_deleted else R.string.pm_operation_error,Toast.LENGTH_SHORT).show();if(ok)navigateBack()}}){Text(stringResource(R.string.pm_delete_playlist))}},dismissButton={TextButton(enabled=!busy,onClick={confirming=false}){Text(stringResource(R.string.pm_cancel))}})
}
