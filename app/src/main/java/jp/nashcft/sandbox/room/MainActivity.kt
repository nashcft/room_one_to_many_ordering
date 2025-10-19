package jp.nashcft.sandbox.room

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import jp.nashcft.sandbox.room.db.Playlist
import jp.nashcft.sandbox.room.db.User
import jp.nashcft.sandbox.room.db.UserWithPlaylists
import jp.nashcft.sandbox.room.ui.theme.RoomonetomanyorderingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RoomonetomanyorderingTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val viewModel = viewModel<MainViewModel>()
                    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                    QueryCheckScreen(
                        uiState = uiState,
                        onSelect = viewModel::reload,
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QueryCheckScreen(
    uiState: UiState,
    onSelect: (Options) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) } // State for dropdown menu

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = it },
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentSize(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = uiState.selectedOption.title,
                onValueChange = { },
                label = { Text("Query") },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(
                        type = ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                        enabled = uiState.selectionEnabled,
                    ),
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
            ) {
                Options.entries.forEach {
                    DropdownMenuItem(
                        text = { Text(it.title) },
                        onClick = {
                            onSelect(it)
                            expanded = false
                        }
                    )
                }
            }
        }
        HorizontalDivider()
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth(),
        ) {
            uiState.items.forEach { (user, playlists) ->
                stickyHeader {
                    UserHeader(
                        user = user,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
                itemsIndexed(
                    items = playlists,
                    key = { _, item -> item.playlistId },
                ) { index, playlist ->
                    PlaylistItem(
                        number = index + 1,
                        playlist = playlist,
                        modifier = Modifier
                            .fillMaxWidth()
                            .animateItem(),
                    )
                }
            }
        }
    }
}

@Composable
private fun UserHeader(
    user: User,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .background(Color.LightGray)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(text = "${user.name} (age: ${user.age})")
    }
}

@Composable
private fun PlaylistItem(
    number: Int,
    playlist: Playlist,
    modifier: Modifier = Modifier,
) {
    Text(
        text = "$number: ${playlist.playlistName}",
        modifier = modifier.padding(horizontal = 32.dp, vertical = 16.dp)
    )
}

@Preview(showBackground = true)
@Composable
private fun QueryCheckScreenPreview() {
    RoomonetomanyorderingTheme {
        QueryCheckScreen(
            uiState = UiState(
                selectionEnabled = true,
                items = listOf(
                    UserWithPlaylists(
                        user = User(
                            userId = 1,
                            name = "User 1",
                            age = 11,
                        ),
                        playlists = listOf(
                            Playlist(
                                playlistId = 1,
                                userCreatorId = 1,
                                playlistName = "Playlist 1",
                            ),
                            Playlist(
                                playlistId = 2,
                                userCreatorId = 1,
                                playlistName = "Playlist 2",
                            ),
                            Playlist(
                                playlistId = 3,
                                userCreatorId = 1,
                                playlistName = "Playlist 3",
                            ),
                        ),
                    ),
                    UserWithPlaylists(
                        user = User(
                            userId = 2,
                            name = "User 2",
                            age = 22,
                        ),
                        playlists = listOf(
                            Playlist(
                                playlistId = 4,
                                userCreatorId = 2,
                                playlistName = "Playlist 4",
                            ),
                            Playlist(
                                playlistId = 5,
                                userCreatorId = 2,
                                playlistName = "Playlist 5",
                            ),
                        ),
                    ),
                )
            ),
            onSelect = { },
        )
    }
}
