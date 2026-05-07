package uk.co.sundroid.widget.options

import android.app.AlertDialog
import android.appwidget.AppWidgetManager.EXTRA_APPWIDGET_ID
import android.appwidget.AppWidgetManager.INVALID_APPWIDGET_ID
import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_CLEAR_TOP
import android.content.Intent.FLAG_ACTIVITY_NEW_TASK
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import uk.co.sundroid.activity.MainActivity
import uk.co.sundroid.util.dao.DatabaseHelper
import uk.co.sundroid.widget.sendUpdate
import uk.co.sundroid.widget.service.OP_TAP_REFRESH
import java.util.*

abstract class AbstractWidgetOptionsActivity : ComponentActivity() {

    protected abstract val configClass: Class<*>
    protected abstract val name: String

    private var widgetId = 0

    public override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                finish()
            }
        })

        if (savedInstanceState != null) {
            widgetId = savedInstanceState.getInt(STATE_WIDGET_ID, INVALID_APPWIDGET_ID)
        } else if (intent.hasExtra(EXTRA_APPWIDGET_ID)) {
            widgetId = intent.getIntExtra(EXTRA_APPWIDGET_ID, INVALID_APPWIDGET_ID)
        }

        // Widgets now require saved locations. Unconfigured legacy widgets go straight to setup.
        if (isUnconfiguredWidget(widgetId)) {
            openConfig()
            finish()
            return
        }

        val items: MutableList<CharSequence> = ArrayList()
        items.add("Settings")
        items.add("Refresh")
        items.add("Open Sundroid")
        val builder = AlertDialog.Builder(this)
        builder.setTitle(name)
        builder.setItems(items.toTypedArray()) { _, item ->
            when (item) {
                0 -> openConfig()
                1 -> sendUpdate(this, OP_TAP_REFRESH, widgetId)
                else -> openApp()
            }
            finish()
        }
        builder.setOnCancelListener { finish() }
        builder.show()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(STATE_WIDGET_ID, widgetId)
    }

    private fun openApp() {
        val intent = Intent(applicationContext, MainActivity::class.java)
        intent.addFlags(FLAG_ACTIVITY_NEW_TASK)
        intent.addFlags(FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
    }

    private fun openConfig() {
        val intent = Intent(applicationContext, configClass)
        intent.putExtra(EXTRA_APPWIDGET_ID, widgetId)
        intent.addFlags(FLAG_ACTIVITY_NEW_TASK)
        intent.addFlags(FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
    }

    private fun isUnconfiguredWidget(widgetId: Int): Boolean {
        DatabaseHelper(this).use { db ->
            return db.getWidgetLocation(widgetId) == null
        }
    }

    companion object {
        private const val STATE_WIDGET_ID = "widgetId"
    }

}
