package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.curriculum.CurriculumRepository
import com.example.data.local.AiChatMessageEntity
import com.example.data.local.LearningRepository
import com.example.data.model.LearningLevel
import com.example.service.AiTeacherRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class AiTutorViewModel(
    private val learningRepository: LearningRepository,
    private val aiTeacherRepository: AiTeacherRepository,
    private val curriculumRepository: CurriculumRepository
) : ViewModel() {

    val topics: List<Pair<String, String>> = curriculumRepository.getDailyTopics()

    private val _selectedTopic = MutableStateFlow(topics.first().first)
    val selectedTopic: StateFlow<String> = _selectedTopic.asStateFlow()

    private val _isThinking = MutableStateFlow(false)
    val isThinking: StateFlow<Boolean> = _isThinking.asStateFlow()

    private val _latestPracticeSentences = MutableStateFlow<List<String>>(emptyList())
    val latestPracticeSentences: StateFlow<List<String>> = _latestPracticeSentences.asStateFlow()

    val messages: StateFlow<List<AiChatMessageEntity>> = combine(
        learningRepository.activeUserIdFlow,
        _selectedTopic
    ) { uid, topic -> uid to topic }
        .flatMapLatest { (uid, topic) ->
            if (uid == null) flowOf(emptyList())
            else learningRepository.observeChatMessages(uid, topic)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun selectTopic(topic: String, userId: Long, level: LearningLevel) {
        _selectedTopic.value = topic
        viewModelScope.launch {
            seedStarterIfNeeded(userId, topic, level)
        }
    }

    fun ensureStarterLoaded(userId: Long, level: LearningLevel) {
        viewModelScope.launch {
            seedStarterIfNeeded(userId, _selectedTopic.value, level)
        }
    }

    private suspend fun seedStarterIfNeeded(userId: Long, topic: String, level: LearningLevel) {
        if (messages.value.isNotEmpty()) return
        _isThinking.value = true
        val starter = aiTeacherRepository.getStarterQuestion(topic, level)
        learningRepository.saveChatMessage(
            AiChatMessageEntity(
                userId = userId,
                topic = topic,
                isFromUser = false,
                englishText = starter.englishResponse,
                hindiExplanation = starter.hindiExplanation,
                isSampleResponse = starter.isSampleResponse
            )
        )
        _latestPracticeSentences.value = starter.practiceSentences
        _isThinking.value = false
    }

    fun sendUserMessage(
        userId: Long,
        text: String,
        level: LearningLevel,
        usedVoice: Boolean
    ) {
        val clean = text.trim()
        if (clean.isEmpty()) return
        val topic = _selectedTopic.value
        val turnCount = messages.value.count { it.isFromUser } + 1

        viewModelScope.launch {
            learningRepository.saveChatMessage(
                AiChatMessageEntity(
                    userId = userId,
                    topic = topic,
                    isFromUser = true,
                    englishText = clean
                )
            )
            if (usedVoice) {
                learningRepository.recordSpeakingPractice(userId, minutesToAdd = 1)
            }
            _isThinking.value = true
            val reply = aiTeacherRepository.evaluateAndReply(clean, topic, level, turnCount)
            learningRepository.saveChatMessage(
                AiChatMessageEntity(
                    userId = userId,
                    topic = topic,
                    isFromUser = false,
                    englishText = reply.englishResponse,
                    hindiExplanation = reply.hindiExplanation,
                    correctedSentence = reply.correctedSentence,
                    betterSuggestion = reply.betterSuggestion,
                    isSampleResponse = reply.isSampleResponse
                )
            )
            _latestPracticeSentences.value = reply.practiceSentences
            _isThinking.value = false
        }
    }

    fun resetTopic(userId: Long, level: LearningLevel) {
        val topic = _selectedTopic.value
        viewModelScope.launch {
            learningRepository.clearChatTopic(userId, topic)
            _isThinking.value = true
            val starter = aiTeacherRepository.getStarterQuestion(topic, level)
            learningRepository.saveChatMessage(
                AiChatMessageEntity(
                    userId = userId,
                    topic = topic,
                    isFromUser = false,
                    englishText = starter.englishResponse,
                    hindiExplanation = starter.hindiExplanation,
                    isSampleResponse = starter.isSampleResponse
                )
            )
            _latestPracticeSentences.value = starter.practiceSentences
            _isThinking.value = false
        }
    }

    class Factory(
        private val learningRepository: LearningRepository,
        private val aiTeacherRepository: AiTeacherRepository,
        private val curriculumRepository: CurriculumRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AiTutorViewModel(learningRepository, aiTeacherRepository, curriculumRepository) as T
        }
    }
}
