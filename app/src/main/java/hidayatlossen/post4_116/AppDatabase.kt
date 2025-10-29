package hidayatlossen.post4_116

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Penduduk::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun pendudukDao(): PendudukDao

    companion object {
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            if (INSTANCE == null) {
                INSTANCE = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "penduduk_db"
                ).build()
            }
            return INSTANCE!!
        }
    }
}