package com.example.poeticvernissage

data class Question(
    val text: String,               // текст вопроса
    val options: List<String>,      // варианты ответов
    val correctAnswer: String,      // правильный ответ (текст)
    val imageResId: Int? = null     // для картин (опционально)
)