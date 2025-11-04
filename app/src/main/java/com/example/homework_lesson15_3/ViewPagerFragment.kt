package com.example.homework_lesson15_3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2

class ViewPagerFragment : Fragment(R.layout.fragment_view_pager) {

    private lateinit var viewPager: ViewPager2
    private lateinit var addButton: Button
    private val fragmentList = mutableListOf<Fragment>()
    private lateinit var adapter: DynamicFragmentAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewPager = view.findViewById(R.id.viewPager2)
        addButton = view.findViewById(R.id.add_fragment_button)


        adapter = DynamicFragmentAdapter(this)
        viewPager.adapter = adapter


        addNewFragment()

        addButton.setOnClickListener {
            addNewFragment()
        }
    }

    private fun addNewFragment() {
        val fragmentNumber = fragmentList.size + 1
        val newFragment = DynamicFragment.newInstance("Dynamic Fragment #$fragmentNumber")
        fragmentList.add(newFragment)
        adapter.updateFragments(fragmentList)


        viewPager.setCurrentItem(fragmentList.size - 1, true)
    }


    private inner class DynamicFragmentAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

        private var fragments: List<Fragment> = emptyList()

        fun updateFragments(newFragments: List<Fragment>) {
            fragments = newFragments.toList()
            notifyDataSetChanged()
        }

        override fun getItemCount(): Int = fragments.size

        override fun createFragment(position: Int): Fragment = fragments[position]
    }
}