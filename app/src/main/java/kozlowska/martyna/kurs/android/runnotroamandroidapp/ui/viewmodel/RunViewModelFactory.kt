package kozlowska.martyna.kurs.android.runnotroamandroidapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import kozlowska.martyna.kurs.android.runnotroamandroidapp.data.repository.RunRepository

class RunViewModelFactory(
    private val repository: RunRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(RunViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RunViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}