package uk.co.sundroid.activity.data.fragments

import android.os.Bundle
import android.view.GestureDetector
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import uk.co.sundroid.R
import uk.co.sundroid.activity.Page
import uk.co.sundroid.activity.data.fragments.dialogs.date.MonthPickerFragment
import uk.co.sundroid.databinding.IncMonthbarBinding
import uk.co.sundroid.util.view.ButtonDragGestureDetector
import uk.co.sundroid.util.view.ButtonDragGestureDetector.ButtonDragGestureDetectorListener
import java.text.SimpleDateFormat
import java.util.*
import java.util.Calendar.*

abstract class AbstractMonthFragment<T> : AbstractDataFragment() {

    private val monthFormat = SimpleDateFormat("MMMM yyyy", Locale.US)
    private var monthBinding: IncMonthbarBinding? = null

    protected abstract val layout: Int

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View? {
        return inflater.inflate(layout, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        monthBinding = IncMonthbarBinding.bind(view.findViewById(R.id.incMonthBar))
        parentFragmentManager.setFragmentResultListener(MonthPickerFragment.REQUEST_KEY, viewLifecycleOwner) { _, bundle ->
            calendarSet(
                    bundle.getInt(MonthPickerFragment.ARG_YEAR),
                    bundle.getInt(MonthPickerFragment.ARG_MONTH),
                    getDateCalendar().get(DAY_OF_MONTH)
            )
        }
        initGestures()
        updateMonth()
        updateData(view)
    }

    override fun onDestroyView() {
        monthBinding = null
        super.onDestroyView()
    }

    override fun update(dateChanged: Boolean, timeChanged: Boolean) {
        val view = view
        if (isSafe && view != null) {
            initGestures()
            updateMonth()
            updateData(view)
        }
    }

    private fun initGestures() {
        val monthListener = object : ButtonDragGestureDetectorListener {
            override fun onButtonDragUp() = calendarDiff(YEAR, -1)
            override fun onButtonDragDown() = calendarDiff(YEAR, 1)
            override fun onButtonDragLeft() = calendarDiff(MONTH, -1)
            override fun onButtonDragRight() = calendarDiff(MONTH, 1)
        }
        val monthDetector = GestureDetector(requireContext(), ButtonDragGestureDetector(monthListener, requireContext()))

        val b = monthBinding ?: return
        b.monthPrev.setOnClickListener { calendarDiff(MONTH, -1) }
        b.monthNext.setOnClickListener { calendarDiff(MONTH, 1) }
        zoneBinding()?.root?.setOnClickListener { setPage(Page.TIME_ZONE) }
        b.monthButton.setOnClickListener { showMonthPicker() }
        b.monthButton.setOnTouchListener { _, event -> monthDetector.onTouchEvent(event) }
    }

    private fun updateMonth() {
        updateTimeZone()
        val calendar = getDateCalendar()
        monthFormat.timeZone = calendar.timeZone
        monthBinding?.month?.text = monthFormat.format(Date(calendar.timeInMillis))
    }

    private fun showMonthPicker() {
        val monthPickerFragment = MonthPickerFragment.newInstance(getDateCalendar())
        monthPickerFragment.show(parentFragmentManager, "monthPicker")
    }

    protected abstract fun updateData(view: View)

}
