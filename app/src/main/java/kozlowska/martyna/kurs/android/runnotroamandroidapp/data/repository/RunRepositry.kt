
package kozlowska.martyna.kurs.android.runnotroamandroidapp.data.repository

import kozlowska.martyna.kurs.android.runnotroamandroidapp.data.local.RunDao
import kozlowska.martyna.kurs.android.runnotroamandroidapp.data.local.RunEntity
import kotlinx.coroutines.flow.Flow

class RunRepository(
    private val runDao: RunDao
) {

    fun getAllRuns(): Flow<List<RunEntity>> {
        return runDao.getAllRuns()
    }

    suspend fun insertRun(run: RunEntity) {
        runDao.insertRun(run)
    }

    suspend fun updateRun(run: RunEntity) {
        runDao.updateRun(run)
    }

    suspend fun deleteRun(run: RunEntity) {
        runDao.deleteRun(run)
    }

    suspend fun getRunById(id: Long): RunEntity? {
        return runDao.getRunById(id)
    }
}
