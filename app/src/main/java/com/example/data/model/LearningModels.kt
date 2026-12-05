package com.example.data.model

enum class LearningLevel(
    val titleEn: String,
    val titleHi: String,
    val dayRange: IntRange,
    val subtitleHi: String
) {
    BEGINNER(
        titleEn = "Beginner",
        titleHi = "शुरुआती (Basic)",
        dayRange = 1..30,
        subtitleHi = "दिन 1–30 • रोज़ के शब्द, बुनियादी वाक्य और सरल ग्रामर"
    ),
    INTERMEDIATE(
        titleEn = "Intermediate",
        titleHi = "मध्यम (Intermediate)",
        dayRange = 31..60,
        subtitleHi = "दिन 31–60 • Tenses, धाराप्रवाह बातचीत और ऑफिस इंग्लिश"
    ),
    ADVANCED(
        titleEn = "Advanced",
        titleHi = "उन्नत (Advanced)",
        dayRange = 61..90,
        subtitleHi = "दिन 61–90 • इंटरव्यू, प्रोफेशनल कम्युनिकेशन और आत्मविश्वास"
    );

    companion object {
        fun fromDay(day: Int): LearningLevel = when {
            day <= 30 -> BEGINNER
            day <= 60 -> INTERMEDIATE
            else -> ADVANCED
        }

        fun safeValueOf(name: String): LearningLevel =
            entries.firstOrNull { it.name == name } ?: BEGINNER
    }
}

enum class AppLanguage(val label: String) {
    HINDI_FIRST("हिंदी + English"),
    ENGLISH_FIRST("English + हिंदी");

    companion object {
        fun safeValueOf(name: String): AppLanguage =
            entries.firstOrNull { it.name == name } ?: HINDI_FIRST
    }
}

enum class ThemeMode(val labelEn: String, val labelHi: String) {
    SYSTEM("System", "सिस्टम"),
    LIGHT("Light", "लाइट"),
    DARK("Dark", "डार्क");

    companion object {
        fun safeValueOf(name: String): ThemeMode =
            entries.firstOrNull { it.name == name } ?: SYSTEM
    }
}

data class VocabWord(
    val word: String,
    val phonetic: String,
    val partOfSpeech: String,
    val hindiMeaning: String,
    val englishExample: String,
    val hindiExample: String
)

data class DailySentence(
    val english: String,
    val hindi: String,
    val pronunciationHint: String = "",
    val usageNoteHi: String = ""
)

data class GrammarExample(
    val english: String,
    val hindi: String
)

data class GrammarLesson(
    val category: String,
    val titleEn: String,
    val titleHi: String,
    val explanationHi: String,
    val formula: String,
    val examples: List<GrammarExample>
)

data class DailyLesson(
    val dayNumber: Int,
    val level: LearningLevel,
    val titleEn: String,
    val titleHi: String,
    val focusArea: String,
    val words: List<VocabWord>,
    val dailySentences: List<DailySentence>,
    val grammar: GrammarLesson,
    val practiceSentences: List<DailySentence>
)

enum class QuizCategory(val titleEn: String, val titleHi: String) {
    DAILY_MIX("Daily Full Test", "दैनिक पूरा टेस्ट"),
    VOCABULARY("Vocabulary Quiz", "शब्दकोश क्विज़"),
    FILL_BLANKS("Fill in the Blanks", "खाली स्थान भरें"),
    TRANSLATION("Hindi to English", "हिंदी से अंग्रेजी अनुवाद"),
    GRAMMAR_MCQ("Grammar MCQ", "ग्रामर बहुविकल्पीय"),
    SPEAKING_CHALLENGE("Speaking Challenge", "बोलने की चुनौती")
}

data class QuizQuestion(
    val id: String,
    val category: QuizCategory,
    val promptEn: String,
    val promptHi: String,
    val targetAnswer: String,
    val options: List<String> = emptyList(),
    val explanationHi: String
)

data class DialogueTurn(
    val speaker: String,
    val isUserTurn: Boolean,
    val english: String,
    val hindi: String,
    val hintHi: String = "",
    val suggestedReplies: List<String> = emptyList()
)

data class ConversationScenario(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val level: LearningLevel,
    val iconKey: String,
    val descriptionHi: String,
    val turns: List<DialogueTurn>
)
