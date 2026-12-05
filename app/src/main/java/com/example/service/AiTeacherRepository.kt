package com.example.service

import com.example.data.model.LearningLevel
import kotlinx.coroutines.delay

data class AiTeacherReply(
    val englishResponse: String,
    val hindiExplanation: String,
    val correctedSentence: String = "",
    val betterSuggestion: String = "",
    val practiceSentences: List<String> = emptyList(),
    val isSampleResponse: Boolean = true
)

interface AiTeacherRepository {
    suspend fun getStarterQuestion(topic: String, level: LearningLevel): AiTeacherReply
    suspend fun evaluateAndReply(
        userText: String,
        topic: String,
        level: LearningLevel,
        turnCount: Int
    ): AiTeacherReply
}

/**
 * Sample / placeholder implementation used when Firebase AI Logic is not enabled.
 * Always clearly labeled as a sample response and pairs with the in-app Firebase notice.
 */
class SampleAiTeacherRepository : AiTeacherRepository {

    override suspend fun getStarterQuestion(topic: String, level: LearningLevel): AiTeacherReply {
        delay(250)
        val question = when {
            topic.contains("Routine", ignoreCase = true) ->
                "Namaste! I am your AI English Teacher. Let's start with something simple: What time do you usually wake up, and what do you do in the morning?"
            topic.contains("Introduction", ignoreCase = true) ->
                "Hello! Let's practice introducing yourself. Imagine we just met—can you tell me your name, your city, and one thing you like?"
            topic.contains("Office", ignoreCase = true) ->
                "Good morning! Let's practice workplace English. Could you tell me about your daily work or what you study right now?"
            topic.contains("Travel", ignoreCase = true) ->
                "Welcome! Imagine you are at a café or hotel while travelling. How would you politely order tea or ask for your room?"
            topic.contains("Interview", ignoreCase = true) ->
                "Welcome to your practice interview! Please relax and answer in your own words: Why do you want to improve your English, and what is your biggest strength?"
            else ->
                "Hello my friend! What did you enjoy doing yesterday, or what is your favourite hobby?"
        }

        val hindiIntro = when (level) {
            LearningLevel.BEGINNER ->
                "[Sample AI Teacher] घबराएँ नहीं! आप छोटे और आसान वाक्यों में जवाब दे सकते हैं। नीचे माइक दबाकर बोलें या टाइप करें — गलती होने पर मैं प्यार से हिंदी में समझाऊँगा।"
            LearningLevel.INTERMEDIATE ->
                "[Sample AI Teacher] बहुत बढ़िया! आज के विषय '$topic' पर 2–3 वाक्यों में बोलने या लिखने का प्रयास करें। मैं आपके ग्रामर और वाक्य सुधारने में मदद करूँगा।"
            LearningLevel.ADVANCED ->
                "[Sample AI Teacher] शानदार! '$topic' पर आत्मविश्वास और प्रोफेशनल शब्दों के साथ जवाब दें। मैं आपको बेहतर और स्वाभाविक वाक्य सुझाव दूँगा।"
        }

        return AiTeacherReply(
            englishResponse = question,
            hindiExplanation = hindiIntro,
            practiceSentences = listOf(
                "I wake up at 6:30 AM every morning.",
                "I am learning English step by step.",
                "Could you please speak a little slowly?",
                "I enjoy talking with my friends.",
                "Every day, my confidence is growing."
            ),
            isSampleResponse = true
        )
    }

