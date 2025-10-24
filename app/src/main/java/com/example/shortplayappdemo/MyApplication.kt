package com.example.shortplayappdemo

import android.app.Application
import com.example.shortplayappdemo.eventbus.GlobalEventManager

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        GlobalEventManager.starGlobalUserEvent()
    }
}