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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.BusinessCenter
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Flight
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.SupportAgent
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.ConversationProgressEntity
import com.example.data.model.AppLanguage
import com.example.data.model.ConversationScenario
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
fun ConversationListScreen(
    scenarios: List<ConversationScenario>,
    progressList: List<ConversationProgressEntity>,
    appLanguage: AppLanguage,
    onOpenScenario: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val isHindiFirst = appLanguage == AppLanguage.HINDI_FIRST
    val progressMap = remember(progressList) { progressList.associateBy { it.scenarioId } }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            BilingualSectionHeader(
                titleEn = "Real-Life Conversations",
                titleHi = "वास्तविक जीवन की बातचीत (9 स्थितियाँ)",
                isHindiFirst = isHindiFirst
            )
            Text(
                text = "ऑफिस, इंटरव्यू, शॉपिंग, यात्रा और दोस्तों के साथ बोलने का अभ्यास करें।",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontFamily = HindiFontFamily
            )
        }

        items(scenarios, key = { it.id }) { scenario ->
            val icon = when (scenario.iconKey) {
                "person" -> Icons.Rounded.Person
                "group" -> Icons.Rounded.Group
                "work" -> Icons.Rounded.Work
                "badge" -> Icons.Rounded.Badge
                "support" -> Icons.Rounded.SupportAgent
                "shopping" -> Icons.Rounded.ShoppingBag
                "flight" -> Icons.Rounded.Flight
                "phone" -> Icons.Rounded.Phone
                else -> Icons.Rounded.BusinessCenter
            }
            val progress = progressMap[scenario.id]
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenScenario(scenario.id) }
                    .testTag("scenario_card_${scenario.id}"),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(11.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isHindiFirst) scenario.titleHi else scenario.titleEn,
                                style = MaterialTheme.typography.titleMedium,
                                fontFamily = if (isHindiFirst) HindiFontFamily else MaterialTheme.typography.titleMedium.fontFamily
                            )
                        }
                        Text(
                            text = "${scenario.titleEn} • ${scenario.level.titleEn}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = scenario.descriptionHi,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontFamily = HindiFontFamily
                        )
                        if (progress != null && progress.completedCount > 0) {
                            Text(
                                text = "${progress.completedCount} बार पूर्ण • Best: ${progress.bestAccuracy}%",
                                style = MaterialTheme.typography.labelSmall,
                                color = SuccessGreen,
                                fontFamily = HindiFontFamily
                            )
                        }
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = "Open scenario"
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConversationDetailScreen(
    scenario: ConversationScenario,
    speechManager: SpeechAndAudioManager,
    onCompleted: (Int) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var visibleCount by remember(scenario.id) { mutableIntStateOf(1) }
    var replyInput by remember(scenario.id) { mutableStateOf("") }
    var lastPronunciation by remember(scenario.id) { mutableStateOf<PronunciationResult?>(null) }
    val accuracyScores = remember(scenario.id) { mutableStateListOf<Int>() }
    var isScenarioFinished by remember(scenario.id) { mutableStateOf(false) }

    val isListening by speechManager.isListening.collectAsStateWithLifecycle()
    val speechError by speechManager.speechError.collectAsStateWithLifecycle()

    val currentTurn = scenario.turns.getOrNull(visibleCount - 1)

    LaunchedEffect(visibleCount, scenario.id) {
        val turn = scenario.turns.getOrNull(visibleCount - 1)
        if (turn != null && !turn.isUserTurn) {
            speechManager.speak(turn.english, slow = false)
            // Automatically reveal the next user turn prompt if available
            if (visibleCount < scenario.turns.size && scenario.turns[visibleCount].isUserTurn) {
                visibleCount++
            }
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            speechManager.startListening { transcript ->
                replyInput = transcript
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(scenario.titleEn, style = MaterialTheme.typography.titleMedium)
                        Text(
                            scenario.titleHi,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontFamily = HindiFontFamily
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("scenario_back_button")) {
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
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(scenario.turns.take(visibleCount)) { turn ->
                    val isUser = turn.isUserTurn
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                    ) {
                        Card(
                            modifier = Modifier.fillMaxWidth(0.88f),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isUser) MaterialTheme.colorScheme.primaryContainer
                                else MaterialTheme.colorScheme.surface
                            ),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (isUser) "आपकी बारी (Your Turn)" else turn.speaker,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontFamily = HindiFontFamily
                                    )
                                    SpeakAudioControls(
                                        onPlayNormal = { speechManager.speak(turn.english, slow = false) },
                                        onPlaySlow = { speechManager.speak(turn.english, slow = true) }
                                    )
                                }
                                Text(
                                    text = turn.english,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = turn.hindi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontFamily = HindiFontFamily
                                )
                                if (isUser && turn.hintHi.isNotBlank()) {
                                    Text(
                                        text = "सुझाव: ${turn.hintHi}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.tertiary,
                                        fontFamily = HindiFontFamily
                                    )
                                }
                            }
                        }
                    }
                }

                lastPronunciation?.let { res ->
                    item {
                        PronunciationFeedbackCard(result = res)
                    }
                }
            }

            // Bottom Interactive Area
            Surface(
                tonalElevation = 4.dp,
                shadowElevation = 6.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (isScenarioFinished) {
                        val avg = if (accuracyScores.isNotEmpty()) accuracyScores.average().toInt() else 85
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessGreen)
                            Text(
                                text = "बातचीत अभ्यास पूर्ण! औसत सटीकता: $avg%",
                                style = MaterialTheme.typography.titleSmall,
                                color = SuccessGreen,
                                fontFamily = HindiFontFamily
                            )
                        }
                        Button(
                            onClick = onBack,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("सभी स्थितियों पर वापस जाएँ")
                        }
                    } else if (currentTurn != null && currentTurn.isUserTurn) {
                        if (currentTurn.suggestedReplies.isNotEmpty()) {
                            Text(
                                text = "सुझाए गए जवाब (बोलने या चुनने के लिए टैप करें):",
                                style = MaterialTheme.typography.labelMedium,
                                fontFamily = HindiFontFamily
                            )
                            currentTurn.suggestedReplies.forEach { reply ->
                                OutlinedButton(
                                    onClick = { replyInput = reply },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(reply, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }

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
                                            speechManager.startListening { replyInput = it }
                                        } else {
                                            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                        }
                                    }
                                }
                            )
                            OutlinedTextField(
                                value = replyInput,
                                onValueChange = { replyInput = it },
                                label = { Text("बोलें या जवाब लिखें") },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("scenario_reply_input")
                            )
                            Button(
                                onClick = {
                                    val target = currentTurn.english
                                    val spoken = replyInput.ifBlank { target }
                                    val eval = PronunciationEvaluator.evaluate(spoken, target)
                                    lastPronunciation = eval
                                    accuracyScores.add(eval.accuracyPercent)
                                    replyInput = ""
                                    if (visibleCount < scenario.turns.size) {
                                        visibleCount++
                                    } else {
                                        isScenarioFinished = true
                                        val avg = accuracyScores.average().toInt()
                                        onCompleted(avg)
                                    }
                                },
                                modifier = Modifier.testTag("scenario_send_reply")
                            ) {
                                Text("बोलें/भेजें")
                            }
                        }
                    }
                }
            }
        }
    }
}
