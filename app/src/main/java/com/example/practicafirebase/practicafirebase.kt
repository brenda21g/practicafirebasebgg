package com.example.practicafirebase


import android.app.Application
import android.content.Context

class practicafirebase : Application() {
    companion object {
        lateinit var context: Context
    }

    override fun onCreate() {
        super.onCreate()
        context = this
    }

}