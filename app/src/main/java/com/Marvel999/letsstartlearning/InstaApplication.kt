package com.Marvel999.letsstartlearning

import android.app.Application
import android.content.Context



class InstagramApplication: Application() {
    companion object {
        var context: Context? = null

        fun getAppContext(): Context? {
            return InstagramApplication.context
        }
    }

    override fun onCreate() {
        super.onCreate()
        InstagramApplication.context = getApplicationContext()
    }


}