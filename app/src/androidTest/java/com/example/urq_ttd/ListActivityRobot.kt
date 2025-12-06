package com.example.urq_ttd

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.hasMinimumChildCount
import androidx.test.espresso.matcher.ViewMatchers.withId

class ListActivityRobot {

    fun assertAtLeastItems(count: Int): ListActivityRobot {
        onView(withId(R.id.itemRecyclerView)).check(matches(hasMinimumChildCount(count)))
        return this
    }

    fun clickItem(position: Int): ListActivityRobot {
        onView(withId(R.id.itemRecyclerView))
            .perform(RecyclerViewActions.actionOnItemAtPosition<ListAdapter.ViewHolder>(position, click()))
        return this
    }
}
