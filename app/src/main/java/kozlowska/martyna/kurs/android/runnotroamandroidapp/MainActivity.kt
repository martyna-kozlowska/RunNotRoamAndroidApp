package kozlowska.martyna.kurs.android.runnotroamandroidapp
import kozlowska.martyna.kurs.android.runnotroamandroidapp.domain.model.Run

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kozlowska.martyna.kurs.android.runnotroamandroidapp.domain.model.calculateFormattedPace
import kozlowska.martyna.kurs.android.runnotroamandroidapp.ui.theme.RunNotRoamAndroidAppTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val sampleRun = Run(
            date = System.currentTimeMillis(),
            distanceKm = 5.0,
            durationSeconds = 1800,
            averageHeartRate = 150,
            notes = "Pierwszy trening"
        )

        val pace = sampleRun.calculateFormattedPace()

        setContent {
            RunNotRoamAndroidAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RunSummary(
                        distance = sampleRun.distanceKm,
                        duration = sampleRun.durationSeconds,
                        pace = pace,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun RunSummary(
    distance: Double,
    duration: Long,
    pace: String,
    modifier: Modifier = Modifier
) {
    androidx.compose.foundation.layout.Column(
        modifier = modifier.padding(16.dp)
    ) {
        Text(text = "Mój trening biegowy")

        Text(text = "Dystans: $distance km")

        Text(text = "Czas: ${duration / 60} minut")

        Text(text = "Tempo: $pace")
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RunNotRoamAndroidAppTheme {

    }
}