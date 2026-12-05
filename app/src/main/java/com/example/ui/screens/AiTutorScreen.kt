package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.local.AiChatMessageEntity
import com.example.data.local.UserAccountEntity
import com.example.data.model.LearningLevel
import com.example.service.SpeechAndAudioManager
import com.example.ui.components.FirebaseSampleAiNoticeBanner
import com.example.ui.components.MicRecordButton
import com.example.ui.components.SpeakAudioControls
import com.example.ui.theme.HindiFontFamily
import com.example.ui.theme.SuccessGreen
import com.example.ui.viewmodel.AiTutorViewModel

@Composable
fun AiTutorScreen(
    user: UserAccountEntity,
    aiTutorViewModel: AiTutorViewModel,
    speechManager: SpeechAndAudioManager,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val level = LearningLevel.safeValueOf(user.levelName)
    val selectedTopic by aiTutorViewModel.selectedTopic.collectAsStateWithLifecycle()
    val messages by aiTutorViewModel.messages.collectAsStateWithLifecycle()
    val isThinking by aiTutorViewModel.isThinking.collectAsStateWithLifecycle()
    val practiceSentences by aiTutorViewModel.latestPracticeSentences.collectAsStateWithLifecycle()

    val isListening by speechManager.isListening.collectAsStateWithLifecycle()
    val partialText by speechManager.partialText.collectAsStateWithLifecycle()
    val speechError by speechManager.speechError.collectAsStateWithLifecycle()

    var inputText by remember { mutableStateOf("") }
    var showFiveSentences by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()

    LaunchedEffect(user.id, selectedTopic) {
        aiTutorViewModel.ensureStarterLoaded(user.id, level)
    }

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            speechManager.startListening { transcript ->
                aiTutorViewModel.sendUserMessage(user.id, transcript, level, usedVoice = true)
            }
        }
    }

    fun toggleVoiceInput() {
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
                aiTutorViewModel.sendUserMessage(user.id, transcript, level, usedVoice = true)
            }
        } else {
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Teacher Header + Firebase Sample Notice + Topics
        Surface(
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(R.drawable.img_ai_teacher),
                        contentDescription = "AI English Teacher",
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "AI English Teacher",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "आपका मित्रवत हिंदी-अंग्रेजी शिक्षक (${level.titleEn})",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontFamily = HindiFontFamily
                        )
                    }
                    IconButton(
                        onClick = { showFiveSentences = !showFiveSentences },
                        modifier = Modifier.testTag("toggle_5_sentences")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lightbulb,
                            contentDescription = "5 Practice Sentences",
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                    IconButton(
                        onClick = { aiTutorViewModel.resetTopic(user.id, level) },
                        modifier = Modifier.testTag("reset_ai_topic")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = "Restart conversation"
                        )
                    }
                }

                FirebaseSampleAiNoticeBanner()

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(aiTutorViewModel.topics) { (topicEn, topicHi) ->
                        FilterChip(
                            selected = selectedTopic == topicEn,
                            onClick = { aiTutorViewModel.selectTopic(topicEn, user.id, level) },
                            label = { Text(topicHi, fontFamily = HindiFontFamily) },
                            modifier = Modifier.testTag("ai_topic_${topicEn.take(8).lowercase()}")
                        )
                    }
                }
            }
        }

        // Optional 5 Practice Sentences Drawer Card
        if (showFiveSentences && practiceSentences.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "इस पाठ के बाद 5 अभ्यास वाक्य (5 Practice Sentences):",
                        style = MaterialTheme.typography.titleSmall,
                        fontFamily = HindiFontFamily
                    )
                    practiceSentences.forEachIndexed { idx, line ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${idx + 1}. $line",
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.weight(1f)
                            )
                            SpeakAudioControls(
                                onPlayNormal = { speechManager.speak(line, slow = false) },
                                onPlaySlow = { speechManager.speak(line, slow = true) }
                            )
                        }
                    }
                }
            }
        }

        // Conversation Messages
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages, key = { it.id }) { msg ->
                AiChatBubble(
                    message = msg,
                    onPlayNormal = { speechManager.speak(msg.englishText, slow = false) },
                    onPlaySlow = { speechManager.speak(msg.englishText, slow = true) },
                    onPlaySuggestion = {
                        if (msg.betterSuggestion.isNotBlank()) {
                            speechManager.speak(msg.betterSuggestion, slow = false)
                        }
                    }
                )
            }

            if (isThinking) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Text(
                            text = "AI शिक्षक जवाब तैयार कर रहे हैं...",
                            style = MaterialTheme.typography.bodySmall,
                            fontFamily = HindiFontFamily
                        )
                    }
                }
            }
        }

        // Bottom Voice & Text Bar
        Surface(
            tonalElevation = 4.dp,
            shadowElevation = 6.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (isListening) {
                    Text(
                        text = if (partialText.isNotBlank()) "सुन रहा हूँ: $partialText" else "बोलिए... मैं ध्यान से सुन रहा हूँ",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontFamily = HindiFontFamily
                    )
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
                        onToggleRecord = { toggleVoiceInput() }
                    )
                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        placeholder = { Text("अंग्रेजी में बोलें या लिखें...") },
                        singleLine = false,
                        maxLines = 3,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("ai_chat_input")
                    )
                    FilledIconButton(
                        onClick = {
                            if (inputText.isNotBlank()) {
                                aiTutorViewModel.sendUserMessage(user.id, inputText, level, usedVoice = false)
                                inputText = ""
                            }
                        },
                        enabled = inputText.isNotBlank() && !isThinking,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("ai_chat_send_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Send reply")
                    }
                }
            }
        }
    }
}

@Composable
private fun AiChatBubble(
    message: AiChatMessageEntity,
    onPlayNormal: () -> Unit,
    onPlaySlow: () -> Unit,
    onPlaySuggestion: () -> Unit
) {
    val isUser = message.isFromUser
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(0.9f),
            colors = CardDefaults.cardColors(
                containerColor = if (isUser) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(18.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (isUser) {
                    Text(
                        text = message.englishText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    if (message.correctedSentence.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = SuccessGreen.copy(alpha = 0.13f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = SuccessGreen,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = "सही वाक्य (Polite Correction):",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SuccessGreen,
                                        fontFamily = HindiFontFamily
                                    )
                                    Text(
                                        text = message.correctedSentence,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }

                    if (message.hindiExplanation.isNotBlank()) {
                        Text(
                            text = message.hindiExplanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontFamily = HindiFontFamily
                        )
                    }

                    if (message.betterSuggestion.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "बेहतर स्वाभाविक वाक्य (Better Way):",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontFamily = HindiFontFamily
                                    )
                                    Text(
                                        text = message.betterSuggestion,
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                                IconButton(onClick = onPlaySuggestion) {
                                    Icon(
                                        imageVector = Icons.Rounded.Lightbulb,
                                        contentDescription = "Listen better suggestion"
                                    )
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = message.englishText,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(Modifier.width(6.dp))
                        SpeakAudioControls(
                            onPlayNormal = onPlayNormal,
                            onPlaySlow = onPlaySlow
                        )
                    }
                }
            }
        }
    }
}
