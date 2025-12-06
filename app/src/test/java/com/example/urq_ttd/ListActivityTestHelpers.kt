package com.example.urq_ttd

import android.content.Intent

object ListActivityTestHelpers {
    fun buildListActivityIntent(count: Int): Intent =
        Intent().apply { putExtra(ListActivity.EXTRA_COUNT, count) }
}
