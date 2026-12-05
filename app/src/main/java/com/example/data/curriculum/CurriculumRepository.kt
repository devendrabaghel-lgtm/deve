package com.example.data.curriculum

import com.example.data.model.ConversationScenario
import com.example.data.model.DailyLesson
import com.example.data.model.LearningLevel
import com.example.data.model.QuizCategory
import com.example.data.model.QuizQuestion

class CurriculumRepository {

    fun getLessonForDay(day: Int): DailyLesson {
        val safeDay = day.coerceIn(1, 90)
        return if (safeDay <= 30) {
            CurriculumLessonsBeginner.buildDay(safeDay)
        } else {
            CurriculumLessonsIntermediateAndAdvanced.buildDay(safeDay)
        }
    }

    fun getLessonsForLevel(level: LearningLevel): List<DailyLesson> {
        return level.dayRange.map { getLessonForDay(it) }
    }

    fun getConversationScenarios(): List<ConversationScenario> =
        ConversationScenariosData.allScenarios

    fun getScenarioById(id: String): ConversationScenario =
        ConversationScenariosData.allScenarios.firstOrNull { it.id == id }
            ?: ConversationScenariosData.allScenarios.first()

    fun getDailyTopics(): List<Pair<String, String>> = listOf(
        "Daily Routine & Habits" to "दैनिक दिनचर्या और आदतें",
        "Self Introduction & Goals" to "अपना परिचय और लक्ष्य",
        "Office & Career Growth" to "ऑफिस और करियर की बातें",
        "Travel, Food & Shopping" to "यात्रा, खाना और शॉपिंग",
        "Job Interview Practice" to "जॉब इंटरव्यू का अभ्यास",
        "Hobbies, Movies & Friends" to "शौक, फिल्में और दोस्त"
    )

