package com.example.urq_ttd

import java.util.Timer

class IntegrationTestApplication : TddApp() {

    override fun onCreate() {
        super.onCreate()
        itemListLoader = ImmediateItemListLoader(Timer(), DefaultIdlingResource())
    }
}
