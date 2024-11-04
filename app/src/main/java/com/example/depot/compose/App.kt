package com.example.depot.compose

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("shift-login-ui", "engine ready=$ok ($message)") }
    }
}
