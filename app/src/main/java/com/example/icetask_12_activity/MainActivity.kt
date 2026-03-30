package com.example.icetask_12_activity

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val timeInput = findViewById<EditText>(R.id.timeInput)
        val suggestionText = findViewById<TextView>(R.id.suggestionText)
        val getSuggestionButton = findViewById<Button>(R.id.getSuggestionButton)
        val resetButton = findViewById<Button>(R.id.resetButton)

        getSuggestionButton.setOnClickListener {
            val timeOfDay = timeInput.text.toString().trim()
            val suggestion = when (timeOfDay.lowercase()) {
                "morning" -> "Send a 'Goodmorning' text to a family member."
                "mid-morning" -> "Reach out to a colleague with a quick 'Thank you.'"
                "afternoon" -> "Share a funny meme or interesting link with a friend."
                "Afternoon Snack Time" -> "Send a quick 'thinking of you' message."
                "Dinner" -> "Call a friend or relative for a 5-minutes catch-up."
                "After Dinner" -> "Leave a thoughtful comment on a friends post."
                else -> "Please enter a valid time of day like 'Morning' or 'Evening'."
            }
            suggestionText.text = suggestion
        }

        resetButton.setOnClickListener {
            timeInput.text.clear()
            suggestionText.text = ""
        }
    }
}