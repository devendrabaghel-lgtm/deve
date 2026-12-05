package com.example.ui.screens

import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Spellcheck
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.LessonProgressEntity
import com.example.data.local.QuizResultEntity
import com.example.data.local.UserAccountEntity
import com.example.data.model.AppLanguage
import com.example.data.model.LearningLevel
import com.example.data.model.ThemeMode
import com.example.ui.components.BilingualSectionHeader
import com.example.ui.theme.HindiFontFamily
import com.example.ui.theme.SuccessGreen

@Composable
fun ProgressAndSettingsScreen(
    user: UserAccountEntity,
    lessonProgress: List<LessonProgressEntity>,
    quizResults: List<QuizResultEntity>,
    themeMode: ThemeMode,
    appLanguage: AppLanguage,
    onSetThemeMode: (ThemeMode) -> Unit,
    onSetAppLanguage: (AppLanguage) -> Unit,
    onSwitchLevel: (LearningLevel) -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isHindiFirst = appLanguage == AppLanguage.HINDI_FIRST
    val completedLessonsCount = lessonProgress.count { it.isCompleted }
    val avgQuizScore = if (quizResults.isEmpty()) 0 else {
        quizResults.map {
            if (it.totalQuestions > 0) (it.score * 100) / it.totalQuestions else 0
        }.average().toInt()
    }
    val overallProgressPercent = (((completedLessonsCount / 90f) * 50f) +
        ((user.grammarScore / 100f) * 30f) +
        ((user.totalWordsLearned.coerceAtMost(300) / 300f) * 20f)).toInt().coerceIn(5, 100)

    val currentLevel = LearningLevel.safeValueOf(user.levelName)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            BilingualSectionHeader(
                titleEn = "Your 90-Day Progress Dashboard",
                titleHi = "आपकी प्रगति डैशबोर्ड (90-दिन लक्ष्य)",
                isHindiFirst = isHindiFirst
            )
        }

        // Overall Learning Progress Banner
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "समग्र सीखने की प्रगति (Overall Progress)",
                                style = MaterialTheme.typography.titleSmall,
                                fontFamily = HindiFontFamily
                            )
                            Text(
                                text = "${user.name} • ${currentLevel.titleEn} (Day ${user.currentDay}/90)",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                            )
                        }
                        Text(
                            text = "$overallProgressPercent%",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    LinearProgressIndicator(
                        progress = { overallProgressPercent / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(8.dp))
                    )
                }
            }
        }

        // 2x2 Metrics Grid
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatMetricCard(
                    icon = Icons.Rounded.Spellcheck,
                    title = "सीखे गए शब्द\n(Total Words)",
                    value = "${user.totalWordsLearned}",
                    accent = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                StatMetricCard(
                    icon = Icons.Rounded.LocalFireDepartment,
                    title = "दैनिक स्ट्रीक\n(Daily Streak)",
                    value = "${user.streakDays} दिन",
                    accent = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatMetricCard(
                    icon = Icons.Rounded.Mic,
                    title = "बोलने का समय\n(Speaking Time)",
                    value = "${user.speakingMinutes} min",
                    accent = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.weight(1f)
                )
                StatMetricCard(
                    icon = Icons.Rounded.AutoGraph,
                    title = "ग्रामर सुधार\n(Grammar Score)",
                    value = "${user.grammarScore}%",
                    accent = SuccessGreen,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Quiz Scores Bar Chart (Canvas)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Quiz, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "क्विज़ स्कोर (Quiz Scores)",
                                style = MaterialTheme.typography.titleMedium,
                                fontFamily = HindiFontFamily
                            )
                        }
                        Text(
                            text = if (quizResults.isEmpty()) "No tests yet" else "Avg: $avgQuizScore%",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    if (quizResults.isEmpty()) {
                        Text(
                            text = "पहला दैनिक क्विज़ पूरा करें — आपके स्कोर का चार्ट यहाँ दिखेगा।",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontFamily = HindiFontFamily
                        )
                    } else {
                        val barColor = MaterialTheme.colorScheme.primary
                        val trackColor = MaterialTheme.colorScheme.surfaceVariant
                        val recent = quizResults.take(6).reversed()
                        Canvas(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(110.dp)
                        ) {
                            val slotWidth = size.width / recent.size.coerceAtLeast(1)
                            val barWidth = (slotWidth * 0.55f).coerceAtMost(48f)
                            recent.forEachIndexed { index, item ->
                                val pct = if (item.totalQuestions > 0) {
                                    (item.score.toFloat() / item.totalQuestions.toFloat()).coerceIn(0f, 1f)
                                } else 0f
                                val x = index * slotWidth + (slotWidth - barWidth) / 2f
                                drawRoundRect(
                                    color = trackColor,
                                    topLeft = Offset(x, 0f),
                                    size = Size(barWidth, size.height),
                                    cornerRadius = CornerRadius(12f, 12f)
                                )
                                val h = (size.height * pct).coerceAtLeast(14f)
                                drawRoundRect(
                                    color = barColor,
                                    topLeft = Offset(x, size.height - h),
                                    size = Size(barWidth, h),
                                    cornerRadius = CornerRadius(12f, 12f)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Settings Section
        item {
            BilingualSectionHeader(
                titleEn = "Preferences & Account",
                titleHi = "सेटिंग्स और खाता",
                isHindiFirst = isHindiFirst
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Theme Mode
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.DarkMode, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "थीम मोड (Light / Dark Mode)",
                            style = MaterialTheme.typography.titleSmall,
                            fontFamily = HindiFontFamily
                        )
                    }
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        ThemeMode.entries.forEachIndexed { idx, mode ->
                            SegmentedButton(
                                selected = themeMode == mode,
                                onClick = { onSetThemeMode(mode) },
                                shape = SegmentedButtonDefaults.itemShape(idx, ThemeMode.entries.size),
                                modifier = Modifier.testTag("theme_mode_${mode.name.lowercase()}")
                            ) {
                                Text("${mode.labelEn} (${mode.labelHi})", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }

                    // Bilingual Preference
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Language, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "भाषा प्राथमिकता (Language Display)",
                            style = MaterialTheme.typography.titleSmall,
                            fontFamily = HindiFontFamily
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AppLanguage.entries.forEach { lang ->
                            FilterChip(
                                selected = appLanguage == lang,
                                onClick = { onSetAppLanguage(lang) },
                                label = { Text(lang.label, fontFamily = HindiFontFamily) },
                                modifier = Modifier.testTag("lang_chip_${lang.name.lowercase()}")
                            )
                        }
                    }

                    // Level Change
                    Text(
                        text = "अपना सक्रिय स्तर बदलें (Change Level):",
                        style = MaterialTheme.typography.titleSmall,
                        fontFamily = HindiFontFamily
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        LearningLevel.entries.forEach { lvl ->
                            FilterChip(
                                selected = currentLevel == lvl,
                                onClick = { onSwitchLevel(lvl) },
                                label = { Text(lvl.titleEn) }
                            )
                        }
                    }

                    OutlinedButton(
                        onClick = onLogout,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("logout_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.Logout, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("खाता बदलें / लॉग आउट (Sign Out)", fontFamily = HindiFontFamily)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatMetricCard(
    icon: ImageVector,
    title: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = accent,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontFamily = HindiFontFamily
            )
        }
    }
}
