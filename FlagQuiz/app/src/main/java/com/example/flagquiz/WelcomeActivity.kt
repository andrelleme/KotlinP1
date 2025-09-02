package com.example.flagquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val etName: EditText = findViewById(R.id.etName)
        val btnStart: Button = findViewById(R.id.btnStart)

        btnStart.setOnClickListener {
            val name = etName.text?.toString()?.trim().orEmpty()
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("player_name", name.ifEmpty { "Player" })
            startActivity(intent)
        }
    }
}
