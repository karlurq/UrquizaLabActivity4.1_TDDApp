package com.example.urq_ttd

import android.app.Application

class TddApp : Application() {

    lateinit var uiTextProvider: UiTextProvider
        private set

    lateinit var itemListLoader: ItemListLoader

    override fun onCreate() {
        super.onCreate()
        uiTextProvider = UiTextProvider(this)
        itemListLoader = ItemListLoader(java.util.Timer(), DefaultIdlingResource())
    }
}
