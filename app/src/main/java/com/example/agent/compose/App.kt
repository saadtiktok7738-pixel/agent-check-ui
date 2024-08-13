package com.example.agent.compose

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("agent-check-ui", "engine ready=$ok ($message)") }
    }
}
