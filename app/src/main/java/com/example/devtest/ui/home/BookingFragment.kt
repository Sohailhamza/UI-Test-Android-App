package com.example.devtest.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.devtest.R

class BookingFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        return inflater.inflate(R.layout.fragment_booking, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val btnUpdate = view.findViewById<Button>(R.id.btnUpdateAvailability)

        btnUpdate?.setOnClickListener {
            Toast.makeText(requireContext(), "Availability Updated Successfully!", Toast.LENGTH_SHORT).show()
        }
    }
}