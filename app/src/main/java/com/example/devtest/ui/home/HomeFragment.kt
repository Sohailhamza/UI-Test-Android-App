package com.example.devtest.ui.home

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.devtest.R
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import androidx.core.graphics.toColorInt

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupChart(view)
    }

    private fun setupChart(view: View) {
        val lineChart = view.findViewById<LineChart>(R.id.lineChart)

        // Dummy Data
        val entries = ArrayList<Entry>()
        entries.add(Entry(0f, 5f))   // Mon
        entries.add(Entry(1f, 12f))  // Tue
        entries.add(Entry(2f, 30f))  // Wed
        entries.add(Entry(3f, 45f))  // Thurs
        entries.add(Entry(4f, 60f))  // Fri
        entries.add(Entry(5f, 65f))  // Sat
        entries.add(Entry(6f, 85f))  // Sun

        val dataSet = LineDataSet(entries, "Revenue")

        // Styling
        dataSet.color = "#FFC0CB".toColorInt()
        dataSet.setCircleColor("#FFC0CB".toColorInt())
        dataSet.lineWidth = 3f
        dataSet.circleRadius = 5f
        dataSet.setDrawCircleHole(false)
        dataSet.mode = LineDataSet.Mode.CUBIC_BEZIER // Smooth curves
        dataSet.setDrawValues(false) // Hide numbers on top of dots

        // Fill Area
        dataSet.setDrawFilled(true)
        dataSet.fillColor = Color.parseColor("#FFF0F2")

        val lineData = LineData(dataSet)
        lineChart.data = lineData

        // Chart General Settings
        lineChart.description.isEnabled = false
        lineChart.legend.isEnabled = false
        lineChart.setTouchEnabled(true)
        lineChart.setScaleEnabled(false)
        lineChart.setPinchZoom(false)

        // Axis Styling (Hide grid lines like Figma)
        val xAxis = lineChart.xAxis
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.setDrawGridLines(false)
        xAxis.setDrawAxisLine(true)
        xAxis.granularity = 1f

        val leftAxis = lineChart.axisLeft
        leftAxis.setDrawGridLines(true)
        leftAxis.setDrawAxisLine(false)
        leftAxis.gridColor = Color.LTGRAY

        lineChart.axisRight.isEnabled = false

        lineChart.animateY(1000)
        lineChart.invalidate()
    }
}