package com.example.practicafirebase

import android.app.Application
import android.content.Context

class PracticaFirebaseApp : Application() {
    companion object {
        lateinit var context: Context
            private set
    }

    override fun onCreate() {
        super.onCreate()
        context = applicationContext
    }
}