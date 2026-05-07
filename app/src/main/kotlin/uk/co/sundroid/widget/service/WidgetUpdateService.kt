package uk.co.sundroid.widget.service

import android.app.job.JobParameters
import android.app.job.JobService
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetManager.EXTRA_APPWIDGET_ID
import android.appwidget.AppWidgetManager.INVALID_APPWIDGET_ID
import android.content.ComponentName
import uk.co.sundroid.domain.LocationDetails
import uk.co.sundroid.util.dao.DatabaseHelper
import uk.co.sundroid.util.log.d
import uk.co.sundroid.util.log.e
import uk.co.sundroid.util.prefs.Prefs
import uk.co.sundroid.util.time.TimeZoneResolver
import uk.co.sundroid.widget.MoonPhaseWidget
import uk.co.sundroid.widget.MoonWidget
import uk.co.sundroid.widget.SunMoonWidget
import uk.co.sundroid.widget.SunWidget
import uk.co.sundroid.widget.getWidgetInstance
import java.util.Calendar

const val EXTRA_OP = "operation"

// Refresh and render are now equivalent: widgets render from fixed saved locations only.
const val OP_REFRESH = "REFRESH"
const val OP_TAP_REFRESH = "TAP_REFRESH"
const val OP_RENDER = "RENDER"

class WidgetUpdateService : JobService() {

    override fun onStartJob(params: JobParameters?): Boolean {
        params?.let {
            val widgetId = it.extras.getInt(EXTRA_APPWIDGET_ID, INVALID_APPWIDGET_ID)
            val operation = it.extras.getString(EXTRA_OP) ?: OP_RENDER
            d(TAG, "onStartJob $widgetId $operation")

            updateWidgets(getWidgetLocations(widgetId))
        }
        return false
    }

    override fun onStopJob(params: JobParameters?): Boolean {
        return false
    }

    private fun updateWidgets(locations: Map<Int, LocationDetails?>) {
        locations.entries.forEach { entry ->
            val id = entry.key
            val location = entry.value
            if (location == null) {
                showLocationError(id, "TAP TO CHOOSE LOCATION")
            } else {
                showData(id, location)
            }
        }
    }

    private fun showLocationError(widgetId: Int, message: String) {
        try {
            getWidgetInstance(this, widgetId)?.showError(this, widgetId, message)
        } catch (e: Exception) {
            e(TAG, "Failed to show error message for widget $widgetId", e)
        }
    }

    private fun showData(widgetId: Int, location: LocationDetails) {
        d(TAG, "showData: widgetId=$widgetId")

        location.timeZone = location.timeZone ?: TimeZoneResolver.getTimeZone(null)
        val localCalendar = Calendar.getInstance()
        val calendar = Calendar.getInstance(location.timeZone!!.zone)
        calendar[localCalendar[Calendar.YEAR], localCalendar[Calendar.MONTH], localCalendar[Calendar.DAY_OF_MONTH], 0, 0] = 0
        calendar[Calendar.MILLISECOND] = 0

        try {
            getWidgetInstance(this, widgetId)?.showData(this, widgetId, location, calendar)
        } catch (e: Exception) {
            e(TAG, "Failed to show data for widget $widgetId", e)
        }
    }

    private fun getAllWidgetIds(): List<Int> {
        val appWidgetManager = AppWidgetManager.getInstance(applicationContext)
        return buildList {
            addAll(appWidgetManager.getAppWidgetIds(ComponentName(applicationContext, SunWidget::class.java)).asList())
            addAll(appWidgetManager.getAppWidgetIds(ComponentName(applicationContext, MoonWidget::class.java)).asList())
            addAll(appWidgetManager.getAppWidgetIds(ComponentName(applicationContext, MoonPhaseWidget::class.java)).asList())
            addAll(appWidgetManager.getAppWidgetIds(ComponentName(applicationContext, SunMoonWidget::class.java)).asList())
        }
    }

    private fun getWidgetLocations(widgetId: Int): Map<Int, LocationDetails?> {
        DatabaseHelper(applicationContext).use { db ->
            val ids = if (widgetId == INVALID_APPWIDGET_ID) getAllWidgetIds() else listOf(widgetId)
            val cachedLegacyLocation = Prefs.getWidgetLocation(applicationContext)
            return ids.associateWith { id ->
                db.getWidgetLocation(id) ?: cachedLegacyLocation?.also {
                    it.timeZone = it.timeZone ?: TimeZoneResolver.getTimeZone(null)
                    db.setWidgetLocation(id, it)
                }
            }
        }
    }

    companion object {
        private val TAG = WidgetUpdateService::class.java.simpleName
    }
}
