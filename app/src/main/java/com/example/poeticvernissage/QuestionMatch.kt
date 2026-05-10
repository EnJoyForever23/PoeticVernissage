package com.example.poeticvernissage

data class QuestionMatch(
    val title: String,               // например "Раунд 1" или "Вопрос 1"
    val pairs: List<MatchPair>       // список пар (обычно 3 шт.)
)