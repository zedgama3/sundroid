package uk.co.sundroid.activity.data.fragments.dialogs.date

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment
import uk.co.sundroid.databinding.DialogYearpickerBinding
import uk.co.sundroid.util.astro.YearData
import java.util.*
import java.util.Calendar.*

class YearPickerFragment : DialogFragment() {

    private var calendar: Calendar = getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        restore(arguments)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        save(calendar, outState)
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        restore(savedInstanceState)

        val view = DialogYearpickerBinding.inflate(layoutInflater)

        view.yearPicker.apply {
            minValue = YearData.MIN_YEAR
            maxValue = YearData.MAX_YEAR
            wrapSelectorWheel = false
            value = calendar.get(YEAR)
            setOnValueChangedListener { _, _, year -> calendar.set(YEAR, year) }
        }

        return AlertDialog.Builder(activity).apply {
            setView(view.root)
            setTitle("Set year")
            setPositiveButton("Set") { _, _ -> set(calendar) }
            setNeutralButton("This year") { _, _ -> set(getInstance()) }
            setNegativeButton("Cancel", null)
        }.create()
    }

    private fun set(calendar: Calendar) {
        parentFragmentManager.setFragmentResult(REQUEST_KEY, Bundle().apply {
            putInt(ARG_YEAR, calendar.get(YEAR))
        })
    }

    private fun restore(bundle: Bundle?) {
        if (bundle != null) {
            val ymd = bundle.getIntArray("ymd")
            val tz = bundle.getString("tz")
            if (ymd != null && tz != null) {
                calendar.timeZone = TimeZone.getTimeZone(tz)
                calendar.set(ymd[0], ymd[1], ymd[2])
            }
        }
    }

    companion object {
        const val REQUEST_KEY = "uk.co.sundroid.YEAR_PICKED"
        const val ARG_YEAR = "year"

        fun newInstance(calendar: Calendar): YearPickerFragment {
            return YearPickerFragment().apply {
                arguments = save(calendar)
            }
        }

        private fun save(calendar: Calendar, bundle: Bundle? = Bundle()): Bundle? {
            return bundle?.apply {
                putIntArray("ymd", intArrayOf(calendar.get(YEAR), calendar.get(MONTH), calendar.get(DAY_OF_MONTH)))
                putString("tz", calendar.timeZone.id)
            }
        }
    }

}
