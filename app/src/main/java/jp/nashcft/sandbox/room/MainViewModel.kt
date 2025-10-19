package jp.nashcft.sandbox.room

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import jp.nashcft.sandbox.room.db.Playlist
import jp.nashcft.sandbox.room.db.User
import jp.nashcft.sandbox.room.db.UserDao
import jp.nashcft.sandbox.room.db.UserWithPlaylists
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private val dao: UserDao = App.db.userDao()

    init {
        viewModelScope.launch {
            dao.insertUser(users)
            dao.insertPlaylist(playlists)
            reload(Options.Default)
        }
    }

    fun reload(options: Options) {
        viewModelScope.launch {
            val items = when (options) {
                Options.Default -> {
                    dao.getUsersWithPlaylists()
                }

                Options.DatabaseView -> {
                    dao.getUsersWithPlaylistsByDatabaseView()
                        .map { UserWithPlaylists(it.user, it.playlists) }
                }

                Options.MultiMap -> {
                    dao.getUsersWithPlaylistsByMultiMap()
                        .map { (user, playlists) -> UserWithPlaylists(user, playlists) }
                }
            }
            _uiState.update {
                it.copy(
                    selectionEnabled = true,
                    selectedOption = options,
                    items = items,
                )
            }
        }
    }
}

data class UiState(
    val selectionEnabled: Boolean = false,
    val selectedOption: Options = Options.Default,
    val items: List<UserWithPlaylists> = emptyList(),
)

enum class Options(val title: String) {
    Default("Default"),
    DatabaseView("Sorted by Database view"),
    MultiMap("Sorted by MultiMap"),
    ;
}


private val users = listOf(
    User(
        userId = 1,
        name = "User A",
        age = 23,
    ),
    User(
        userId = 2,
        name = "User B",
        age = 42,
    ),
    User(
        userId = 3,
        name = "User C",
        age = 19,
    ),
    User(
        userId = 4,
        name = "User D",
        age = 51,
    ),
    User(
        userId = 5,
        name = "User E",
        age = 33,
    ),
)

private val playlists = listOf(
    // User A
    Playlist(
        playlistId = 1,
        userCreatorId = 1,
        playlistName = "Favorite songs",
    ),
    Playlist(
        playlistId = 2,
        userCreatorId = 1,
        playlistName = "Anime songs",
    ),
    Playlist(
        playlistId = 3,
        userCreatorId = 1,
        playlistName = "Relaxing songs",
    ),
    Playlist(
        playlistId = 4,
        userCreatorId = 1,
        playlistName = "Workout songs",
    ),
    Playlist(
        playlistId = 5,
        userCreatorId = 1,
        playlistName = "Party songs",
    ),
    // User B
    Playlist(
        playlistId = 6,
        userCreatorId = 2,
        playlistName = "Favorite songs",
    ),
    Playlist(
        playlistId = 7,
        userCreatorId = 2,
        playlistName = "Soundtrack",
    ),
    Playlist(
        playlistId = 8,
        userCreatorId = 2,
        playlistName = "Rock music",
    ),
    Playlist(
        playlistId = 9,
        userCreatorId = 2,
        playlistName = "Orchestral music",
    ),
    // User C
    Playlist(
        playlistId = 12,
        userCreatorId = 3,
        playlistName = "Workout songs",
    ),
    Playlist(
        playlistId = 10,
        userCreatorId = 3,
        playlistName = "Game music",
    ),
    Playlist(
        playlistId = 11,
        userCreatorId = 3,
        playlistName = "Star wars",
    ),
    Playlist(
        playlistId = 13,
        userCreatorId = 3,
        playlistName = "Ghibli songs",
    ),
    // User D
    Playlist(
        playlistId = 14,
        userCreatorId = 4,
        playlistName = "Workout songs",
    ),
    Playlist(
        playlistId = 15,
        userCreatorId = 4,
        playlistName = "Anime songs",
    ),
    Playlist(
        playlistId = 16,
        userCreatorId = 4,
        playlistName = "Relaxing songs",
    ),
    Playlist(
        playlistId = 17,
        userCreatorId = 4,
        playlistName = "Party songs",
    ),
    Playlist(
        playlistId = 18,
        userCreatorId = 4,
        playlistName = "Rock music",
    ),
    // User E
    Playlist(
        playlistId = 19,
        userCreatorId = 5,
        playlistName = "Workout songs",
    ),
    Playlist(
        playlistId = 20,
        userCreatorId = 5,
        playlistName = "Anime songs",
    ),
    Playlist(
        playlistId = 21,
        userCreatorId = 5,
        playlistName = "Relaxing songs",
    ),
    Playlist(
        playlistId = 22,
        userCreatorId = 5,
        playlistName = "Party songs",
    ),
    Playlist(
        playlistId = 23,
        userCreatorId = 5,
        playlistName = "Rock music",
    ),
)