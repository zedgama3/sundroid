package uk.co.sundroid.widget.config

import android.os.Bundle
import android.view.View
import uk.co.sundroid.util.prefs.Prefs

class MoonWidgetConfigActivity : AbstractWidgetConfigurationActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b.header.text = "Moon Widget"
        b.intro.text = "This widget displays moonrise and moonset times for a saved location, updated every 2 hours. Open the app, choose a location, tap the star icon to save it, then select it below."
        b.boxOpacity.visibility = View.VISIBLE
        b.boxOpacitySeek.progress = Prefs.widgetBoxShadowOpacity(this, rnc.widgetId)
        b.boxOpacitySeek.setOnSeekBarChangeListener(this)
        setContentView(b.root)
    }

}
