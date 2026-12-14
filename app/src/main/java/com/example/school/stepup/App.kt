package com.example.school.stepup

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("late-pickup-rules", "engine ready=$ok ($message)") }
    }
}
