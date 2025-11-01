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

        val button = view.findViewById<Button>(R.id.button_to_details)
        val editText = view.findViewById<EditText>(R.id.edit_text_message)

        button?.setOnClickListener {
            val message = editText?.text?.toString() ?: ""


            val action = HomeFragmentDirections.toDetails(message)
            findNavController().navigate(action)
        }
    }
}