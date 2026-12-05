package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    @Query("SELECT * FROM user_accounts WHERE LOWER(email) = LOWER(:email) LIMIT 1")
    suspend fun getUserByEmail(email: String): UserAccountEntity?

    @Query("SELECT * FROM user_accounts WHERE id = :userId LIMIT 1")
    fun observeUser(userId: Long): Flow<UserAccountEntity?>

    @Query("SELECT * FROM user_accounts WHERE id = :userId LIMIT 1")
    suspend fun getUserById(userId: Long): UserAccountEntity?

    @Query("SELECT * FROM user_accounts ORDER BY lastActiveEpochDay DESC")
    fun observeAllUsers(): Flow<List<UserAccountEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertUser(user: UserAccountEntity): Long

    @Update
    suspend fun updateUser(user: UserAccountEntity)

    @Query("SELECT * FROM lesson_progress WHERE userId = :userId ORDER BY dayNumber ASC")
    fun observeLessonProgress(userId: Long): Flow<List<LessonProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLessonProgress(progress: LessonProgressEntity)

    @Query("SELECT * FROM learned_words WHERE userId = :userId ORDER BY learnedAt DESC")
    fun observeLearnedWords(userId: Long): Flow<List<LearnedWordEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertLearnedWord(word: LearnedWordEntity): Long

    @Query("SELECT COUNT(*) FROM learned_words WHERE userId = :userId")
    suspend fun getLearnedWordsCount(userId: Long): Int

    @Query("SELECT * FROM quiz_results WHERE userId = :userId ORDER BY timestamp DESC")
    fun observeQuizResults(userId: Long): Flow<List<QuizResultEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizResult(result: QuizResultEntity)

    @Query("SELECT * FROM conversation_progress WHERE userId = :userId")
    fun observeConversationProgress(userId: Long): Flow<List<ConversationProgressEntity>>

    @Query("SELECT * FROM conversation_progress WHERE userId = :userId AND scenarioId = :scenarioId LIMIT 1")
    suspend fun getConversationProgress(userId: Long, scenarioId: String): ConversationProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertConversationProgress(progress: ConversationProgressEntity)

    @Query("SELECT * FROM ai_chat_messages WHERE userId = :userId AND topic = :topic ORDER BY timestamp ASC")
    fun observeChatMessages(userId: Long, topic: String): Flow<List<AiChatMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChatMessage(message: AiChatMessageEntity)

    @Query("DELETE FROM ai_chat_messages WHERE userId = :userId AND topic = :topic")
    suspend fun clearChatTopic(userId: Long, topic: String)
}
