package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.local.LearnedWordEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.UserAccountEntity
import com.example.data.model.AppLanguage
import com.example.data.model.DailyLesson
import com.example.data.model.LearningLevel
import com.example.data.model.VocabWord
import com.example.service.PronunciationEvaluator
import com.example.service.PronunciationResult
import com.example.service.SpeechAndAudioManager
import com.example.ui.components.BilingualSectionHeader
import com.example.ui.components.MicRecordButton
import com.example.ui.components.PronunciationFeedbackCard
import com.example.ui.components.SpeakAudioControls
import com.example.ui.theme.HindiFontFamily
import com.example.ui.theme.SuccessGreen

@Composable
fun HomeScreen(
    user: UserAccountEntity,
    appLanguage: AppLanguage,
    selectedLevel: LearningLevel,
    lessonsForLevel: List<DailyLesson>,
    completedDays: Set<Int>,
    onSelectLevel: (LearningLevel) -> Unit,
    onOpenLesson: (Int) -> Unit,
    onOpenAiTutor: () -> Unit,
    onOpenPractice: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHindiFirst = appLanguage == AppLanguage.HINDI_FIRST
    val todayLesson = lessonsForLevel.firstOrNull { it.dayNumber == user.currentDay }
        ?: lessonsForLevel.first()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Greeting & Streak Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isHindiFirst) "नमस्ते, ${user.name}!" else "Hello, ${user.name}!",
                        style = MaterialTheme.typography.headlineSmall,
                        fontFamily = if (isHindiFirst) HindiFontFamily else MaterialTheme.typography.headlineSmall.fontFamily
                    )
                    Text(
                        text = "दिन ${user.currentDay} / 90 • ${LearningLevel.safeValueOf(user.levelName).titleEn}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontFamily = HindiFontFamily
                    )
                }
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.testTag("home_streak_badge")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocalFireDepartment,
                            contentDescription = "Learning streak",
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = "${user.streakDays}d",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // 90-Day Hero Progress Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
            ) {
                Image(
                    painter = painterResource(R.drawable.img_hero_banner),
                    contentDescription = "90 day journey banner",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(168.dp),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.horizontalGradient(
                                listOf(Color(0xE60F172A), Color(0x991E3A8A))
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (isHindiFirst) "आज का पाठ • दिन ${user.currentDay}" else "Today's Lesson • Day ${user.currentDay}",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color(0xFFFBBF24),
                        fontFamily = HindiFontFamily
                    )
                    Text(
                        text = todayLesson.titleEn,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = todayLesson.titleHi,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFE2E8F0),
                        fontFamily = HindiFontFamily
                    )
                    Spacer(Modifier.height(2.dp))
                    Button(
                        onClick = { onOpenLesson(user.currentDay) },
                        modifier = Modifier.testTag("start_today_lesson_button")
                    ) {
                        Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(if (isHindiFirst) "पाठ शुरू करें (Start)" else "Start Lesson")
                    }
                }
            }
        }

        // Quick Action Row: AI Teacher & Daily Quiz
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onOpenAiTutor() }
                        .testTag("home_ai_teacher_card"),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (isHindiFirst) "AI से बात करें" else "AI Speaking Tutor",
                            style = MaterialTheme.typography.titleSmall,
                            fontFamily = HindiFontFamily
                        )
                        Text(
                            text = "बोलकर अभ्यास & सुधार",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                            fontFamily = HindiFontFamily
                        )
                    }
                }

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onOpenPractice() }
                        .testTag("home_daily_quiz_card"),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Quiz,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary
                        )
                        Text(
                            text = if (isHindiFirst) "दैनिक अभ्यास" else "Daily Quiz",
                            style = MaterialTheme.typography.titleSmall,
                            fontFamily = HindiFontFamily
                        )
                        Text(
                            text = "क्विज़, अनुवाद & बोलना",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f),
                            fontFamily = HindiFontFamily
                        )
                    }
                }
            }
        }

        // 90-Day Overall Bar
        item {
            val completedCount = completedDays.size
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "90-दिन की यात्रा (${completedCount}/90 पाठ पूर्ण)",
                            style = MaterialTheme.typography.titleSmall,
                            fontFamily = HindiFontFamily
                        )
                        Text(
                            text = "${user.totalWordsLearned} शब्द",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontFamily = HindiFontFamily
                        )
                    }
                    LinearProgressIndicator(
                        progress = { (completedCount / 90f).coerceIn(0.02f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(8.dp))
                    )
                }
            }
        }

        // Level Selector (Beginner / Intermediate / Advanced)
        item {
            BilingualSectionHeader(
                titleEn = "90-Day Curriculum Levels",
                titleHi = "सीखने का स्तर चुनें",
                isHindiFirst = isHindiFirst
            )
            Spacer(Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(LearningLevel.entries) { level ->
                    FilterChip(
                        selected = selectedLevel == level,
                        onClick = { onSelectLevel(level) },
                        label = { Text("${level.titleEn} (${level.dayRange.first}–${level.dayRange.last})") },
                        modifier = Modifier.testTag("level_chip_${level.name.lowercase()}")
                    )
                }
            }
            Spacer(Modifier.height(4.dp))
            Text(
                text = selectedLevel.subtitleHi,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontFamily = HindiFontFamily
            )
        }

        // Lessons List for Selected Level
        items(lessonsForLevel, key = { it.dayNumber }) { lesson ->
            val isDone = lesson.dayNumber in completedDays
            val isCurrent = lesson.dayNumber == user.currentDay
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenLesson(lesson.dayNumber) }
                    .testTag("lesson_card_day_${lesson.dayNumber}"),
                colors = CardDefaults.cardColors(
                    containerColor = if (isCurrent) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    else MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = if (isCurrent) 3.dp else 1.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(
                                if (isDone) SuccessGreen.copy(alpha = 0.15f)
                                else MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${lesson.dayNumber}",
                            style = MaterialTheme.typography.titleMedium,
                            color = if (isDone) SuccessGreen else MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = lesson.titleEn,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "${lesson.titleHi} • 10 शब्द",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontFamily = HindiFontFamily
                        )
                    }
                    Icon(
                        imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = if (isDone) "Completed" else "Open lesson",
                        tint = if (isDone) SuccessGreen else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonDetailScreen(
    lesson: DailyLesson,
    learnedWords: List<LearnedWordEntity>,
    lessonProgress: List<LessonProgressEntity>,
    speechManager: SpeechAndAudioManager,
    onMarkWordLearned: (VocabWord) -> Unit,
    onCompleteLesson: () -> Unit,
    onAddSpeakingMinute: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var activeTab by remember { mutableIntStateOf(0) }
    val learnedSet = remember(learnedWords) { learnedWords.map { it.word }.toSet() }
    val isLessonCompleted = remember(lessonProgress, lesson.dayNumber) {
        lessonProgress.any { it.dayNumber == lesson.dayNumber && it.isCompleted }
    }

    val isListening by speechManager.isListening.collectAsStateWithLifecycle()
    val speechError by speechManager.speechError.collectAsStateWithLifecycle()
    var activeSentenceIndex by remember { mutableIntStateOf(0) }
    var manualSpokenInput by remember { mutableStateOf("") }
    var pronunciationResult by remember { mutableStateOf<PronunciationResult?>(null) }

    val targetPractice = lesson.practiceSentences.getOrElse(activeSentenceIndex) {
        lesson.practiceSentences.first()
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            speechManager.startListening { transcript ->
                pronunciationResult = PronunciationEvaluator.evaluate(transcript, targetPractice.english)
                onAddSpeakingMinute()
            }
        }
    }

    fun triggerMicForPractice() {
        if (isListening) {
            speechManager.stopListening()
            return
        }
        val hasPerm = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (hasPerm) {
            speechManager.startListening { transcript ->
                pronunciationResult = PronunciationEvaluator.evaluate(transcript, targetPractice.english)
                onAddSpeakingMinute()
            }
        } else {
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Day ${lesson.dayNumber}: ${lesson.titleEn}",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = lesson.titleHi,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontFamily = HindiFontFamily
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("lesson_back_button")) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            PrimaryTabRow(selectedTabIndex = activeTab) {
                Tab(
                    selected = activeTab == 0,
                    onClick = { activeTab = 0 },
                    text = { Text("10 शब्द") },
                    modifier = Modifier.testTag("lesson_tab_words")
                )
                Tab(
                    selected = activeTab == 1,
                    onClick = { activeTab = 1 },
                    text = { Text("वाक्य & ग्रामर") },
                    modifier = Modifier.testTag("lesson_tab_grammar")
                )
                Tab(
                    selected = activeTab == 2,
                    onClick = { activeTab = 2 },
                    text = { Text("बोलें (5 वाक्य)") },
                    modifier = Modifier.testTag("lesson_tab_practice")
                )
            }

            when (activeTab) {
                0 -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(lesson.words, key = { it.word }) { word ->
                            val isLearned = word.word in learnedSet
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    text = word.word,
                                                    style = MaterialTheme.typography.titleLarge,
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                                Spacer(Modifier.width(8.dp))
                                                Surface(
                                                    shape = RoundedCornerShape(8.dp),
                                                    color = MaterialTheme.colorScheme.secondaryContainer
                                                ) {
                                                    Text(
                                                        text = word.partOfSpeech,
                                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                                        style = MaterialTheme.typography.labelSmall
                                                    )
                                                }
                                            }
                                            Text(
                                                text = "उच्चारण: ${word.phonetic} • अर्थ: ${word.hindiMeaning}",
                                                style = MaterialTheme.typography.titleSmall,
                                                fontFamily = HindiFontFamily
                                            )
                                        }
                                        SpeakAudioControls(
                                            onPlayNormal = { speechManager.speak("${word.word}. ${word.englishExample}", slow = false) },
                                            onPlaySlow = { speechManager.speak("${word.word}. ${word.englishExample}", slow = true) }
                                        )
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(10.dp)) {
                                            Text(word.englishExample, style = MaterialTheme.typography.bodyMedium)
                                            Text(
                                                word.hindiExample,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                fontFamily = HindiFontFamily
                                            )
                                        }
                                    }
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.End
                                    ) {
                                        FilterChip(
                                            selected = isLearned,
                                            onClick = { onMarkWordLearned(word) },
                                            leadingIcon = {
                                                Icon(
                                                    imageVector = if (isLearned) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            },
                                            label = { Text(if (isLearned) "याद हो गया ✓" else "सीखा हुआ चिह्नित करें") }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                1 -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        item {
                            Text(
                                text = "सरल हिंदी में ग्रामर (Grammar in Simple Hindi)",
                                style = MaterialTheme.typography.titleMedium,
                                fontFamily = HindiFontFamily
                            )
                            Spacer(Modifier.height(6.dp))
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Text(
                                        text = "${lesson.grammar.category}: ${lesson.grammar.titleEn}",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = lesson.grammar.titleHi,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontFamily = HindiFontFamily
                                    )
                                    Text(
                                        text = lesson.grammar.explanationHi,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontFamily = HindiFontFamily
                                    )
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = MaterialTheme.colorScheme.surface
                                    ) {
                                        Text(
                                            text = "सूत्र (Formula): ${lesson.grammar.formula}",
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(10.dp),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MaterialTheme.colorScheme.tertiary
                                        )
                                    }
                                    lesson.grammar.examples.forEach { ex ->
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(ex.english, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                                Text(
                                                    ex.hindi,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    fontFamily = HindiFontFamily
                                                )
                                            }
                                            SpeakAudioControls(
                                                onPlayNormal = { speechManager.speak(ex.english, slow = false) },
                                                onPlaySlow = { speechManager.speak(ex.english, slow = true) }
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        item {
                            Text(
                                text = "दैनिक उपयोग के वाक्य (Daily-Use Sentences)",
                                style = MaterialTheme.typography.titleMedium,
                                fontFamily = HindiFontFamily
                            )
                        }

                        items(lesson.dailySentences) { sentence ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(sentence.english, style = MaterialTheme.typography.titleSmall)
                                        Text(
                                            sentence.hindi,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            fontFamily = HindiFontFamily
                                        )
                                        if (sentence.pronunciationHint.isNotBlank()) {
                                            Text(
                                                "बोलने का तरीका: ${sentence.pronunciationHint}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.primary,
                                                fontFamily = HindiFontFamily
                                            )
                                        }
                                    }
                                    SpeakAudioControls(
                                        onPlayNormal = { speechManager.speak(sentence.english, slow = false) },
                                        onPlaySlow = { speechManager.speak(sentence.english, slow = true) }
                                    )
                                }
                            }
                        }
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Text(
                                text = "सुनें और दोहराएँ (Listen & Repeat • 5 अभ्यास वाक्य)",
                                style = MaterialTheme.typography.titleMedium,
                                fontFamily = HindiFontFamily
                            )
                            Text(
                                text = "किसी भी वाक्य को चुनें, ऑडियो सुनें और माइक दबाकर खुद बोलने का अभ्यास करें।",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontFamily = HindiFontFamily
                            )
                        }

                        items(lesson.practiceSentences.indices.toList()) { idx ->
                            val item = lesson.practiceSentences[idx]
                            val isSelected = idx == activeSentenceIndex
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        activeSentenceIndex = idx
                                        pronunciationResult = null
                                        manualSpokenInput = ""
                                    },
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                                    else MaterialTheme.colorScheme.surface
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        "${idx + 1}.",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(item.english, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                                        Text(
                                            item.hindi,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            fontFamily = HindiFontFamily
                                        )
                                    }
                                    SpeakAudioControls(
                                        onPlayNormal = { speechManager.speak(item.english, slow = false) },
                                        onPlaySlow = { speechManager.speak(item.english, slow = true) }
                                    )
                                }
                            }
                        }

                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(12.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "वाक्य #${activeSentenceIndex + 1} बोलें:",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontFamily = HindiFontFamily
                                    )
                                    Text(
                                        text = targetPractice.english,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    MicRecordButton(
                                        isListening = isListening,
                                        onToggleRecord = { triggerMicForPractice() }
                                    )
                                    Text(
                                        text = if (isListening) "सुन रहा हूँ... साफ़ बोलें (रोकने के लिए दबाएँ)"
                                        else "बोलने के लिए माइक दबाएँ",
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

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        OutlinedTextField(
                                            value = manualSpokenInput,
                                            onValueChange = { manualSpokenInput = it },
                                            label = { Text("या यहाँ टाइप करके जांचें") },
                                            singleLine = true,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Button(
                                            onClick = {
                                                if (manualSpokenInput.isNotBlank()) {
                                                    pronunciationResult = PronunciationEvaluator.evaluate(
                                                        manualSpokenInput,
                                                        targetPractice.english
                                                    )
                                                    onAddSpeakingMinute()
                                                }
                                            }
                                        ) {
                                            Text("जांचें")
                                        }
                                    }

                                    pronunciationResult?.let { result ->
                                        PronunciationFeedbackCard(result = result)
                                    }
                                }
                            }
                        }

                        item {
                            Button(
                                onClick = onCompleteLesson,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("complete_lesson_button")
                            ) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = if (isLessonCompleted) "पाठ पूर्ण हो चुका है ✓ (दोबारा सहेजें)"
                                    else "दिन ${lesson.dayNumber} का पाठ पूर्ण करें ✓",
                                    fontFamily = HindiFontFamily
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
