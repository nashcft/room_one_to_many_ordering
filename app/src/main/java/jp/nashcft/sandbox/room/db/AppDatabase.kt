package jp.nashcft.sandbox.room.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        User::class,
        Playlist::class,
    ],
    views = [
        SortedPlaylist::class,
    ],
    version = 1,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}
