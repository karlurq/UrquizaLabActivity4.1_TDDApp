package com.example.urq_ttd

import androidx.test.filters.SmallTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.mockito.kotlin.mock
import java.util.Timer
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

@SmallTest
class ItemListLoaderTest {

    @Test
    fun `loadItems creates correct number of items`() {
        val idling: IdlingResource = mock()
        val timer = Timer()
        val loader = ItemListLoader(timer, idling)
        val latch = CountDownLatch(1)
        var result: List<ListItem> = emptyList()

        loader.loadItems(3) { items ->
            result = items
            latch.countDown()
        }

        latch.await(2, TimeUnit.SECONDS)

        assertEquals(3, result.size)
        assertEquals("Item 1", result[0].title)
        assertEquals("Item 3", result[2].title)
    }
}
