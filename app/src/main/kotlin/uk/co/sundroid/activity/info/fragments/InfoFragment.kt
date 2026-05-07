package uk.co.sundroid.activity.info.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import uk.co.sundroid.AbstractFragment
import uk.co.sundroid.activity.MainActivity
import uk.co.sundroid.databinding.FragInfoBinding
import com.google.android.material.tabs.TabLayoutMediator

class InfoFragment : AbstractFragment() {

    private lateinit var b: FragInfoBinding

    override fun onResume() {
        super.onResume()
        (activity as MainActivity).apply {
            setToolbarTitle("Help")
            setToolbarSubtitle(null)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View {
        b = FragInfoBinding.inflate(inflater)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = InfoTabsAdapter(this)
        b.viewPager.adapter = adapter
        TabLayoutMediator(b.tabLayout, b.viewPager) { tab, position ->
            tab.text = adapter.getPageTitle(position)
        }.attach()
    }

    class InfoTabsAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
        override fun getItemCount(): Int {
            return 2
        }

        fun getPageTitle(position: Int): CharSequence {
            return when (position) {
                1 -> "Glossary"
                else -> "Guide"
            }
        }

        override fun createFragment(position: Int): Fragment {
            return when(position) {
                1 -> InfoGlossaryFragment()
                else -> InfoGuideFragment()
            }
        }
    }

}
