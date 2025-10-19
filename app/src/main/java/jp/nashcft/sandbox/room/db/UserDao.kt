package jp.nashcft.sandbox.room.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction

@Dao
interface UserDao {
    @Transaction
    @Query("SELECT * FROM User")
    suspend fun getUsersWithPlaylists(): List<UserWithPlaylists>

    @Transaction
    @Query("SELECT * FROM User")
    suspend fun getUsersWithPlaylistsByDatabaseView(): List<UserWithSortedPlaylists>

    @Query(
        value = """
            SELECT *
            FROM user
            JOIN playlist ON user.userId = playlist.userCreatorId
            ORDER BY user.userId ASC, playlist.playlistName ASC
        """
    )
    suspend fun getUsersWithPlaylistsByMultiMap(): Map<User, List<Playlist>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(users: List<User>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlaylist(playlists: List<Playlist>)
}