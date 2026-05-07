package uk.co.sundroid


import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import org.junit.Rule
import org.junit.Test
import org.junit.rules.RuleChain
import org.junit.runner.RunWith
import uk.co.sundroid.activity.MainActivity
import uk.co.sundroid.activity.data.DataGroup


@RunWith(AndroidJUnit4::class)
@LargeTest
class DaySummaryTest : AbstractDayFragmentTest() {

    private val scenarioRule = ActivityScenarioRule(MainActivity::class.java)

    @get:Rule
    val rules: RuleChain = RuleChain
            .outerRule(activityPrefsRule(DataGroup.DAY_SUMMARY))
            .around(scenarioRule)

    @Test
    fun testExpectedDataForEdinburgh() {
        setLocation(scenarioRule.scenario, EDINBURGH)
        setDateWithDatePicker(2020, 1, 10)
        verifyEvent("sunEvt0", "08:38", "130.4\u00b0")
        verifyEvent("sunEvt1", "16:01", "229.7\u00b0")
    }

    @Test
    fun testExpectedDataForTromso() {
        setLocation(scenarioRule.scenario, TROMSO)
        setDateWithDatePicker(2020, 1, 10)
        verifyEvent("sunSpecial", "SET ALL DAY")
        setDateWithDatePicker(2020, 4, 16)
        verifyEvent("sunEvt0", "04:36", "56.6\u00b0")
        verifyEvent("sunEvt1", "20:55", "304.2\u00b0")
        setDateWithDatePicker(2020, 6, 10)
        verifyEvent("sunSpecial", "RISEN ALL DAY")
    }

    @Test
    fun testExpectedDataForBrisbane() {
        setLocation(scenarioRule.scenario, BRISBANE)
        setDateWithDatePicker(2020, 1, 10)
        verifyEvent("sunEvt0", "05:01", "115.6\u00b0")
        verifyEvent("sunEvt1", "18:47", "244.5\u00b0")
    }

}
