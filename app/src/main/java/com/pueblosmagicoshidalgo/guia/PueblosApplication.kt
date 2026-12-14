package com.pueblosmagicoshidalgo.guia

import android.app.Application
import com.pueblosmagicoshidalgo.guia.data.AppContainer
import com.pueblosmagicoshidalgo.guia.data.AppDataContainer

class PueblosApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
