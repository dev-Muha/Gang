package com.example.gang

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var score = 0
    private lateinit var scoreText: TextView
    private lateinit var tapButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        scoreText = findViewById(R.id.scoreText)
        tapButton = findViewById(R.id.tapButton)

        updateScore()
        tapButton.setOnClickListener {
            score++
            updateScore()
        }
    }

    private fun updateScore() {
        scoreText.text = "Score: $score"
    }
}
