package com.example.homework_lesson15_3

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs

class DetailsFragment : Fragment(R.layout.fragment_details) {


    private val args: DetailsFragmentArgs by navArgs()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val textView = view.findViewById<TextView>(R.id.text_view_message)
        textView?.text = args.message

        val button = view.findViewById<Button>(R.id.button_to_settings)
        button?.setOnClickListener {

            val action = DetailsFragmentDirections.actionDetailsFragmentToSettingsFragment()
            findNavController().navigate(action)
        }
    }
}