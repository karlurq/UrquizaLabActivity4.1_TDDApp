package com.example.urq_ttd

import androidx.recyclerview.widget.RecyclerView
import androidx.test.filters.MediumTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.android.controller.ActivityController
import org.robolectric.annotation.Config
import org.robolectric.shadow.api.Shadow

@MediumTest
@RunWith(RobolectricTestRunner::class)
@Config(application = IntegrationTestApplication::class)
class ListActivityIntegrationTest {

    @Test
    fun `list shows expected number of items`() {
        val intent = ListActivityTestHelpers.buildListActivityIntent(3)
        val controller: ActivityController<ListActivity> =
            Robolectric.buildActivity(ListActivity::class.java, intent).setup()
        val activity = controller.get()

        val recyclerView: RecyclerView = activity.findViewById(R.id.itemRecyclerView)
        val adapter = recyclerView.adapter
        assertEquals(3, adapter?.itemCount)

        val viewHolder = recyclerView.findViewHolderForAdapterPosition(1)
        viewHolder?.itemView?.performClick()

        val shadowActivity = Shadow.extract<ShadowActivity>(activity)
        val nextIntent = shadowActivity.nextStartedActivity
        assertEquals(DetailActivity::class.java.name, nextIntent.component?.className)
    }
}
