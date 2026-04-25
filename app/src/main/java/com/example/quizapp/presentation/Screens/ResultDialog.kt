package com.example.quizapp.presentation.Screens

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun ResultDialog(
    score: Int,
    total: Int,
    onRestart: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Quiz Complete! 🎉") },
        text = {
            Text(
                text = "You scored $score out of $total.\n\n" +
                        when {
                            score == total -> "Perfect score! Excellent work!"
                            score >= total / 2 -> "Good job! Keep practicing."
                            else -> "Keep going — practice makes perfect!"
                        }
            )
        },
        confirmButton = {
            TextButton(onClick = onRestart) { Text("Restart") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Close") }
        }
    )
}