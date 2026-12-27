package com.example.playlistmaker.ui.search
import com.example.playlistmaker.domain.model.Track
import com.example.playlistmaker.ui.ScreenLayout
import com.example.playlistmaker.ui.ScreenText
import com.example.playlistmaker.ui.ScreenGray
import com.example.playlistmaker.R

import androidx.compose.foundation.Image
import androidx.compose.material3.HorizontalDivider
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material3.Button
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SearchScreen(searchViewModel: SearchViewModel, navigateToDetailScreen: (Track) -> Unit, onBackClick: () -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }

    val state by searchViewModel.searchScreenState.collectAsState()
    val focus = LocalFocusManager.current
    val keyboard = LocalSoftwareKeyboardController.current
    fun submit() { if (query.isNotBlank()) { searchViewModel.searchTracks(query); focus.clearFocus() } }
    ScreenLayout(titleRes = R.string.pm_search, onBackClick = onBackClick) {
        BasicTextField(
            value = query,
            onValueChange = { query = it; searchViewModel.searchTracks(it, debounce = true) },
            singleLine = true,
            textStyle = TextStyle(color = ScreenText, fontSize = 16.sp),
            cursorBrush = SolidColor(Color(0xFF3772E7)),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { submit() }),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            decorationBox = { innerTextField ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .background(Color(0xFFE6E8EB), RoundedCornerShape(8.dp)),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { submit() }) {
                        Icon(
                            painter = painterResource(R.drawable.pm_ic_search),
                            contentDescription = stringResource(R.string.pm_search),
                            tint = ScreenGray,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                        if (query.isEmpty()) {
                            Text(stringResource(R.string.pm_search), color = ScreenGray, fontSize = 16.sp)
                        }
                        innerTextField()
                    }
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = ""; searchViewModel.clearSearch(); focus.clearFocus(); keyboard?.hide() }) {
                            Icon(
                                painter = painterResource(R.drawable.pm_ic_clear),
                                contentDescription = stringResource(R.string.pm_clear_search),
                                tint = ScreenGray,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    } else {
                        Spacer(Modifier.width(16.dp))
                    }
                }
            }
        )
        val history by searchViewModel.history.collectAsState(emptyList())
        if (query.isBlank() && history.isNotEmpty()) {
            LazyColumn(Modifier.fillMaxWidth().padding(16.dp)) {
                item { Text(stringResource(R.string.pm_history)) }
                items(history) { word -> Text(word, Modifier.fillMaxWidth().clickable { query = word; submit() }.padding(12.dp)) }
                item { androidx.compose.material3.TextButton(onClick = searchViewModel::clearHistory) { Text(stringResource(R.string.pm_clear_history)) } }
            }
        } else SearchResults(state, navigateToDetailScreen, searchViewModel::retry)
    }
}

@Composable
private fun SearchResults(state: SearchState, onTrackClick: (Track) -> Unit, retry: () -> Unit) {
    when (state) {
        SearchState.Initial -> InformerState(stringResource(R.string.pm_search_initial), null)
        SearchState.Searching -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        is SearchState.Success -> LazyColumn(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            items(state.foundList, key = { it.id }) { track ->
                TrackListItem(track) { onTrackClick(track) }
                HorizontalDivider(thickness = 0.5.dp)
            }
        }
        is SearchState.Fail -> InformerState(stringResource(if (state.empty) R.string.pm_no_tracks else R.string.pm_search_error), if (state.empty) null else stringResource(R.string.pm_check_connection), if(state.empty) null else retry, if(state.empty) R.drawable.pm_empty else R.drawable.pm_error)
    }
}
@Composable
private fun InformerState(title: String, subtitle: String?, retry: (() -> Unit)? = null, image: Int? = null) {
    Column(Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        image?.let { Image(painterResource(it), null, Modifier.size(120.dp)); Spacer(Modifier.height(16.dp)) }
        Text(title, fontSize = 18.sp)
        retry?.let { Button(onClick=it) { Text(stringResource(R.string.pm_retry)) } }
        subtitle?.let { Spacer(Modifier.height(8.dp)); Text(it, color = ScreenGray) }
    }
}
@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun TrackListItem(track: Track, onLongClick: (() -> Unit)? = null, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().combinedClickable(onClick = onClick, onLongClick = onLongClick).padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        AsyncImage(model=track.image.takeIf{it.isNotBlank()}, contentDescription=null, modifier=Modifier.size(45.dp), placeholder=painterResource(R.drawable.ic_music), error=painterResource(R.drawable.ic_music), fallback=painterResource(R.drawable.ic_music), contentScale=ContentScale.Crop)
        Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text(track.trackName.ifBlank{stringResource(R.string.pm_unknown_track)}, fontSize = 16.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(stringResource(R.string.pm_track_subtitle, track.artistName.ifBlank{stringResource(R.string.pm_unknown_artist)}, track.trackTime), fontSize = 11.sp, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Icon(painterResource(R.drawable.pm_ic_chevron), null, tint = ScreenGray)
    }
}
