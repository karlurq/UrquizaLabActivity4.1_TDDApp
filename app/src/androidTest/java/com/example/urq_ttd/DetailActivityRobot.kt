package com.example.urq_ttd

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText

class DetailActivityRobot {

    fun assertClickedText(text: String): DetailActivityRobot {
        onView(withId(R.id.detailTextView)).check(matches(withText(text)))
        return this
    }
}
