package jp.nashcft.sandbox.room.db

import androidx.room.DatabaseView

@DatabaseView("SELECT * FROM playlist ORDER BY playlistName ASC")
data class SortedPlaylist(
    val playlistId: Long,
    val userCreatorId: Long,
    val playlistName: String,
)
