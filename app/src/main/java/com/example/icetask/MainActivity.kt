package com.example.icetask

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val getStartedButton = findViewById<Button>(R.id.button)
        getStartedButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            val hourInput = findViewById<EditText>(R.id.getHour)
            val suggestButton = findViewById<Button>(R.id.btnSuggest)
            val suggestionText = findViewById<TextView>(R.id.tvSuggestion)

            suggestButton.setOnClickListener {
                val hourText = hourInput.text.toString()
                if (hourText.isNotEmpty()){
                    val hour = hourText.toIntOrNull()
                    if(hour != null && hour in 20..23)
                        val suggestion = getSuggestionForHour(hour)
                    suggestionText.text = suggestion
                } else{
                    suggestionText.text = "Please enter a valid hour bettween 0 & 23"
                }
            }else

            {
                suggestionText.text = "Please enter an hour."

        }

        }

    }
    private fun getSuggestionForHour(hour : Int) : String {
        return when (when)
        {
           in 5..8->  "Morning peak: plan your day."
            in 9..11 -> " Deep work: Tackle difficult subjects."
            12, 13 -> "🍽️ Lunch break: Light reading or organise your workspace."
            in 14..16 -> "✍ Afternoon: Practice problems or write essays."
            in 17..19 -> "🏋 Evening: Exercise, then review what you learned."
            in 20..22 -> " Night: Summarise the day, plan tomorrow."
            in 23..24, 0..4 -> " Rest time! Get some sleep for better focus."
            else -> "Invalid time."

        }
    }
}