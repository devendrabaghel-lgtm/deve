package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Spellcheck
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.QuizResultEntity
import com.example.data.local.UserAccountEntity
import com.example.data.model.AppLanguage
import com.example.data.model.LearningLevel
import com.example.data.model.QuizCategory
import com.example.data.model.QuizQuestion
import com.example.service.PronunciationEvaluator
import com.example.service.SpeechAndAudioManager
import com.example.ui.components.BilingualSectionHeader
import com.example.ui.components.MicRecordButton
import com.example.ui.components.SpeakAudioControls
import com.example.ui.theme.HindiFontFamily
import com.example.ui.theme.SuccessGreen

@Composable
fun PracticeQuizScreen(
    user: UserAccountEntity,
    appLanguage: AppLanguage,
    quizResults: List<QuizResultEntity>,
    speechManager: SpeechAndAudioManager,
    getQuestions: (QuizCategory, Int, LearningLevel) -> List<QuizQuestion>,
    onQuizCompleted: (QuizCategory, Int, Int) -> Unit,
    onAddSpeakingMinute: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val level = LearningLevel.safeValueOf(user.levelName)
    val isHindiFirst = appLanguage == AppLanguage.HINDI_FIRST

    var activeCategory by remember { mutableStateOf<QuizCategory?>(null) }
    var questions by remember { mutableStateOf<List<QuizQuestion>>(emptyList()) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var typedAnswer by remember { mutableStateOf("") }
    var isAnswerChecked by remember { mutableStateOf(false) }
    var isLastCorrect by remember { mutableStateOf(false) }
    var showSummary by remember { mutableStateOf(false) }

    val isListening by speechManager.isListening.collectAsStateWithLifecycle()
    val speechError by speechManager.speechError.collectAsStateWithLifecycle()

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            speechManager.startListening { transcript ->
                typedAnswer = transcript
                onAddSpeakingMinute()
            }
        }
    }

    fun startQuiz(category: QuizCategory) {
        activeCategory = category
        questions = getQuestions(category, user.currentDay, level)
        currentIndex = 0
        score = 0
        selectedOption = null
        typedAnswer = ""
        isAnswerChecked = false
        showSummary = false
    }

    if (activeCategory == null) {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                BilingualSectionHeader(
                    titleEn = "Daily Practice & Tests",
                    titleHi = "दैनिक अभ्यास और टेस्ट",
                    isHindiFirst = isHindiFirst
                )
                Text(
                    text = "Day ${user.currentDay} • ${level.titleEn} स्तर के अनुसार प्रश्न",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontFamily = HindiFontFamily
                )
            }

            items(QuizCategory.entries) { category ->
                val icon = when (category) {
                    QuizCategory.DAILY_MIX -> Icons.Rounded.EmojiEvents
                    QuizCategory.VOCABULARY -> Icons.Rounded.Spellcheck
                    QuizCategory.FILL_BLANKS -> Icons.Rounded.Quiz
                    QuizCategory.TRANSLATION -> Icons.Rounded.Translate
                    QuizCategory.GRAMMAR_MCQ -> Icons.Rounded.CheckCircle
                    QuizCategory.SPEAKING_CHALLENGE -> Icons.Rounded.Mic
                }
                val isFeatured = category == QuizCategory.DAILY_MIX
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { startQuiz(category) }
                        .testTag("quiz_category_${category.name.lowercase()}"),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isFeatured) MaterialTheme.colorScheme.primaryContainer
                        else MaterialTheme.colorScheme.surface
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = if (isFeatured) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(30.dp)
                        )
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isHindiFirst) category.titleHi else category.titleEn,
                                style = MaterialTheme.typography.titleMedium,
                                fontFamily = if (isHindiFirst) HindiFontFamily else MaterialTheme.typography.titleMedium.fontFamily
                            )
                            Text(
                                text = if (isHindiFirst) category.titleEn else category.titleHi,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Button(onClick = { startQuiz(category) }) {
                            Text("शुरू करें")
                        }
                    }
                }
            }

            if (quizResults.isNotEmpty()) {
                item {
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "पिछले टेस्ट के परिणाम (Recent Scores)",
                        style = MaterialTheme.typography.titleMedium,
                        fontFamily = HindiFontFamily
                    )
                }
                items(quizResults.take(5)) { result ->
                    val pct = if (result.totalQuestions > 0) (result.score * 100) / result.totalQuestions else 0
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(result.quizTitle, style = MaterialTheme.typography.titleSmall)
                                Text(
                                    "+${result.grammarGain}% ग्रामर सुधार",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SuccessGreen,
                                    fontFamily = HindiFontFamily
                                )
                            }
                            Text(
                                text = "${result.score}/${result.totalQuestions} ($pct%)",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
        return
    }

    if (showSummary) {
        val cat = activeCategory!!
        val pct = if (questions.isNotEmpty()) (score * 100) / questions.size else 0
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Rounded.EmojiEvents,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(72.dp)
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = if (pct >= 70) "शाबाश! शानदार प्रदर्शन!" else "अच्छा प्रयास! अभ्यास जारी रखें!",
                style = MaterialTheme.typography.headlineSmall,
                fontFamily = HindiFontFamily
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "आपका स्कोर: $score / ${questions.size} ($pct%)",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                fontFamily = HindiFontFamily
            )
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = { startQuiz(cat) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("फिर से खेलें (Retry)")
            }
            Spacer(Modifier.height(10.dp))
            OutlinedButton(
                onClick = { activeCategory = null },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("सभी अभ्यास देखें")
            }
        }
        return
    }

    val question = questions.getOrNull(currentIndex)
    if (question == null) {
        activeCategory = null
        return
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { activeCategory = null }) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Exit quiz")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${activeCategory!!.titleHi} (${currentIndex + 1}/${questions.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontFamily = HindiFontFamily
                )
                LinearProgressIndicator(
                    progress = { (currentIndex + 1f) / questions.size.coerceAtLeast(1) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(6.dp))
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = question.promptHi,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontFamily = HindiFontFamily
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = question.promptEn,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.weight(1f)
                    )
                    if (question.category != QuizCategory.TRANSLATION) {
                        SpeakAudioControls(
                            onPlayNormal = { speechManager.speak(question.promptEn.replace("___", "blank"), slow = false) },
                            onPlaySlow = { speechManager.speak(question.promptEn.replace("___", "blank"), slow = true) }
                        )
                    }
                }
            }
        }

        if (question.options.isNotEmpty()) {
            question.options.forEach { option ->
                val isSelected = selectedOption == option
                val containerColor = when {
                    !isAnswerChecked && isSelected -> MaterialTheme.colorScheme.primaryContainer
                    isAnswerChecked && option == question.targetAnswer -> SuccessGreen.copy(alpha = 0.2f)
                    isAnswerChecked && isSelected && option != question.targetAnswer -> MaterialTheme.colorScheme.errorContainer
                    else -> MaterialTheme.colorScheme.surface
                }
                Surface(
                    onClick = { if (!isAnswerChecked) selectedOption = option },
                    shape = RoundedCornerShape(14.dp),
                    color = containerColor,
                    tonalElevation = 1.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_option_$option")
                ) {
                    Text(
                        text = option,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        style = MaterialTheme.typography.bodyLarge,
                        fontFamily = HindiFontFamily
                    )
                }
            }
        } else {
            // Translation or Speaking Challenge input
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    MicRecordButton(
                        isListening = isListening,
                        onToggleRecord = {
                            if (isListening) speechManager.stopListening()
                            else {
                                val hasPerm = ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.RECORD_AUDIO
                                ) == PackageManager.PERMISSION_GRANTED
                                if (hasPerm) {
                                    speechManager.startListening {
                                        typedAnswer = it
                                        onAddSpeakingMinute()
                                    }
                                } else {
                                    permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                }
                            }
                        }
                    )
                    Text(
                        text = if (isListening) "सुन रहा हूँ... अंग्रेजी में बोलें" else "माइक से बोलें या नीचे लिखें",
                        style = MaterialTheme.typography.bodySmall,
                        fontFamily = HindiFontFamily
                    )
                    if (!speechError.isNullOrBlank()) {
                        Text(
                            text = speechError!!,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                            fontFamily = HindiFontFamily
                        )
                    }
                    OutlinedTextField(
                        value = typedAnswer,
                        onValueChange = { if (!isAnswerChecked) typedAnswer = it },
                        label = { Text("अंग्रेजी उत्तर (Your English Answer)") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("quiz_text_answer")
                    )
                }
            }
        }

        if (isAnswerChecked) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (isLastCorrect) SuccessGreen.copy(alpha = 0.14f)
                else MaterialTheme.colorScheme.secondaryContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = if (isLastCorrect) "सही जवाब! ✓" else "सही उत्तर: ${question.targetAnswer}",
                        style = MaterialTheme.typography.titleSmall,
                        color = if (isLastCorrect) SuccessGreen else MaterialTheme.colorScheme.onSecondaryContainer,
                        fontFamily = HindiFontFamily
                    )
                    Text(
                        text = question.explanationHi,
                        style = MaterialTheme.typography.bodyMedium,
                        fontFamily = HindiFontFamily
                    )
                }
            }
        }

        Spacer(Modifier.weight(1f))

        Button(
            onClick = {
                if (!isAnswerChecked) {
                    val correct = if (question.options.isNotEmpty()) {
                        selectedOption == question.targetAnswer
                    } else {
                        PronunciationEvaluator.evaluate(typedAnswer, question.targetAnswer).accuracyPercent >= 65
                    }
                    if (correct) score++
                    isLastCorrect = correct
                    isAnswerChecked = true
                } else {
                    if (currentIndex + 1 < questions.size) {
                        currentIndex++
                        selectedOption = null
                        typedAnswer = ""
                        isAnswerChecked = false
                    } else {
                        onQuizCompleted(activeCategory!!, score, questions.size)
                        showSummary = true
                    }
                }
            },
            enabled = isAnswerChecked || selectedOption != null || typedAnswer.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("quiz_action_button")
        ) {
            Text(
                text = when {
                    !isAnswerChecked -> "उत्तर जांचें (Check)"
                    currentIndex + 1 < questions.size -> "अगला प्रश्न (Next)"
                    else -> "परिणाम देखें (Finish)"
                },
                fontFamily = HindiFontFamily
            )
        }
    }
}