    override suspend fun evaluateAndReply(
        userText: String,
        topic: String,
        level: LearningLevel,
        turnCount: Int
    ): AiTeacherReply {
        delay(350)
        val trimmed = userText.trim()
        val lower = trimmed.lowercase()

        val fixes = mutableListOf<String>()
        var corrected = trimmed

        // Gentle pattern checks for common Hindi-to-English learner mistakes
        if (Regex("\\bi\\s+").containsMatchIn(corrected) || corrected.startsWith("i ")) {
            corrected = corrected.replace(Regex("\\bi\\b"), "I")
            fixes.add("अंग्रेजी में 'I' (मैं) हमेशा बड़े अक्षर (Capital) में लिखा जाता है।")
        }
        if (Regex("\\bi\\s+is\\b", RegexOption.IGNORE_CASE).containsMatchIn(corrected)) {
            corrected = corrected.replace(Regex("\\bi\\s+is\\b", RegexOption.IGNORE_CASE), "I am")
            fixes.add("'I' के साथ 'is' नहीं, हमेशा 'am' आता है (जैसे: I am...)।")
        }
        if (Regex("\\bmy\\s+self\\b", RegexOption.IGNORE_CASE).containsMatchIn(corrected)) {
            corrected = corrected.replace(Regex("\\bmy\\s+self\\b", RegexOption.IGNORE_CASE), "my name is")
            fixes.add("अपना परिचय देते समय 'Myself ...' की जगह 'My name is ...' या 'I am ...' बोलना सही और स्वाभाविक है।")
        }
        if (Regex("\\b(he|she)\\s+go\\b", RegexOption.IGNORE_CASE).containsMatchIn(corrected)) {
            corrected = corrected.replace(Regex("\\b(he|she)\\s+go\\b", RegexOption.IGNORE_CASE)) {
                "${it.groupValues[1]} goes"
            }
            fixes.add("He/She के साथ Present Tense में verb में 's/es' लगता है (goes)।")
        }
        if (Regex("\\bdidn't\\s+went\\b|\\bdid not\\s+went\\b", RegexOption.IGNORE_CASE).containsMatchIn(corrected)) {
            corrected = corrected.replace(Regex("\\b(didn't|did not)\\s+went\\b", RegexOption.IGNORE_CASE)) {
                "${it.groupValues[1]} go"
            }
            fixes.add("'did' या 'didn't' के साथ हमेशा verb का पहला रूप 'go' आता है, 'went' नहीं।")
        }
        if (corrected.isNotEmpty() && corrected.first().isLowerCase()) {
            corrected = corrected.replaceFirstChar { it.uppercaseChar() }
        }
        if (corrected.isNotEmpty() && corrected.last() !in listOf('.', '?', '!')) {
            corrected = "$corrected."
        }

        val hasCorrection = fixes.isNotEmpty() || !corrected.equals(trimmed, ignoreCase = false)
        val hindiFeedback = if (fixes.isNotEmpty()) {
            "[Sample AI Teacher] बहुत अच्छी कोशिश! आपने अपनी बात साफ रखी। एक छोटा-सा सुधार:\n• ${fixes.joinToString("\n• ")}\nबिल्कुल चिंता न करें—बोलते रहने से ही सुधार होता है!"
        } else {
            "[Sample AI Teacher] वाह, शाबाश! आपका वाक्य बिल्कुल स्पष्ट और सही है। आपने बहुत आत्मविश्वास से जवाब दिया। इसी तरह रोज़ अभ्यास करते रहें!"
        }

        val betterNatural = when {
            lower.contains("name") -> "Hello! I'm glad to meet you—my name is ${trimmed.substringAfterLast(" ").trimEnd('.')}."
            lower.contains("wake") || lower.contains("morning") -> "I usually wake up early around 6:30 AM and start my day with some fresh tea."
            lower.contains("work") || lower.contains("office") || lower.contains("study") ->
                "Currently, I'm focused on building my skills and doing my best every day."
            lower.contains("learn") || lower.contains("english") ->
                "I'm practicing English daily so that I can communicate fluently and confidently."
            else -> if (level == LearningLevel.ADVANCED) {
                "Certainly—${corrected.replaceFirstChar { it.lowercaseChar() }} I'd love to share a bit more about that."
            } else {
                "Actually, $corrected It really helps me every day."
            }
        }

        val followUps = listOf(
            "That is great! What is one challenge you face when speaking English in daily life?",
            "Wonderful! Can you tell me what you plan to do this evening in one or two sentences?",
            "Nice answer! Who inspires you the most in your family or career, and why?",
            "You are doing very well! How would you politely ask a stranger for directions to the nearest station?"
        )
        val nextQuestion = followUps[turnCount % followUps.size]

        val fivePractice = listOf(
            "I am improving my English every single day.",
            "Could you please explain that in simple words?",
            "I feel more confident when I speak slowly.",
            "Thank you for helping me practice today.",
            "Let us talk about my daily routine."
        )

        return AiTeacherReply(
            englishResponse = nextQuestion,
            hindiExplanation = hindiFeedback,
            correctedSentence = if (hasCorrection) corrected else "",
            betterSuggestion = betterNatural,
            practiceSentences = fivePractice,
            isSampleResponse = true
        )
    }
}
