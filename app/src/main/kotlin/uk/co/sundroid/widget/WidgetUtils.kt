package uk.co.sundroid.widget

import android.app.job.JobInfo
import android.app.job.JobScheduler
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetManager.EXTRA_APPWIDGET_ID
import android.content.ComponentName
import android.content.Context
import android.content.Context.JOB_SCHEDULER_SERVICE
import android.net.Uri
import android.os.Build
import android.os.PersistableBundle
import uk.co.sundroid.widget.service.EXTRA_OP
import uk.co.sundroid.widget.service.OP_TAP_REFRESH
import uk.co.sundroid.widget.service.WidgetUpdateService

fun getWidgetUri(scheme: String, widgetId: Int): Uri {
    return Uri.withAppendedPath(Uri.parse("$scheme://widget/id/"), widgetId.toString())
}

fun getWidgetInstance(context: Context, id: Int): AbstractWidget? {
    val manager = AppWidgetManager.getInstance(context)
    manager.getAppWidgetInfo(id)?.let {
        return AbstractWidget::class.java.classLoader!!
                .loadClass(it.provider.className)
                .getDeclaredConstructor()
                .newInstance() as AbstractWidget
    }
    return null
}

fun sendUpdate(context: Context, op: String, id: Int) {
    val extras = PersistableBundle()
    extras.putString(EXTRA_OP, op)
    extras.putInt(EXTRA_APPWIDGET_ID, id)
    val jobId = (31 * op.hashCode() + id) and Int.MAX_VALUE
    val builder = JobInfo.Builder(jobId, ComponentName(context, WidgetUpdateService::class.java))
            .setExtras(extras)
    if (op == OP_TAP_REFRESH || Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
        builder.setOverrideDeadline(1000)
    }
    val scheduler = context.getSystemService(JOB_SCHEDULER_SERVICE) as JobScheduler
    scheduler.schedule(builder.build())
}
