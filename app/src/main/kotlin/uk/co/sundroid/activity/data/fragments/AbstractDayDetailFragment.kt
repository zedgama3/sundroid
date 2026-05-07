package uk.co.sundroid.activity.data.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

abstract class AbstractDayDetailFragment : AbstractDataFragment() {

    protected abstract val layout: Int

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        parentFragmentManager.setFragmentResultListener(UPDATE_REQUEST, this) { _, _ ->
            update()
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View? {
        return inflater.inflate(layout, container, false)
    }

    override fun onResume() {
        super.onResume()
        update()
    }

    override fun update(dateChanged: Boolean, timeChanged: Boolean) {
        val view = view
        if (isSafe && view != null) {
            updateData(view)
        }
    }

    protected abstract fun updateData(view: View)

    companion object {
        const val UPDATE_REQUEST = "day_detail_update"
    }

}
