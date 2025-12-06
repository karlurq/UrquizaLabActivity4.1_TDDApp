package com.example.urq_ttd

import android.content.Context
import androidx.test.filters.SmallTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.mockito.kotlin.mock

@SmallTest
class UiTextProviderTest {

    private val context: Context = mock()
    private val provider = UiTextProvider(context)

    @Test
    fun `getItemText returns Item with 1-based index`() {
        assertEquals("Item 1", provider.getItemText(0))
        assertEquals("Item 3", provider.getItemText(2))
    }

    @Test
    fun `getClickedMessage wraps item text`() {
        assertEquals("You clicked Item 5", provider.getClickedMessage("Item 5"))
    }
}
