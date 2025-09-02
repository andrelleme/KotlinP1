package com.example.flagquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_results)

        val playerName = intent.getStringExtra("player_name") ?: "Player"
        val score = intent.getIntExtra("score", 0)
        val summary = intent.getStringArrayListExtra("summary") ?: arrayListOf()

        val tvPlayer: TextView = findViewById(R.id.tvPlayer)
        val tvScore: TextView = findViewById(R.id.tvScore)
        val tvSummary: TextView = findViewById(R.id.tvSummary)
        val btnPlayAgain: Button = findViewById(R.id.btnPlayAgain)

        tvPlayer.text = "Player: $playerName"
        tvScore.text = "Score: $score"
        tvSummary.text = summary.joinToString(separator = "\n")

        btnPlayAgain.setOnClickListener {
            val intent = Intent(this, WelcomeActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }
    }
}
