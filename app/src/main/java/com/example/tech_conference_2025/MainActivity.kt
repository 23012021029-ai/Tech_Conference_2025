package com.example.tech_conference_2025

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var btnFilterAll: Button
    private lateinit var btnFilterKeynote: Button
    private lateinit var btnFilterWorkshop: Button
    private lateinit var btnFilterNetworking: Button
    private lateinit var scheduleContainer: LinearLayout
    private lateinit var btnBuyTickets: Button
    private lateinit var btnCalendar: Button

    private var selectedFilter = "ALL"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initializeViews()
        setupFilterButtons()
        setupActionButtons()
    }

    private fun initializeViews() {
        btnFilterAll = findViewById(R.id.btnFilterAll)
        btnFilterKeynote = findViewById(R.id.btnFilterKeynote)
        btnFilterWorkshop = findViewById(R.id.btnFilterWorkshop)
        btnFilterNetworking = findViewById(R.id.btnFilterNetworking)
        scheduleContainer = findViewById(R.id.scheduleContainer)
        btnBuyTickets = findViewById(R.id.btnBuyTickets)
        btnCalendar = findViewById(R.id.btnCalendar)
    }

    private fun setupFilterButtons() {
        btnFilterAll.setOnClickListener { selectFilter("ALL", btnFilterAll) }
        btnFilterKeynote.setOnClickListener { selectFilter("KEYNOTE", btnFilterKeynote) }
        btnFilterWorkshop.setOnClickListener { selectFilter("WORKSHOP", btnFilterWorkshop) }
        btnFilterNetworking.setOnClickListener { selectFilter("NETWORKING", btnFilterNetworking) }
    }

    private fun selectFilter(filter: String, selectedButton: Button) {
        selectedFilter = filter

        // Reset all buttons
        resetFilterButtons()

        // Set selected button style
        selectedButton.setBackgroundResource(R.drawable.filter_selected)
        selectedButton.setTextColor(ContextCompat.getColor(this, R.color.white))

        // Filter schedule items
        filterScheduleItems(filter)
    }

    private fun resetFilterButtons() {
        val buttons = listOf(btnFilterAll, btnFilterKeynote, btnFilterWorkshop, btnFilterNetworking)
        buttons.forEach { button ->
            button.setBackgroundResource(R.drawable.filter_unselected)
            button.setTextColor(ContextCompat.getColor(this, R.color.grey_dark))
        }
    }

    private fun filterScheduleItems(filter: String) {
        for (i in 0 until scheduleContainer.childCount) {
            val scheduleItem = scheduleContainer.getChildAt(i) as? LinearLayout
            scheduleItem?.let { item ->
                // Find the category text view (second TextView in the nested LinearLayout)
                val nestedLayout = item.getChildAt(1) as? LinearLayout
                val categoryTextView = nestedLayout?.getChildAt(1) as? TextView
                val category = categoryTextView?.text?.toString() ?: ""

                // Show/hide based on filter
                if (filter == "ALL" || category == filter) {
                    item.visibility = View.VISIBLE
                } else {
                    item.visibility = View.GONE
                }
            }
        }
    }

    private fun setupActionButtons() {
        btnBuyTickets.setOnClickListener {
            Toast.makeText(this, "Buy Tickets clicked", Toast.LENGTH_SHORT).show()
        }

        btnCalendar.setOnClickListener {
            Toast.makeText(this, "Calendar clicked", Toast.LENGTH_SHORT).show()
        }
    }
}