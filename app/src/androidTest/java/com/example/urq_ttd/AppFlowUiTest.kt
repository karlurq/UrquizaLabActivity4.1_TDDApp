package com.example.urq_ttd

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.test.rule.ActivityTestRule
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@LargeTest
@RunWith(AndroidJUnit4::class)
class AppFlowUiTest {

    @get:Rule
    val rule = ActivityTestRule(MainActivity::class.java)

    private val mainRobot = MainActivityRobot()
    private val listRobot = ListActivityRobot()
    private val detailRobot = DetailActivityRobot()

    @Test
    fun fullUserFlow_robots() {
        mainRobot
            .enterCount(3)
            .tapNext()

        listRobot
            .assertAtLeastItems(3)
            .clickItem(1)

        detailRobot
            .assertClickedText("You clicked Item 2")
    }
}
