package com.example.urq_ttd

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.matcher.ViewMatchers.withId

class MainActivityRobot {

    fun enterCount(count: Int): MainActivityRobot {
        onView(withId(R.id.inputEditText)).perform(replaceText(count.toString()))
        return this
    }

    fun tapNext(): MainActivityRobot {
        onView(withId(R.id.nextButton)).perform(click())
        return this
    }
}
