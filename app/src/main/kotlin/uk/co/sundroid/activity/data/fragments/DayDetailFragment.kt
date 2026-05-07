package uk.co.sundroid.activity.data.fragments

import androidx.fragment.app.Fragment
import android.os.Bundle
import android.view.View
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import uk.co.sundroid.R
import uk.co.sundroid.activity.MainActivity
import uk.co.sundroid.activity.data.fragments.dialogs.settings.DayEventsPickerFragment

class DayDetailFragment : AbstractDayFragment() {

    override val layout: Int
        get() = R.layout.frag_data_daydetail

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val viewPager = view.findViewById(R.id.viewPager) as ViewPager2
        val adapter = DayDetailTabsAdapter(this)
        viewPager.adapter = adapter
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                if (position == 3) {
                    (activity as MainActivity).setViewConfigurationCallback({ DayEventsPickerFragment.show(this@DayDetailFragment) })
                } else {
                    (activity as MainActivity).setViewConfigurationCallback(null)
                }
            }
        })
        val tabLayout = view.findViewById(R.id.tabLayout) as TabLayout
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = adapter.getPageTitle(position)
        }.attach()
    }

    override fun onResume() {
        super.onResume()
        (activity as MainActivity).setToolbarSubtitle(R.string.data_detail_title)
    }

    override fun updateData(view: View) {
        childFragmentManager.setFragmentResult(AbstractDayDetailFragment.UPDATE_REQUEST, Bundle.EMPTY)
    }

    class DayDetailTabsAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
        override fun getItemCount(): Int {
            return 4
        }

        fun getPageTitle(position: Int): CharSequence {
            return when (position) {
                1 -> "Moon"
                2 -> "Planets"
                3 -> "Events"
                else -> "Sun"
            }
        }

        override fun createFragment(position: Int): Fragment {
            return when(position) {
                1 -> DayDetailMoonFragment()
                2 -> DayDetailPlanetsFragment()
                3 -> DayDetailEventsFragment()
                else -> DayDetailSunFragment()
            }
        }
    }
}
