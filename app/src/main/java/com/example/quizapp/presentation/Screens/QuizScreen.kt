package com.example.quizapp.presentation.Screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.quizapp.presentation.QuizViewModel

@Composable
fun QuizScreen(modifier: Modifier ,viewModel: QuizViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    // circulr progress indicator while loading
    if (state.isLoading) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    //home screen before quiz
    if (!state.isQuizStarted) {
        HomeScreen(
            onStartQuiz = { viewModel.startQuiz() },
            modifier = modifier
        )
        return
    }

    // results dialog at the end of quiz
    if (state.isQuizComplete) {
        ResultDialog(
            score = state.score,
            total = state.questions.size,
            onRestart = { viewModel.restartQuiz() },
            onDismiss = { viewModel.restartQuiz() }
        )
    }

    val currentQuestion = state.questions[state.currentIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // show which question currently are
        Text(
            text = "Question ${state.currentIndex + 1} of ${state.questions.size}",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )

        // Progression bar
        LinearProgressIndicator(
            progress = { (state.currentIndex + 1f) / state.questions.size },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Score count
        Surface(
            color = MaterialTheme.colorScheme.secondaryContainer,
            shape = RoundedCornerShape(50)
        ) {
            Text(
                text = "Score: ${state.score}",
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                style = MaterialTheme.typography.labelMedium
            )
        }

        // Question card
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Text(
                text = currentQuestion.questionText,
                modifier = Modifier.padding(20.dp),
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                lineHeight = 26.sp
            )
        }

        // Options for anser
        currentQuestion.options.forEach { option ->
            AnswerOptionButton(
                text = option,
                isSelected = state.selectedAnswer == option,
                isRevealed = state.isAnswerRevealed,
                isCorrect = option == currentQuestion.correctAnswer,
                onClick = { viewModel.onAnswerSelected(option) }
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Next button for next question
        if (state.isAnswerRevealed) {
            Button(
                onClick = { viewModel.onNextQuestion() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text(
                    if (state.currentIndex + 1 == state.questions.size)
                        "See Results" else "Next Question"
                )
            }
        }
    }
}

@Composable
fun AnswerOptionButton(
    text: String,
    isSelected: Boolean,
    isRevealed: Boolean,
    isCorrect: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor by animateColorAsState(
        targetValue = when {
            !isRevealed -> if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent
            isCorrect -> Color(0xFF4CAF50).copy(alpha = 0.2f)
            isSelected -> Color(0xFFF44336).copy(alpha = 0.2f)
            else -> Color.Transparent
        },
        label = "optionBg"
    )

    val borderColor by animateColorAsState(
        targetValue = when {
            !isRevealed && isSelected -> MaterialTheme.colorScheme.primary
            isRevealed && isCorrect -> Color(0xFF4CAF50)
            isRevealed && isSelected -> Color(0xFFF44336)
            else -> MaterialTheme.colorScheme.outline
        },
        label = "optionBorder"
    )

    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.outlinedButtonColors(containerColor = backgroundColor),
        border = BorderStroke(1.5.dp, borderColor),
        enabled = !isRevealed
    ) {
        Text(
            text = text,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.fillMaxWidth()
        )
    }
}