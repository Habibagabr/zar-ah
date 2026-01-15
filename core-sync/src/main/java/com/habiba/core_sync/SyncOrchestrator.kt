package com.habiba.core.sync

import android.util.Log
import com.habiba.core_sync.NetworkMonitor
import com.habiba.domain.repository.IPlantsLocalRepository
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.collectLatest
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SyncOrchestrator @Inject constructor(
    private val network: NetworkMonitor,
    private val repo: IPlantsLocalRepository
) {
    private var job: Job? = null

    fun start() {
        if (job?.isActive == true) return
        job = CoroutineScope(Dispatchers.IO).launch {
            network.isConnected.collectLatest { online ->
                if (online) {
                    while (currentCoroutineContext().isActive) {
                        try {
                            repo.refreshAll()
                            Log.d("Sync", "Synced")
                        } catch (_: Exception) {
                            Log.d("Sync", "Sync failed")
                        }
                        delay(30_000)
                    }
                } else {
                    Log.d("Sync", "No internet connection")

                }
            }
        }
    }
}
