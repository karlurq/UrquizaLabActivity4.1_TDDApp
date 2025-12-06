package com.example.urq_ttd

import java.util.Timer

class UiTestApplication : TddApp() {

    override fun onCreate() {
        super.onCreate()
        itemListLoader = ImmediateItemListLoader(Timer(), DefaultIdlingResource())
    }
}
