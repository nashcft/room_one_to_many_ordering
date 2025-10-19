package jp.nashcft.sandbox.room.db

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Relation

@Entity
data class User(
    @PrimaryKey val userId: Long,
    val name: String,
    val age: Int,
)

@Entity
data class Playlist(
    @PrimaryKey val playlistId: Long,
    val userCreatorId: Long,
    val playlistName: String,
)

data class UserWithPlaylists(
    @Embedded val user: User,
    @Relation(
        parentColumn = "userId",
        entityColumn = "userCreatorId",
    )
    val playlists: List<Playlist>,
)

data class UserWithSortedPlaylists(
    @Embedded val user: User,
    @Relation(
        parentColumn = "userId",
        entityColumn = "userCreatorId",
        entity = SortedPlaylist::class,
    )
    val playlists: List<Playlist>,
)
