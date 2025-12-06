package com.example.urq_ttd

import android.content.Context

class UiTextProvider(private val context: Context) {

    fun getItemText(position: Int): String {
        val displayIndex = position + 1
        return "Item $displayIndex"
    }

    fun getClickedMessage(itemText: String): String {
        return "You clicked $itemText"
    }
}
