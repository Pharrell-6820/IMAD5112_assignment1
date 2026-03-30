package com.example.icetask_12_activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val getStartedButton: Button = findViewById(R.id.btnGetStarted)

        getStartedButton.setOnClickListener {
            // Create an Intent to move from WelcomeActivity to MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            // Optional: close WelcomeActivity so user can't go back to it
            finish()
        }
    }
}