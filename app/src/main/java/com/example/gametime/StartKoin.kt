package com.example.gametime

import android.app.Application
import com.example.gametime.di.VM_Module
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)
            modules(VM_Module)
        }
    }
}