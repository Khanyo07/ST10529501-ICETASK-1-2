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
                    if(hour != null)
                        val suggestion = tvSuggestion(hour)
                    suggestionText.text = suggestion
                } else{
                    suggestionText.text = "Please enter a valid hour bettween 0 & 23"
                }
            }else

            {
                suggestionText.text = "Please select a time"
        }
        }

    }
}