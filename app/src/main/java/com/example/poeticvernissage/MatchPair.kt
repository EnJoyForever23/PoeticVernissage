package com.example.poeticvernissage

data class MatchPair(
    val leftText: String,   // текст стихотворения (или автор+название)
    val rightImageRes: Int, // идентификатор ресурса картины (например, R.drawable.tasso)
    val pairId: Int         // уникальный идентификатор пары (1,2,3...) внутри вопроса
)