package br.com.xadrezmat.core.sync

import androidx.room.withTransaction
import br.com.xadrezmat.core.database.XadrezMatDatabase
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class AttemptSyncRepository @Inject constructor(private val database: XadrezMatDatabase) {
    suspend fun exportJson(): String = AttemptExchange.encode(database.mathDao().allAttempts().first())

    /** Idempotent import: immutable attempts identified by UUID; duplicates ignored. */
    suspend fun importJson(json: String): Int {
        val incoming = AttemptExchange.decode(json)
        return database.withTransaction {
            var inserted = 0
            incoming.forEach { attempt ->
                inserted += if (database.mathDao().insertIgnore(attempt) == -1L) 0 else 1
            }
            inserted
        }
    }
}
