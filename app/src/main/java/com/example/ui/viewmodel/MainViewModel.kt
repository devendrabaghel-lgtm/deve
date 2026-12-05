package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.curriculum.CurriculumRepository
import com.example.data.local.ConversationProgressEntity
import com.example.data.local.LearnedWordEntity
import com.example.data.local.LearningRepository
import com.example.data.local.LessonProgressEntity
import com.example.data.local.QuizResultEntity
import com.example.data.local.UserAccountEntity
import com.example.data.model.AppLanguage
import com.example.data.model.ConversationScenario
import com.example.data.model.DailyLesson
import com.example.data.model.LearningLevel
import com.example.data.model.QuizCategory
import com.example.data.model.QuizQuestion
import com.example.data.model.ThemeMode
import com.example.data.model.VocabWord
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModel(
    private val repository: LearningRepository,
    val curriculum: CurriculumRepository
) : ViewModel() {

    val activeUserId: StateFlow<Long?> = repository.activeUserIdFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val themeMode: StateFlow<ThemeMode> = repository.themeModeFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ThemeMode.SYSTEM)

    val appLanguage: StateFlow<AppLanguage> = repository.appLanguageFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AppLanguage.HINDI_FIRST)

    val allAccounts: StateFlow<List<UserAccountEntity>> = repository.allUsersFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val activeUser: StateFlow<UserAccountEntity?> = activeUserId
        .flatMapLatest { id -> if (id == null) flowOf(null) else repository.observeUser(id) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val lessonProgress: StateFlow<List<LessonProgressEntity>> = activeUserId
        .flatMapLatest { id -> if (id == null) flowOf(emptyList()) else repository.observeLessonProgress(id) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val learnedWords: StateFlow<List<LearnedWordEntity>> = activeUserId
        .flatMapLatest { id -> if (id == null) flowOf(emptyList()) else repository.observeLearnedWords(id) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val quizResults: StateFlow<List<QuizResultEntity>> = activeUserId
        .flatMapLatest { id -> if (id == null) flowOf(emptyList()) else repository.observeQuizResults(id) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val conversationProgress: StateFlow<List<ConversationProgressEntity>> = activeUserId
        .flatMapLatest { id -> if (id == null) flowOf(emptyList()) else repository.observeConversationProgress(id) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _authError = MutableStateFlow<String?>(null)
    val authError: StateFlow<String?> = _authError.asStateFlow()

    private val _isAuthBusy = MutableStateFlow(false)
    val isAuthBusy: StateFlow<Boolean> = _isAuthBusy.asStateFlow()

    private val _selectedLevelTab = MutableStateFlow(LearningLevel.BEGINNER)
    val selectedLevelTab: StateFlow<LearningLevel> = _selectedLevelTab.asStateFlow()

    fun clearAuthError() {
        _authError.value = null
    }

    fun register(name: String, email: String, password: String, level: LearningLevel) {
        viewModelScope.launch {
            _isAuthBusy.value = true
            _authError.value = null
            val result = repository.registerUser(name, email, password, level)
            result.onFailure { _authError.value = it.message ?: "खाता बनाने में समस्या आई।" }
            _selectedLevelTab.value = level
            _isAuthBusy.value = false
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _isAuthBusy.value = true
            _authError.value = null
            val result = repository.loginUser(email, password)
            result.onFailure { _authError.value = it.message ?: "लॉग इन करने में समस्या आई।" }
            result.onSuccess { _selectedLevelTab.value = LearningLevel.safeValueOf(it.levelName) }
            _isAuthBusy.value = false
        }
    }

    fun quickLogin(userId: Long) {
        viewModelScope.launch {
            _isAuthBusy.value = true
            repository.loginExistingAccount(userId)
            _isAuthBusy.value = false
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.logout()
        }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { repository.setThemeMode(mode) }
    }

    fun setAppLanguage(language: AppLanguage) {
        viewModelScope.launch { repository.setAppLanguage(language) }
    }

    fun selectLevelTab(level: LearningLevel) {
        _selectedLevelTab.value = level
    }

    fun switchUserLevel(level: LearningLevel) {
        val uid = activeUserId.value ?: return
        _selectedLevelTab.value = level
        viewModelScope.launch {
            repository.updateLevelAndDay(uid, level, level.dayRange.first)
        }
    }

    fun getLesson(day: Int): DailyLesson = curriculum.getLessonForDay(day)

    fun getLessonsForLevel(level: LearningLevel): List<DailyLesson> = curriculum.getLessonsForLevel(level)

    fun getScenarios(): List<ConversationScenario> = curriculum.getConversationScenarios()

    fun getScenario(id: String): ConversationScenario = curriculum.getScenarioById(id)

    fun getQuizQuestions(category: QuizCategory, day: Int, level: LearningLevel): List<QuizQuestion> =
        curriculum.buildQuizQuestions(category, day, level)

    fun markWordLearned(word: VocabWord, dayNumber: Int) {
        val uid = activeUserId.value ?: return
        viewModelScope.launch {
            repository.markWordLearned(uid, word, dayNumber)
        }
    }

    fun completeLesson(dayNumber: Int, words: List<VocabWord>) {
        val uid = activeUserId.value ?: return
        viewModelScope.launch {
            repository.completeLesson(uid, dayNumber, words)
        }
    }

    fun recordQuizResult(category: QuizCategory, score: Int, total: Int) {
        val uid = activeUserId.value ?: return
        viewModelScope.launch {
            repository.recordQuizResult(
                userId = uid,
                quizTitle = category.titleEn,
                quizCategory = category.name,
                score = score,
                totalQuestions = total
            )
        }
    }

    fun recordSpeakingMinutes(minutes: Int = 1) {
        val uid = activeUserId.value ?: return
        viewModelScope.launch {
            repository.recordSpeakingPractice(uid, minutes)
        }
    }

    fun recordConversationCompleted(scenarioId: String, accuracyPercent: Int) {
        val uid = activeUserId.value ?: return
        viewModelScope.launch {
            repository.recordConversationCompletion(uid, scenarioId, accuracyPercent)
        }
    }

    class Factory(
        private val repository: LearningRepository,
        private val curriculum: CurriculumRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(repository, curriculum) as T
        }
    }
}
