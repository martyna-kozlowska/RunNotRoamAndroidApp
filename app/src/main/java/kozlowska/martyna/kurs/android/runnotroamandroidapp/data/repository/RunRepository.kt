package kozlowska.martyna.kurs.android.runnotroamandroidapp.data.repository

import kozlowska.martyna.kurs.android.runnotroamandroidapp.data.local.RunDao
import kozlowska.martyna.kurs.android.runnotroamandroidapp.domain.model.Run
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RunRepository(
    private val runDao: RunDao
) {

    fun getAllRuns(): Flow<List<Run>> {
        return runDao.getAllRuns().map { runs ->
            runs.map { it.toRun() }
        }
    }

    suspend fun insertRun(run: Run) {
        runDao.insertRun(run.toRunEntity())
    }

    suspend fun updateRun(run: Run) {
        runDao.updateRun(run.toRunEntity())
    }

    suspend fun deleteRun(run: Run) {
        runDao.deleteRun(run.toRunEntity())
    }

    suspend fun getRunById(id: Long): Run? {
        return runDao.getRunById(id)?.toRun()
    }
}
