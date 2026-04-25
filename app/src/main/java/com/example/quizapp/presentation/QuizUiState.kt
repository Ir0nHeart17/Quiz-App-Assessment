package com.example.quizapp.presentation

import com.example.quizapp.domian.model.Question

data class QuizUiState(
    val questions: List<Question> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswer: String? = null,
    val isAnswerRevealed: Boolean = false,
    val score: Int = 0,
    val isQuizComplete: Boolean = false,
    val isLoading: Boolean = true,
    val isQuizStarted: Boolean = false
)