    fun buildQuizQuestions(category: QuizCategory, day: Int, level: LearningLevel): List<QuizQuestion> {
        val lesson = getLessonForDay(day)
        val vocabQuestions = lesson.words.take(4).mapIndexed { idx, w ->
            val distractors = lesson.words
                .filter { it.word != w.word }
                .map { it.hindiMeaning }
                .distinct()
                .take(3)
            val options = (distractors + w.hindiMeaning).shuffled()
            QuizQuestion(
                id = "vocab_${day}_$idx",
                category = QuizCategory.VOCABULARY,
                promptEn = "What is the Hindi meaning of \"${w.word}\"?",
                promptHi = "\"${w.word}\" (${w.phonetic}) का हिंदी अर्थ क्या है?",
                targetAnswer = w.hindiMeaning,
                options = options,
                explanationHi = "\"${w.word}\" का अर्थ '${w.hindiMeaning}' होता है। उदाहरण: ${w.englishExample}"
            )
        }

        val fillBlankPool = when (level) {
            LearningLevel.BEGINNER -> listOf(
                QuizQuestion(
                    id = "fb_b1",
                    category = QuizCategory.FILL_BLANKS,
                    promptEn = "She eats ___ apple every morning.",
                    promptHi = "सही Article चुनकर खाली स्थान भरें:",
                    targetAnswer = "an",
                    options = listOf("a", "an", "the", "are"),
                    explanationHi = "'Apple' की आवाज़ स्वर (अ/ऐ) से शुरू होती है, इसलिए 'an' आएगा।"
                ),
                QuizQuestion(
                    id = "fb_b2",
                    category = QuizCategory.FILL_BLANKS,
                    promptEn = "The keys are ___ the table.",
                    promptHi = "सही Preposition चुनें (चाबियाँ मेज़ के ऊपर हैं):",
                    targetAnswer = "on",
                    options = listOf("in", "on", "at", "to"),
                    explanationHi = "किसी सतह के ऊपर रखी चीज़ के लिए 'on' का प्रयोग होता है।"
                ),
                QuizQuestion(
                    id = "fb_b3",
                    category = QuizCategory.FILL_BLANKS,
                    promptEn = "I ___ learning English every day.",
                    promptHi = "सही शब्द से वाक्य पूरा करें:",
                    targetAnswer = "am",
                    options = listOf("is", "am", "are", "was"),
                    explanationHi = "'I' के साथ वर्तमान समय में हमेशा 'am' लगता है।"
                ),
                QuizQuestion(
                    id = "fb_b4",
                    category = QuizCategory.FILL_BLANKS,
                    promptEn = "He ___ to the office by metro.",
                    promptHi = "सही क्रिया रूप (Verb) चुनें:",
                    targetAnswer = "goes",
                    options = listOf("go", "goes", "going", "gone"),
                    explanationHi = "Present Simple में He/She/It के साथ verb में 'es' जुड़ता है (goes)।"
                )
            )
            LearningLevel.INTERMEDIATE -> listOf(
                QuizQuestion(
                    id = "fb_i1",
                    category = QuizCategory.FILL_BLANKS,
                    promptEn = "She has ___ preparing for the interview since Monday.",
                    promptHi = "सही शब्द चुनकर वाक्य पूरा करें:",
                    targetAnswer = "been",
                    options = listOf("be", "been", "being", "was"),
                    explanationHi = "समय के साथ 'has/have been + V-ing' का प्रयोग होता है।"
                ),
                QuizQuestion(
                    id = "fb_i2",
                    category = QuizCategory.FILL_BLANKS,
                    promptEn = "You ___ speak politely with customers.",
                    promptHi = "सलाह देने के लिए सही Modal चुनें:",
                    targetAnswer = "should",
                    options = listOf("should", "could", "would", "did"),
                    explanationHi = "किसी को अच्छी सलाह ('चाहिए') देने के लिए 'should' का उपयोग होता है।"
                ),
                QuizQuestion(
                    id = "fb_i3",
                    category = QuizCategory.FILL_BLANKS,
                    promptEn = "They have lived in Delhi ___ five years.",
                    promptHi = "अवधि (5 साल) बताने के लिए सही शब्द चुनें:",
                    targetAnswer = "for",
                    options = listOf("since", "for", "from", "by"),
                    explanationHi = "समय की अवधि (5 years, 2 hours) के लिए 'for' और शुरुआती समय के लिए 'since' लगता है।"
                )
            )
            LearningLevel.ADVANCED -> listOf(
                QuizQuestion(
                    id = "fb_a1",
                    category = QuizCategory.FILL_BLANKS,
                    promptEn = "If I had more time, I ___ practice speaking for an hour.",
                    promptHi = "Conditional वाक्य पूरा करें:",
                    targetAnswer = "would",
                    options = listOf("will", "would", "can", "shall"),
                    explanationHi = "Second Conditional ('If + Past') के परिणाम वाले भाग में 'would' का उपयोग होता है।"
                ),
                QuizQuestion(
                    id = "fb_a2",
                    category = QuizCategory.FILL_BLANKS,
                    promptEn = "I am writing to follow ___ on my previous email.",
                    promptHi = "सही Phrasal Verb चुनें:",
                    targetAnswer = "up",
                    options = listOf("on", "in", "up", "at"),
                    explanationHi = "आगे जानकारी लेने के लिए 'follow up' सही फ्रेज़ल वर्ब है।"
                ),
                QuizQuestion(
                    id = "fb_a3",
                    category = QuizCategory.FILL_BLANKS,
                    promptEn = "Could you please ___ this point during the meeting?",
                    promptHi = "उचित प्रोफेशनल Verb चुनें:",
                    targetAnswer = "clarify",
                    options = listOf("clarify", "clarity", "clearness", "clearly"),
                    explanationHi = "'please' के बाद मुख्य क्रिया का मूल रूप (verb: clarify) आता है।"
                )
            )
        }

        val translationPool = when (level) {
            LearningLevel.BEGINNER -> listOf(
                QuizQuestion(
                    id = "tr_b1",
                    category = QuizCategory.TRANSLATION,
                    promptEn = "मेरा नाम राहुल है और मैं अंग्रेजी सीख रहा हूँ।",
                    promptHi = "इस हिंदी वाक्य का अंग्रेजी अनुवाद लिखें या बोलें:",
                    targetAnswer = "My name is Rahul and I am learning English.",
                    explanationHi = "'मेरा नाम' = My name is, और 'सीख रहा हूँ' = I am learning."
                ),
                QuizQuestion(
                    id = "tr_b2",
                    category = QuizCategory.TRANSLATION,
                    promptEn = "कृपया मुझे एक गिलास पानी दीजिए।",
                    promptHi = "इस हिंदी वाक्य का अंग्रेजी अनुवाद लिखें या बोलें:",
                    targetAnswer = "Please give me a glass of water.",
                    explanationHi = "विनम्र निवेदन के लिए 'Please give me...' का प्रयोग करें।"
                ),
                QuizQuestion(
                    id = "tr_b3",
                    category = QuizCategory.TRANSLATION,
                    promptEn = "आप कैसे हैं?",
                    promptHi = "इस हिंदी वाक्य का अंग्रेजी अनुवाद लिखें या बोलें:",
                    targetAnswer = "How are you?",
                    explanationHi = "किसी का हाल पूछने का सबसे सरल और आम तरीका 'How are you?' है।"
                )
            )
            LearningLevel.INTERMEDIATE -> listOf(
                QuizQuestion(
                    id = "tr_i1",
                    category = QuizCategory.TRANSLATION,
                    promptEn = "मैं कल आपसे ऑफिस में मिलूँगा।",
                    promptHi = "इस हिंदी वाक्य का अंग्रेजी अनुवाद लिखें या बोलें:",
                    targetAnswer = "I will meet you at the office tomorrow.",
                    explanationHi = "भविष्य के लिए 'will meet' और स्थान के लिए 'at the office' लगाएँ।"
                ),
                QuizQuestion(
                    id = "tr_i2",
                    category = QuizCategory.TRANSLATION,
                    promptEn = "क्या आप कृपया थोड़ा धीरे बोल सकते हैं?",
                    promptHi = "इस हिंदी वाक्य का अंग्रेजी अनुवाद लिखें या बोलें:",
                    targetAnswer = "Could you please speak a little slowly?",
                    explanationHi = "विनम्र अनुरोध के लिए 'Could you please...' सबसे अच्छा होता है।"
                )
            )
            LearningLevel.ADVANCED -> listOf(
                QuizQuestion(
                    id = "tr_a1",
                    category = QuizCategory.TRANSLATION,
                    promptEn = "आपकी प्रतिक्रिया के लिए धन्यवाद।",
                    promptHi = "इस हिंदी वाक्य का अंग्रेजी अनुवाद लिखें या बोलें:",
                    targetAnswer = "Thank you for your feedback.",
                    explanationHi = "प्रोफेशनल बातचीत में 'Thank you for your feedback' बहुत प्रभावशाली होता है।"
                ),
                QuizQuestion(
                    id = "tr_a2",
                    category = QuizCategory.TRANSLATION,
                    promptEn = "आइए अगले कदमों पर चर्चा करें।",
                    promptHi = "इस हिंदी वाक्य का अंग्रेजी अनुवाद लिखें या बोलें:",
                    targetAnswer = "Let us discuss the next steps.",
                    explanationHi = "सुझाव देने के लिए 'Let us discuss...' का प्रयोग करें।"
                )
            )
        }

        val grammarMcqPool = listOf(
            QuizQuestion(
                id = "gm_1",
                category = QuizCategory.GRAMMAR_MCQ,
                promptEn = "Which sentence is grammatically correct?",
                promptHi = "नीचे दिए गए वाक्यों में से कौन-सा वाक्य व्याकरण की दृष्टि से सही है?",
                targetAnswer = "He goes to school every day.",
                options = listOf(
                    "He go to school every day.",
                    "He goes to school every day.",
                    "He going to school every day.",
                    "He are go to school every day."
                ),
                explanationHi = "'He' एकवचन (third person singular) है, इसलिए Present Simple में 'goes' आता है।"
            ),
            QuizQuestion(
                id = "gm_2",
                category = QuizCategory.GRAMMAR_MCQ,
                promptEn = "Choose the polite way to ask for repetition:",
                promptHi = "यदि आपको किसी की बात सुनाई न दे, तो सबसे विनम्र वाक्य कौन-सा होगा?",
                targetAnswer = "Could you please repeat that?",
                options = listOf(
                    "Say again fast!",
                    "What you said?",
                    "Could you please repeat that?",
                    "Tell me again."
                ),
                explanationHi = "'Could you please repeat that?' सुनने में बहुत विनम्र और स्वाभाविक लगता है।"
            ),
            QuizQuestion(
                id = "gm_3",
                category = QuizCategory.GRAMMAR_MCQ,
                promptEn = "Select the correct sentence with Preposition:",
                promptHi = "सही Preposition वाला वाक्य चुनें:",
                targetAnswer = "Our meeting is on Monday at 10 AM.",
                options = listOf(
                    "Our meeting is in Monday on 10 AM.",
                    "Our meeting is on Monday at 10 AM.",
                    "Our meeting is at Monday in 10 AM.",
                    "Our meeting is on Monday in 10 AM."
                ),
                explanationHi = "दिन (Monday) के साथ 'on' और घड़ी के समय (10 AM) के साथ 'at' लगता है।"
            )
        )

        val speakingPool = lesson.practiceSentences.take(3).mapIndexed { idx, s ->
            QuizQuestion(
                id = "sp_${day}_$idx",
                category = QuizCategory.SPEAKING_CHALLENGE,
                promptEn = s.english,
                promptHi = "इसे ज़ोर से और साफ़ बोलकर अभ्यास करें: (${s.hindi})",
                targetAnswer = s.english,
                explanationHi = "बहुत बढ़िया प्रयास! बार-बार सुनकर और दोहराकर उच्चारण और भी निखरता है।"
            )
        }

        return when (category) {
            QuizCategory.VOCABULARY -> vocabQuestions
            QuizCategory.FILL_BLANKS -> fillBlankPool
            QuizCategory.TRANSLATION -> translationPool
            QuizCategory.GRAMMAR_MCQ -> grammarMcqPool
            QuizCategory.SPEAKING_CHALLENGE -> speakingPool
            QuizCategory.DAILY_MIX -> buildList {
                addAll(vocabQuestions.take(2))
                addAll(fillBlankPool.take(2))
                add(grammarMcqPool.first())
                add(translationPool.first())
                add(speakingPool.first())
            }
        }
    }
}
