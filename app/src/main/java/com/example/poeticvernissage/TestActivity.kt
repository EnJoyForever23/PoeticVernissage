package com.example.poeticvernissage

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.children


class TestActivity : AppCompatActivity() {

    private lateinit var tvQuestionNumber: TextView
    private lateinit var ivQuestionImage: ImageView
    private lateinit var tvQuestionText: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var btnNext: Button

    private var currentQuestionIndex = 0
    private lateinit var questions: List<Question>
    private val userAnswers = mutableListOf<String>()
    private var totalQuestions = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_test)

        tvQuestionNumber = findViewById(R.id.tvQuestionNumber)
        ivQuestionImage = findViewById(R.id.ivQuestionImage)
        tvQuestionText = findViewById(R.id.tvQuestionText)
        radioGroup = findViewById(R.id.radioGroupOptions)
        btnNext = findViewById(R.id.btnNext)

        val testType = intent.getIntExtra("TEST_TYPE", 0)
        questions = when (testType) {
            2 -> QuestionRepository.getArtistQuestions()
            3 -> QuestionRepository.getPoetQuestions()
            else -> emptyList()
        }

        if (questions.isEmpty()) {
            finish()
            return
        }

        totalQuestions = questions.size
        showQuestion(currentQuestionIndex)

        btnNext.setOnClickListener {
            val selectedRadioButtonId = radioGroup.checkedRadioButtonId
            if (selectedRadioButtonId == -1) {
                Toast.makeText(this, "Выберите ответ", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val selectedAnswer = findViewById<RadioButton>(selectedRadioButtonId).text.toString()
            userAnswers.add(selectedAnswer)

            if (currentQuestionIndex + 1 < totalQuestions) {
                currentQuestionIndex++
                showQuestion(currentQuestionIndex)
            } else {
                showResult()
            }
        }
    }

    private fun showQuestion(index: Int) {
        val q = questions[index]
        tvQuestionNumber.text = "Вопрос ${index + 1} / $totalQuestions"
        tvQuestionText.text = q.text
        if (q.imageResId != null) {
            ivQuestionImage.setImageResource(q.imageResId)
            ivQuestionImage.visibility = android.view.View.VISIBLE
        } else {
            ivQuestionImage.visibility = android.view.View.GONE
        }

        radioGroup.removeAllViews()
        for (option in q.options) {
            val radioButton = RadioButton(this)
            radioButton.text = option
            // Цвет будет автоматически подстраиваться под тему
            // Если всё равно плохо видно, разблокируйте следующую строку:
            // radioButton.setTextColor(ContextCompat.getColor(this, android.R.color.primary_text_dark))
            radioButton.layoutParams = RadioGroup.LayoutParams(
                RadioGroup.LayoutParams.MATCH_PARENT,
                RadioGroup.LayoutParams.WRAP_CONTENT
            )
            radioGroup.addView(radioButton)
        }
        radioGroup.clearCheck()
    }

    private fun showResult() {
        var correct = 0
        for (i in questions.indices) {
            if (questions[i].correctAnswer == userAnswers[i]) correct++
        }
        val percent = (correct.toDouble() / totalQuestions) * 100
        val message = "Правильных ответов: $correct из $totalQuestions\nПроцент: ${String.format("%.1f", percent)}%"

        AlertDialog.Builder(this)
            .setTitle("Результат")
            .setMessage(message)
            .setPositiveButton("Завершить") { _, _ ->
                finish()
            }
            .setCancelable(false)
            .show()
    }
}