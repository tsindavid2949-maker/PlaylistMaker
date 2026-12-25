package com.example.playlistmaker.ui.details
import com.example.playlistmaker.domain.model.Track
import com.example.playlistmaker.ui.ScreenLayout
import com.example.playlistmaker.ui.playlists.*
import com.example.playlistmaker.R
import androidx.compose.foundation.Image
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.res.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
@OptIn(ExperimentalMaterial3Api::class)
@Composable fun DetailsScreen(track:Track,vm:PlaylistsViewModel,navigateBack:()->Unit){
 val flow=remember(track.id,vm){vm.track(track)};val current by flow.collectAsState(track);val actual=current?:track
 val playlists by vm.playlists.collectAsState(emptyList());var show by rememberSaveable{mutableStateOf(false)}
 ScreenLayout(R.string.pm_details,navigateBack){Column(Modifier.fillMaxWidth().padding(16.dp),horizontalAlignment=Alignment.CenterHorizontally){AsyncImage(model=actual.image.takeIf{it.isNotBlank()},contentDescription=null,modifier=Modifier.size(180.dp),placeholder=painterResource(R.drawable.ic_music),error=painterResource(R.drawable.ic_music),fallback=painterResource(R.drawable.ic_music),contentScale=ContentScale.Crop);Text(actual.trackName,style=MaterialTheme.typography.headlineSmall);Text(actual.artistName);Text(actual.trackTime);Row{IconButton(onClick={vm.toggleFavorite(actual)}){Icon(painterResource(if(actual.favorite) R.drawable.pm_ic_favorite_filled else R.drawable.pm_ic_favorite),stringResource(R.string.pm_toggle_favorite),tint=if(actual.favorite)Color.Red else Color.Gray)};IconButton(onClick={show=true}){Icon(painterResource(R.drawable.pm_ic_playlists),stringResource(R.string.pm_add_to_playlist))}}}}
 if(show){ModalBottomSheet(onDismissRequest={show=false},sheetState=rememberModalBottomSheetState(skipPartiallyExpanded=true)){Text(stringResource(R.string.pm_add_to_playlist),Modifier.padding(16.dp));LazyColumn(Modifier.heightIn(max=400.dp)){items(playlists,key={it.id}){PlaylistListItem(it){vm.addTrackToPlaylist(actual.id,it.id);show=false}}};Spacer(Modifier.height(24.dp))}}
}
