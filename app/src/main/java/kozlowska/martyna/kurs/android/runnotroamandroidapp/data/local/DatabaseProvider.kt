package kozlowska.martyna.kurs.android.runnotroamandroidapp.data.local

import android.content.Context
import androidx.room.Room

object DatabaseProvider {

    @Volatile
    private var INSTANCE: RunDatabase? = null

    fun getDatabase(context: Context): RunDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                RunDatabase::class.java,
                "run_database"
            ).build()

            INSTANCE = instance
            instance
        }
    }
}
