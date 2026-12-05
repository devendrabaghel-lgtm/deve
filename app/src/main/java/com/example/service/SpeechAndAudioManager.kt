package com.example.service

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

data class WordComparison(
    val expectedWord: String,
    val isMatched: Boolean
)

data class PronunciationResult(
    val spokenText: String,
    val expectedText: String,
    val accuracyPercent: Int,
    val wordComparisons: List<WordComparison>,
    val feedbackHi: String
)

object PronunciationEvaluator {
    fun evaluate(spoken: String, expected: String): PronunciationResult {
        val cleanSpoken = normalize(spoken)
        val cleanExpected = normalize(expected)

        val spokenTokens = cleanSpoken.split(" ").filter { it.isNotBlank() }
        val expectedRawWords = expected.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
        val expectedTokens = cleanExpected.split(" ").filter { it.isNotBlank() }

        if (expectedTokens.isEmpty()) {
            return PronunciationResult(spoken, expected, 100, emptyList(), "बहुत बढ़िया!")
        }

        val spokenSet = spokenTokens.toMutableList()
        val comparisons = expectedRawWords.mapIndexed { idx, rawWord ->
            val norm = expectedTokens.getOrElse(idx) { normalize(rawWord) }
            val matchedIndex = spokenSet.indexOfFirst { it == norm || levenshtein(it, norm) <= 1 && norm.length >= 4 }
            val matched = matchedIndex >= 0
            if (matched) spokenSet.removeAt(matchedIndex)
            WordComparison(expectedWord = rawWord, isMatched = matched)
        }

        val matchedCount = comparisons.count { it.isMatched }
        val accuracy = ((matchedCount.toFloat() / comparisons.size) * 100f).toInt().coerceIn(0, 100)
        val missed = comparisons.filter { !it.isMatched }.map { it.expectedWord.trim(',', '.', '?', '!') }

        val feedbackHi = when {
            spoken.isBlank() -> "आपकी आवाज़ स्पष्ट नहीं सुनी गई। कृपया माइक के पास साफ़ बोलें।"
            accuracy >= 90 -> "शानदार! आपका उच्चारण और वाक्य लगभग बिल्कुल सटीक है।"
            accuracy >= 65 -> "बहुत अच्छा प्रयास! इन शब्दों के उच्चारण पर थोड़ा और ध्यान दें: ${missed.take(3).joinToString(", ")}"
            else -> "अच्छी कोशिश! पहले ऑडियो ध्यान से सुनें (Slow बटन से) और फिर धीरे-धीरे दोहराएँ। छूट गए शब्द: ${missed.take(4).joinToString(", ")}"
        }

        return PronunciationResult(
            spokenText = spoken,
            expectedText = expected,
            accuracyPercent = accuracy,
            wordComparisons = comparisons,
            feedbackHi = feedbackHi
        )
    }

