package kozlowska.martyna.kurs.android.runnotroamandroidapp.domain.model

data class Run(
    val id: Long = 0,
    val date: Long,
    val distanceKm: Double,
    val durationSeconds: Long,
    val averageHeartRate: Int? = null,
    val notes: String? = null
)


fun Run.calculatePaceSecondsPerKm(): Double {
    return durationSeconds.toDouble() / distanceKm
}


fun Run.calculateFormattedPace(): String {
    val paceInSeconds = calculatePaceSecondsPerKm().toInt()

    val minutes = paceInSeconds / 60
    val seconds = paceInSeconds % 60

    return "%d:%02d min/km".format(minutes, seconds)
}
