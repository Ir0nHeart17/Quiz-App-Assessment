package com.example.quizapp.di

import android.content.Context
import androidx.room.Room
import com.example.quizapp.data.local.QuestionDao
import com.example.quizapp.data.local.QuizDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): QuizDatabase {
        return Room.databaseBuilder(
            context,
            QuizDatabase::class.java,
            "quiz_database"
        ).allowMainThreadQueries() // temporary for testing
            .build()

    }

    @Provides
    @Singleton
    fun provideDao(database: QuizDatabase): QuestionDao {
        return database.questionDao()
    }

}