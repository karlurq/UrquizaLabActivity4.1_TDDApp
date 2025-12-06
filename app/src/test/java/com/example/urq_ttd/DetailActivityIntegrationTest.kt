package com.example.urq_ttd

import android.content.Intent
import android.widget.TextView
import androidx.test.filters.MediumTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner

@MediumTest
@RunWith(RobolectricTestRunner::class)
class DetailActivityIntegrationTest {

    @Test
    fun `detail screen shows clicked message`() {
        val intent = Intent().apply {
            putExtra(DetailActivity.EXTRA_ITEM_TEXT, "Item 2")
        }
        val controller = Robolectric.buildActivity(DetailActivity::class.java, intent).setup()
        val activity = controller.get()

        val textView: TextView = activity.findViewById(R.id.detailTextView)
        assertEquals("You clicked Item 2", textView.text.toString())
    }
}
