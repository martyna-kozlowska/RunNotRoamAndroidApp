
package kozlowska.martyna.kurs.android.runnotroamandroidapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kozlowska.martyna.kurs.android.runnotroamandroidapp.data.repository.RunRepository
import kozlowska.martyna.kurs.android.runnotroamandroidapp.domain.model.Run
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RunViewModel(
    private val repository: RunRepository
) : ViewModel() {

    val runs = repository.getAllRuns()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addRun(run: Run) {
        viewModelScope.launch {
            repository.insertRun(run)
        }
    }

    fun updateRun(run: Run) {
        viewModelScope.launch {
            repository.updateRun(run)
        }
    }

    fun deleteRun(run: Run) {
        viewModelScope.launch {
            repository.deleteRun(run)
        }
    }
}
