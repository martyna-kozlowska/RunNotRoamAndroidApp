
package kozlowska.martyna.kurs.android.runnotroamandroidapp.data.repository

import kozlowska.martyna.kurs.android.runnotroamandroidapp.data.local.RunEntity
import kozlowska.martyna.kurs.android.runnotroamandroidapp.domain.model.Run

fun RunEntity.toRun(): Run {
    return Run(
        id = id,
        date = date,
        distanceKm = distanceKm,
        durationSeconds = durationSeconds,
        averageHeartRate = averageHeartRate,
        notes = notes
    )
}

fun Run.toRunEntity(): RunEntity {
    return RunEntity(
        id = id,
        date = date,
        distanceKm = distanceKm,
        durationSeconds = durationSeconds,
        averageHeartRate = averageHeartRate,
        notes = notes
    )
}