    private fun normalize(text: String): String =
        text.lowercase(Locale.ENGLISH)
            .replace(Regex("[^a-z0-9'\\s]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()

    private fun levenshtein(a: String, b: String): Int {
        if (a == b) return 0
        if (a.isEmpty()) return b.length
        if (b.isEmpty()) return a.length
        val dp = IntArray(b.length + 1) { it }
        for (i in 1..a.length) {
            var prev = dp[0]
            dp[0] = i
            for (j in 1..b.length) {
                val temp = dp[j]
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                dp[j] = minOf(dp[j] + 1, dp[j - 1] + 1, prev + cost)
                prev = temp
            }
        }
        return dp[b.length]
    }
}

class SpeechAndAudioManager(context: Context) {
    private val appContext = context.applicationContext

    private val _isTtsReady = MutableStateFlow(false)
    val isTtsReady: StateFlow<Boolean> = _isTtsReady.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _partialText = MutableStateFlow("")
    val partialText: StateFlow<String> = _partialText.asStateFlow()

    private val _rmsDb = MutableStateFlow(0f)
    val rmsDb: StateFlow<Float> = _rmsDb.asStateFlow()

    private val _speechError = MutableStateFlow<String?>(null)
    val speechError: StateFlow<String?> = _speechError.asStateFlow()

    val isSpeechRecognitionAvailable: Boolean =
        SpeechRecognizer.isRecognitionAvailable(appContext)

    private var tts: TextToSpeech? = null
    private var speechRecognizer: SpeechRecognizer? = null
    private var activeCallback: ((String) -> Unit)? = null

    init {
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val res = tts?.setLanguage(Locale("en", "IN"))
                if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                    tts?.setLanguage(Locale.US)
                }
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        _isSpeaking.value = false
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                    }
                })
                _isTtsReady.value = true
            }
        }
    }

    fun speak(text: String, slow: Boolean = false) {
        val engine = tts ?: return
        if (!_isTtsReady.value) return
        engine.setSpeechRate(if (slow) 0.68f else 0.96f)
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
    }

    fun stopSpeaking() {
        tts?.stop()
        _isSpeaking.value = false
    }

    fun startListening(onFinalResult: (String) -> Unit) {
        _speechError.value = null
        if (!isSpeechRecognitionAvailable) {
            _speechError.value = "इस डिवाइस पर वॉइस रिकग्निशन उपलब्ध नहीं है — आप नीचे टाइप करके भी अभ्यास कर सकते हैं।"
            return
        }

        stopSpeaking()
        activeCallback = onFinalResult

        if (speechRecognizer == null) {
            speechRecognizer = SpeechRecognizer.createSpeechRecognizer(appContext).apply {
                setRecognitionListener(object : RecognitionListener {
                    override fun onReadyForSpeech(params: Bundle?) {
                        _isListening.value = true
                        _partialText.value = ""
                    }

                    override fun onBeginningOfSpeech() {}

                    override fun onRmsChanged(rmsdB: Float) {
                        _rmsDb.value = rmsdB.coerceAtLeast(0f)
                    }

                    override fun onBufferReceived(buffer: ByteArray?) {}

                    override fun onEndOfSpeech() {
                        _isListening.value = false
                    }

                    override fun onError(error: Int) {
                        _isListening.value = false
                        _rmsDb.value = 0f
                        _speechError.value = when (error) {
                            SpeechRecognizer.ERROR_AUDIO -> "माइक्रोफ़ोन ऑडियो त्रुटि। कृपया दोबारा कोशिश करें।"
                            SpeechRecognizer.ERROR_NO_MATCH -> "कोई शब्द पहचाना नहीं गया। कृपया स्पष्ट बोलें या टाइप करें।"
                            SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "बोलने का समय समाप्त हुआ। दोबारा माइक दबाकर बोलें।"
                            SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "कृपया माइक्रोफ़ोन की अनुमति (Permission) दें।"
                            SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
                                "स्पीच सेवा नेटवर्क की प्रतीक्षा कर रही है — आप टाइप करके भी उत्तर दे सकते हैं।"
                            else -> "वॉइस पहचानने में समस्या आई। कृपया पुनः प्रयास करें।"
                        }
                    }

                    override fun onResults(results: Bundle?) {
                        _isListening.value = false
                        _rmsDb.value = 0f
                        val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                        val best = matches?.firstOrNull().orEmpty().trim()
                        if (best.isNotEmpty()) {
                            _partialText.value = best
                            activeCallback?.invoke(best)
                        } else {
                            _speechError.value = "कोई शब्द स्पष्ट सुनाई नहीं दिया।"
                        }
                    }

                    override fun onPartialResults(partialResults: Bundle?) {
                        val partial = partialResults
                            ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                            ?.firstOrNull()
                            .orEmpty()
                        if (partial.isNotBlank()) {
                            _partialText.value = partial
                        }
                    }

                    override fun onEvent(eventType: Int, params: Bundle?) {}
                })
            }
        }

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-IN")
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
        }
        try {
            speechRecognizer?.startListening(intent)
        } catch (_: Exception) {
            _isListening.value = false
            _speechError.value = "माइक्रोफ़ोन शुरू नहीं हो सका। आप टेक्स्ट बॉक्स से अभ्यास जारी रख सकते हैं।"
        }
    }

    fun stopListening() {
        speechRecognizer?.stopListening()
        _isListening.value = false
        _rmsDb.value = 0f
    }

    fun clearError() {
        _speechError.value = null
    }

    fun release() {
        stopListening()
        speechRecognizer?.destroy()
        speechRecognizer = null
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
