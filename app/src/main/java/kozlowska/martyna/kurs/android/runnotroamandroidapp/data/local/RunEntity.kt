package kozlowska.martyna.kurs.android.runnotroamandroidapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "runs")
data class RunEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: Long,
    val distanceKm: Double,
    val durationSeconds: Long,
    val averageHeartRate: Int? = null,
    val notes: String? = null
)
