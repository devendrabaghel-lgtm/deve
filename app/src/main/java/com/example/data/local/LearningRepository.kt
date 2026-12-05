package com.example.data.local

import com.example.data.model.AppLanguage
import com.example.data.model.LearningLevel
import com.example.data.model.ThemeMode
import com.example.data.model.VocabWord
import kotlinx.coroutines.flow.Flow
import java.security.MessageDigest

class LearningRepository(
    private val dao: AppDao,
    private val prefs: UserPreferencesManager
) {
    val activeUserIdFlow: Flow<Long?> = prefs.activeUserIdFlow
    val themeModeFlow: Flow<ThemeMode> = prefs.themeModeFlow
    val appLanguageFlow: Flow<AppLanguage> = prefs.appLanguageFlow
    val allUsersFlow: Flow<List<UserAccountEntity>> = dao.observeAllUsers()

    fun observeUser(userId: Long): Flow<UserAccountEntity?> = dao.observeUser(userId)
    fun observeLessonProgress(userId: Long): Flow<List<LessonProgressEntity>> = dao.observeLessonProgress(userId)
    fun observeLearnedWords(userId: Long): Flow<List<LearnedWordEntity>> = dao.observeLearnedWords(userId)
    fun observeQuizResults(userId: Long): Flow<List<QuizResultEntity>> = dao.observeQuizResults(userId)
    fun observeConversationProgress(userId: Long): Flow<List<ConversationProgressEntity>> = dao.observeConversationProgress(userId)
    fun observeChatMessages(userId: Long, topic: String): Flow<List<AiChatMessageEntity>> = dao.observeChatMessages(userId, topic)

    suspend fun setThemeMode(mode: ThemeMode) = prefs.setThemeMode(mode)
    suspend fun setAppLanguage(language: AppLanguage) = prefs.setAppLanguage(language)

    suspend fun registerUser(
        name: String,
        email: String,
        password: String,
        level: LearningLevel
    ): Result<UserAccountEntity> {
        val cleanName = name.trim()
        val cleanEmail = email.trim().lowercase()
        if (cleanName.length < 2) return Result.failure(IllegalArgumentException("कृपया अपना पूरा नाम लिखें (कम से कम 2 अक्षर)।"))
        if (!cleanEmail.contains("@") || cleanEmail.length < 5) return Result.failure(IllegalArgumentException("कृपया सही ईमेल पता दर्ज करें।"))
        if (password.length < 4) return Result.failure(IllegalArgumentException("पासवर्ड कम से कम 4 अक्षरों का होना चाहिए।"))

        val existing = dao.getUserByEmail(cleanEmail)
        if (existing != null) {
            return Result.failure(IllegalArgumentException("यह ईमेल पहले से पंजीकृत है। कृपया लॉग इन करें।"))
        }

        val todayEpoch = currentEpochDay()
        val initialDay = level.dayRange.first
        val newUser = UserAccountEntity(
            name = cleanName,
            email = cleanEmail,
            passwordHash = sha256(password),
            levelName = level.name,
            currentDay = initialDay,
            streakDays = 1,
            lastActiveEpochDay = todayEpoch,
            totalWordsLearned = 0,
            speakingMinutes = 0,
            grammarScore = when (level) {
                LearningLevel.BEGINNER -> 15
                LearningLevel.INTERMEDIATE -> 45
                LearningLevel.ADVANCED -> 75
            }
        )
        val id = dao.insertUser(newUser)
        val saved = newUser.copy(id = id)
        prefs.setActiveUserId(id)
        return Result.success(saved)
    }

    suspend fun loginUser(email: String, password: String): Result<UserAccountEntity> {
        val cleanEmail = email.trim().lowercase()
        val user = dao.getUserByEmail(cleanEmail)
            ?: return Result.failure(IllegalArgumentException("इस ईमेल से कोई खाता नहीं मिला। कृपया नया खाता बनाएँ।"))
        if (user.passwordHash != sha256(password)) {
            return Result.failure(IllegalArgumentException("पासवर्ड गलत है। कृपया पुनः प्रयास करें।"))
        }
        val updated = refreshStreak(user)
        dao.updateUser(updated)
        prefs.setActiveUserId(updated.id)
        return Result.success(updated)
    }

    suspend fun loginExistingAccount(userId: Long) {
        val user = dao.getUserById(userId) ?: return
        val updated = refreshStreak(user)
        dao.updateUser(updated)
        prefs.setActiveUserId(updated.id)
    }

    suspend fun logout() {
        prefs.setActiveUserId(null)
    }

    suspend fun updateLevelAndDay(userId: Long, level: LearningLevel, dayNumber: Int) {
        val user = dao.getUserById(userId) ?: return
        dao.updateUser(
            user.copy(
                levelName = level.name,
                currentDay = dayNumber.coerceIn(1, 90)
            )
        )
    }

    suspend fun markWordLearned(userId: Long, word: VocabWord, dayNumber: Int) {
        val inserted = dao.insertLearnedWord(
            LearnedWordEntity(
                userId = userId,
                word = word.word,
                hindiMeaning = word.hindiMeaning,
                dayNumber = dayNumber
            )
        )
        if (inserted != -1L) {
            val user = dao.getUserById(userId) ?: return
            val count = dao.getLearnedWordsCount(userId)
            val updated = refreshStreak(user).copy(totalWordsLearned = count)
            dao.updateUser(updated)
        }
    }

    suspend fun completeLesson(userId: Long, dayNumber: Int, words: List<VocabWord>) {
        words.forEach { w ->
            dao.insertLearnedWord(
                LearnedWordEntity(
                    userId = userId,
                    word = w.word,
                    hindiMeaning = w.hindiMeaning,
                    dayNumber = dayNumber
                )
            )
        }
        dao.upsertLessonProgress(
            LessonProgressEntity(
                userId = userId,
                dayNumber = dayNumber,
                isCompleted = true,
                wordsMasteredCount = words.size
            )
        )
        val user = dao.getUserById(userId) ?: return
        val count = dao.getLearnedWordsCount(userId)
        val nextDay = if (dayNumber == user.currentDay && dayNumber < 90) dayNumber + 1 else user.currentDay
        val nextLevel = LearningLevel.fromDay(nextDay)
        val updated = refreshStreak(user).copy(
            totalWordsLearned = count,
            currentDay = nextDay,
            levelName = nextLevel.name,
            grammarScore = (user.grammarScore + 2).coerceAtMost(100)
        )
        dao.updateUser(updated)
    }

    suspend fun recordQuizResult(
        userId: Long,
        quizTitle: String,
        quizCategory: String,
        score: Int,
        totalQuestions: Int
    ) {
        val percentage = if (totalQuestions > 0) (score * 100) / totalQuestions else 0
        val gain = when {
            percentage >= 80 -> 4
            percentage >= 50 -> 2
            else -> 1
        }
        dao.insertQuizResult(
            QuizResultEntity(
                userId = userId,
                quizTitle = quizTitle,
                quizCategory = quizCategory,
                score = score,
                totalQuestions = totalQuestions,
                grammarGain = gain
            )
        )
        val user = dao.getUserById(userId) ?: return
        val updated = refreshStreak(user).copy(
            grammarScore = (user.grammarScore + gain).coerceAtMost(100)
        )
        dao.updateUser(updated)
    }

    suspend fun recordSpeakingPractice(userId: Long, minutesToAdd: Int = 1) {
        val user = dao.getUserById(userId) ?: return
        val updated = refreshStreak(user).copy(
            speakingMinutes = user.speakingMinutes + minutesToAdd
        )
        dao.updateUser(updated)
    }

    suspend fun recordConversationCompletion(userId: Long, scenarioId: String, accuracyPercent: Int) {
        val existing = dao.getConversationProgress(userId, scenarioId)
        val updated = ConversationProgressEntity(
            userId = userId,
            scenarioId = scenarioId,
            completedCount = (existing?.completedCount ?: 0) + 1,
            bestAccuracy = maxOf(existing?.bestAccuracy ?: 0, accuracyPercent)
        )
        dao.upsertConversationProgress(updated)
        recordSpeakingPractice(userId, minutesToAdd = 3)
    }

    suspend fun saveChatMessage(message: AiChatMessageEntity) {
        dao.insertChatMessage(message)
    }

    suspend fun clearChatTopic(userId: Long, topic: String) {
        dao.clearChatTopic(userId, topic)
    }

    private fun refreshStreak(user: UserAccountEntity): UserAccountEntity {
        val today = currentEpochDay()
        val newStreak = when {
            user.lastActiveEpochDay == 0L -> 1
            user.lastActiveEpochDay == today -> user.streakDays.coerceAtLeast(1)
            user.lastActiveEpochDay == today - 1 -> user.streakDays + 1
            else -> 1
        }
        return user.copy(streakDays = newStreak, lastActiveEpochDay = today)
    }

    private fun currentEpochDay(): Long = System.currentTimeMillis() / 86_400_000L

    private fun sha256(input: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(input.toByteArray())
        return digest.joinToString("") { "%02x".format(it) }
    }
}
