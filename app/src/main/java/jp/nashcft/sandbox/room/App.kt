package jp.nashcft.sandbox.room

import android.app.Application
import androidx.room.Room
import jp.nashcft.sandbox.room.db.AppDatabase

class App : Application() {

    override fun onCreate() {
        super.onCreate()
        db = Room.databaseBuilder(
            context = this,
            klass = AppDatabase::class.java,
            name = "app_database.db"
        ).build()
    }

    companion object {
        lateinit var db: AppDatabase
    }
}