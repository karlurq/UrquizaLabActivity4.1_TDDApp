package com.example.urq_ttd

import android.os.Handler
import android.os.Looper
import java.util.Timer
import java.util.TimerTask

open class ItemListLoader(
    private val timer: Timer,
    private val idlingResource: IdlingResource
) {

    private val mainHandler = Handler(Looper.getMainLooper())

    open fun loadItems(count: Int, callback: (List<ListItem>) -> Unit) {
        if (count <= 0) {
            callback(emptyList())
            return
        }

        idlingResource.increment()
        timer.schedule(object : TimerTask() {
            override fun run() {
                val items = (1..count).map { index ->
                    ListItem(position = index - 1, title = "Item $index")
                }
                mainHandler.post {
                    try {
                        callback(items)
                    } finally {
                        idlingResource.decrement()
                    }
                }
            }
        }, 1000L)
    }
}
