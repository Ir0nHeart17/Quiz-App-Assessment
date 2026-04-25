package com.example.quizapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quizapp.data.repo.QuizRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor(private val repository: QuizRepository): ViewModel() {
    private val _uiState = MutableStateFlow<QuizUiState>(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    init {
        loadQuestions()
    }

    private fun loadQuestions() {
        viewModelScope.launch {
            val questions = repository.getQuestions()
            _uiState.update {
                it.copy(questions = questions, isLoading = false)
            }
        }
    }
    fun startQuiz() {
        _uiState.update { it.copy(isQuizStarted = true) }
    }

    fun onAnswerSelected(answer: String) {
        if (_uiState.value.isAnswerRevealed) return

        val isCorrect = answer == _uiState.value.questions[_uiState.value.currentIndex].correctAnswer
        _uiState.update {
            it.copy(
                selectedAnswer = answer,
                isAnswerRevealed = true,
                score = if (isCorrect) it.score + 1 else it.score
            )
        }
    }

    fun onNextQuestion() {
        val state = _uiState.value
        val nextIndex = state.currentIndex + 1

        if (nextIndex >= state.questions.size) {
            _uiState.update { it.copy(isQuizComplete = true) }
        } else {
            _uiState.update {
                it.copy(
                    currentIndex = nextIndex,
                    selectedAnswer = null,
                    isAnswerRevealed = false
                )
            }
        }
    }

    fun restartQuiz() {
        _uiState.update {
            it.copy(
                currentIndex = 0,
                selectedAnswer = null,
                isAnswerRevealed = false,
                score = 0,
                isQuizComplete = false,
                isQuizStarted = false
            )
        }
    }
}