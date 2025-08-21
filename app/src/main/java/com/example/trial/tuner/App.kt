package com.example.trial.tuner

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("trial-threshold-study", "engine ready=$ok ($message)") }
    }
}
