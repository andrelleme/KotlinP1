package com.example.flagquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.Normalizer
import kotlin.random.Random

data class Flag(val country: String, val resId: Int)

class QuizActivity : AppCompatActivity() {

    private lateinit var imgFlag: ImageView
    private lateinit var tvProgress: TextView
    private lateinit var etAnswer: EditText
    private lateinit var tvFeedback: TextView
    private lateinit var btnSubmit: Button
    private lateinit var btnNext: Button

    private lateinit var playerName: String
    private lateinit var flagPool: List<Flag>
    private lateinit var gameFlags: MutableList<Flag>
    private var currentIndex = 0
    private var score = 0
    private val summary = arrayListOf<String>()
    private var answered = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        playerName = intent.getStringExtra("player_name") ?: "Player"

        imgFlag = findViewById(R.id.imgFlag)
        tvProgress = findViewById(R.id.tvProgress)
        etAnswer = findViewById(R.id.etAnswer)
        tvFeedback = findViewById(R.id.tvFeedback)
        btnSubmit = findViewById(R.id.btnSubmit)
        btnNext = findViewById(R.id.btnNext)

        flagPool = listOf(
            Flag("brazil", R.drawable.flag_brazil),
            Flag("japan", R.drawable.flag_japan),
            Flag("usa", R.drawable.flag_usa),
            Flag("france", R.drawable.flag_france),
            Flag("germany", R.drawable.flag_germany),
            Flag("italy", R.drawable.flag_italy),
            Flag("spain", R.drawable.flag_spain),
            Flag("canada", R.drawable.flag_canada),
            Flag("china", R.drawable.flag_china),
            Flag("india", R.drawable.flag_india),
        )

        gameFlags = flagPool.shuffled(Random(System.currentTimeMillis())).take(5).toMutableList()
        currentIndex = 0
        score = 0
        summary.clear()

        showQuestion()

        btnSubmit.setOnClickListener {
            if (!answered) checkAnswer()
        }

        btnNext.setOnClickListener {
            if (!answered) return@setOnClickListener
            currentIndex++
            if (currentIndex >= gameFlags.size) {
                val intent = Intent(this, ResultsActivity::class.java)
                intent.putExtra("player_name", playerName)
                intent.putExtra("score", score)
                intent.putStringArrayListExtra("summary", summary)
                startActivity(intent)
                finish()
            } else {
                showQuestion()
            }
        }
    }

    private fun showQuestion() {
        val q = gameFlags[currentIndex]
        imgFlag.setImageResource(q.resId)
        tvProgress.text = "Question ${currentIndex + 1} of ${gameFlags.size}"
        etAnswer.setText("")
        tvFeedback.text = ""
        answered = false
    }

    private fun normalize(text: String): String {
        val n = Normalizer.normalize(text.lowercase().trim(), Normalizer.Form.NFD)
        return n.replace("\\p{InCombiningDiacriticalMarks}+".toRegex(), "")
    }

    private fun checkAnswer() {
        val q = gameFlags[currentIndex]
        val user = normalize(etAnswer.text?.toString() ?: "")
        val expected = normalize(q.country)

        if (user.isNotEmpty() && (user == expected || user.contains(expected) || expected.contains(user))) {
            score += 20
            tvFeedback.text = "Correct!"
            summary.add("${currentIndex + 1}. ${q.country} — Correct")
        } else {
            tvFeedback.text = "Incorrect. The correct answer is ${q.country.capitalize()}"
            summary.add("${currentIndex + 1}. ${q.country} — Incorrect")
        }
        answered = true
    }
}
