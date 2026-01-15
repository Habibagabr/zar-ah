package com.habiba.zarahapplication.di

import android.app.Application
import com.habiba.core.sync.SyncOrchestrator
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class ZarahApp: Application(){
    @Inject
    lateinit var syncOrchestrator: SyncOrchestrator

    override fun onCreate() {
        super.onCreate()
        syncOrchestrator.start()
    }

}