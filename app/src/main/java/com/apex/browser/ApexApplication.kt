package com.apex.browser

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class ApexApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}
