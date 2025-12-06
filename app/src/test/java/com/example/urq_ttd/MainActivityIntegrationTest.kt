package com.example.urq_ttd

import android.content.Intent
import androidx.test.filters.MediumTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner

@MediumTest
@RunWith(RobolectricTestRunner::class)
class MainActivityIntegrationTest {

    @Test
    fun `clicking next sends count to ListActivity`() {
        val controller = Robolectric.buildActivity(MainActivity::class.java).setup()
        val activity = controller.get()

        activity.binding.inputEditText.setText("3")
        activity.binding.nextButton.performClick()

        val nextIntent: Intent = Robolectric.getShadowApplication().nextStartedActivity
        assertEquals(3, nextIntent.getIntExtra(ListActivity.EXTRA_COUNT, -1))
    }
}
