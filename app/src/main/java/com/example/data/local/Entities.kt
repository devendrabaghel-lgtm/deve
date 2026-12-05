package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_accounts")
data class UserAccountEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val email: String,
    val passwordHash: String,
    val levelName: String = "BEGINNER",
    val currentDay: Int = 1,
    val streakDays: Int = 1,
    val lastActiveEpochDay: Long = 0L,
    val totalWordsLearned: Int = 0,
    val speakingMinutes: Int = 0,
    val grammarScore: Int = 15,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "lesson_progress",
    primaryKeys = ["userId", "dayNumber"]
)
data class LessonProgressEntity(
    val userId: Long,
    val dayNumber: Int,
    val isCompleted: Boolean = false,
    val wordsMasteredCount: Int = 0,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "learned_words",
    primaryKeys = ["userId", "word"]
)
data class LearnedWordEntity(
    val userId: Long,
    val word: String,
    val hindiMeaning: String,
    val dayNumber: Int,
    val learnedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_results")
data class QuizResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long,
    val quizTitle: String,
    val quizCategory: String,
    val score: Int,
    val totalQuestions: Int,
    val grammarGain: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "conversation_progress",
    primaryKeys = ["userId", "scenarioId"]
)
data class ConversationProgressEntity(
    val userId: Long,
    val scenarioId: String,
    val completedCount: Int = 0,
    val bestAccuracy: Int = 0,
    val lastPracticedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "ai_chat_messages")
data class AiChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long,
    val topic: String,
    val isFromUser: Boolean,
    val englishText: String,
    val hindiExplanation: String = "",
    val correctedSentence: String = "",
    val betterSuggestion: String = "",
    val practiceSentencesJson: String = "",
    val isSampleResponse: Boolean = true,
    val timestamp: Long = System.currentTimeMillis()
)
