package com.example.homework_lesson15_3

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val buttonToDetails = view.findViewById<Button>(R.id.button_to_details)
        val buttonToViewPager = view.findViewById<Button>(R.id.button_to_view_pager)
        val editText = view.findViewById<EditText>(R.id.edit_text_message)

        buttonToDetails?.setOnClickListener {
            val message = editText?.text?.toString() ?: "Hello from HomeFragment!"


            val action = HomeFragmentDirections.actionHomeFragmentToDetailsFragment(message)
            findNavController().navigate(action)
        }

        buttonToViewPager?.setOnClickListener {

            val action = HomeFragmentDirections.actionHomeFragmentToViewPagerFragment()
            findNavController().navigate(action)
        }
    }
}