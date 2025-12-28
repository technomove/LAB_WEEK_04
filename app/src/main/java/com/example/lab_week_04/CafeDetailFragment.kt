package com.example.lab_week_04

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class CafeDetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_cafe_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val position = arguments?.getInt("POSITION", 0) ?: 0
        val textCafe = view.findViewById<TextView>(R.id.text_cafe)

        textCafe.text = when (position) {
            0 -> getString(R.string.starbucks_title)
            1 -> getString(R.string.janjijiwa_title)
            else -> getString(R.string.kopikenangan_title)
        }
    }
}
