package com.example.quizapp.data.repo

import com.example.quizapp.data.local.QuestionDao
import com.example.quizapp.data.local.QuestionEntity
import com.example.quizapp.domian.model.Question
import javax.inject.Inject

class QuizRepository @Inject constructor(
    private val dao: QuestionDao
) {

    private val seedQuestions = listOf(
        QuestionEntity(
            id = 1,
            questionText = "Which sentence is grammatically correct?",
            option1 = "She don't know him.",
            option2 = "She doesn't know him.",
            option3 = "She not know him.",
            option4 = "She didn't knew him.",
            correctAnswer = "She doesn't know him."
        ),
        QuestionEntity(
            id = 2,
            questionText = "Neither of the students ___ passed the exam.",
            option1 = "have",
            option2 = "has",
            option3 = "had",
            option4 = "were",
            correctAnswer = "has"
        ),
        QuestionEntity(
            id = 3,
            questionText = "Which sentence is in passive voice?",
            option1 = "He wrote the letter.",
            option2 = "The letter was written by him.",
            option3 = "He is writing the letter.",
            option4 = "He will write the letter.",
            correctAnswer = "The letter was written by him."
        ),
        QuestionEntity(
            id = 4,
            questionText = "He is good ___ mathematics.",
            option1 = "in",
            option2 = "on",
            option3 = "at",
            option4 = "for",
            correctAnswer = "at"
        ),
        QuestionEntity(
            id = 5,
            questionText = "Which sentence uses the past perfect tense correctly?",            option1 = "I have gone there before he arrived.",
            option2 = "I had gone there before he arrived.",
            option3 = "I went there before he had arrived.",
            option4 = "I was going there before he arrives.",
            correctAnswer = "I had gone there before he arrived."
        )
    )

    suspend fun getQuestions(): List<Question> {
        if (dao.getCount() == 0) {
            dao.insertAll(seedQuestions)
        }
        return dao.getAllQuestions().map { it.toDomain() }
    }

    private fun QuestionEntity.toDomain() = Question(
        id = id,
        questionText = questionText,
        options = listOf(option1, option2, option3, option4),
        correctAnswer = correctAnswer
    )
}