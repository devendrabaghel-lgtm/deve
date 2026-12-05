package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.curriculum.CurriculumRepository
import com.example.data.local.AppDatabase
import com.example.data.local.LearningRepository
import com.example.data.local.UserAccountEntity
import com.example.data.local.UserPreferencesManager
import com.example.data.model.AppLanguage
import com.example.data.model.ThemeMode
import com.example.service.SampleAiTeacherRepository
import com.example.service.SpeechAndAudioManager
import com.example.ui.screens.AiTutorScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ConversationDetailScreen
import com.example.ui.screens.ConversationListScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonDetailScreen
import com.example.ui.screens.PracticeQuizScreen
import com.example.ui.screens.ProgressAndSettingsScreen
import com.example.ui.theme.SpeakEnglishTheme
import com.example.ui.viewmodel.AiTutorViewModel
import com.example.ui.viewmodel.MainViewModel
import kotlinx.coroutines.launch

private enum class MainTab(
    val route: String,
    val labelEn: String,
    val labelHi: String,
    val icon: ImageVector
) {
    HOME("home", "Learn", "सीखें", Icons.AutoMirrored.Rounded.MenuBook),
    AI_TUTOR("ai_tutor", "AI Tutor", "AI शिक्षक", Icons.Rounded.AutoAwesome),
    PRACTICE("practice", "Practice", "अभ्यास", Icons.Rounded.Quiz),
    ROLEPLAY("conversations", "Speak", "बातचीत", Icons.Rounded.Forum),
    PROGRESS("progress", "Progress", "प्रगति", Icons.Rounded.BarChart)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = AppDatabase.getInstance(applicationContext)
        val prefs = UserPreferencesManager(applicationContext)
        val learningRepo = LearningRepository(db.appDao(), prefs)
        val curriculumRepo = CurriculumRepository()
        val aiTeacherRepo = SampleAiTeacherRepository()

        setContent {
            val mainViewModel: MainViewModel = viewModel(
                factory = MainViewModel.Factory(learningRepo, curriculumRepo)
            )
            val aiTutorViewModel: AiTutorViewModel = viewModel(
                factory = AiTutorViewModel.Factory(learningRepo, aiTeacherRepo, curriculumRepo)
            )

            val themeMode by mainViewModel.themeMode.collectAsStateWithLifecycle()
            val darkTheme = when (themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            SpeakEnglishTheme(darkTheme = darkTheme) {
                SpeakEnglishRoot(
                    mainViewModel = mainViewModel,
                    aiTutorViewModel = aiTutorViewModel,
                    themeMode = themeMode
                )
            }
        }
    }
}

@Composable
private fun SpeakEnglishRoot(
    mainViewModel: MainViewModel,
    aiTutorViewModel: AiTutorViewModel,
    themeMode: ThemeMode
) {
    val context = LocalContext.current
    val speechManager = remember(context) { SpeechAndAudioManager(context) }
    DisposableEffect(speechManager) {
        onDispose { speechManager.release() }
    }

    val activeUserId by mainViewModel.activeUserId.collectAsStateWithLifecycle()
    val activeUser by mainViewModel.activeUser.collectAsStateWithLifecycle()
    val allAccounts by mainViewModel.allAccounts.collectAsStateWithLifecycle()
    val authError by mainViewModel.authError.collectAsStateWithLifecycle()
    val isAuthBusy by mainViewModel.isAuthBusy.collectAsStateWithLifecycle()

    if (activeUserId == null) {
        AuthScreen(
            existingAccounts = allAccounts,
            isBusy = isAuthBusy,
            errorMessage = authError,
            onLogin = mainViewModel::login,
            onRegister = mainViewModel::register,
            onQuickLogin = mainViewModel::quickLogin,
            onClearError = mainViewModel::clearAuthError
        )
    } else if (activeUser == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else {
        AuthenticatedAppShell(
            user = activeUser!!,
            mainViewModel = mainViewModel,
            aiTutorViewModel = aiTutorViewModel,
            speechManager = speechManager,
            themeMode = themeMode
        )
    }
}

@Composable
private fun AuthenticatedAppShell(
    user: UserAccountEntity,
    mainViewModel: MainViewModel,
    aiTutorViewModel: AiTutorViewModel,
    speechManager: SpeechAndAudioManager,
    themeMode: ThemeMode
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showTopLevelChrome = currentRoute in MainTab.entries.map { it.route }

    val appLanguage by mainViewModel.appLanguage.collectAsStateWithLifecycle()
    val selectedLevel by mainViewModel.selectedLevelTab.collectAsStateWithLifecycle()
    val lessonProgress by mainViewModel.lessonProgress.collectAsStateWithLifecycle()
    val learnedWords by mainViewModel.learnedWords.collectAsStateWithLifecycle()
    val quizResults by mainViewModel.quizResults.collectAsStateWithLifecycle()
    val conversationProgress by mainViewModel.conversationProgress.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val isHindiFirst = appLanguage == AppLanguage.HINDI_FIRST

    val completedDays = remember(lessonProgress) {
        lessonProgress.filter { it.isCompleted }.map { it.dayNumber }.toSet()
    }
    val lessonsForSelectedLevel = remember(selectedLevel) {
        mainViewModel.getLessonsForLevel(selectedLevel)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (showTopLevelChrome && !useNavRail) {
                    NavigationBar {
                        MainTab.entries.forEach { tab ->
                            NavigationBarItem(
                                selected = currentRoute == tab.route,
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo(MainTab.HOME.route) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = { Icon(tab.icon, contentDescription = tab.labelEn) },
                                label = { Text(if (isHindiFirst) tab.labelHi else tab.labelEn) },
                                modifier = Modifier.testTag("nav_tab_${tab.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopLevelChrome && useNavRail) {
                    NavigationRail {
                        MainTab.entries.forEach { tab ->
                            NavigationRailItem(
                                selected = currentRoute == tab.route,
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo(MainTab.HOME.route) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = { Icon(tab.icon, contentDescription = tab.labelEn) },
                                label = { Text(if (isHindiFirst) tab.labelHi else tab.labelEn) }
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = MainTab.HOME.route,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(MainTab.HOME.route) {
                        HomeScreen(
                            user = user,
                            appLanguage = appLanguage,
                            selectedLevel = selectedLevel,
                            lessonsForLevel = lessonsForSelectedLevel,
                            completedDays = completedDays,
                            onSelectLevel = mainViewModel::selectLevelTab,
                            onOpenLesson = { day -> navController.navigate("lesson_detail/$day") },
                            onOpenAiTutor = { navController.navigate(MainTab.AI_TUTOR.route) },
                            onOpenPractice = { navController.navigate(MainTab.PRACTICE.route) }
                        )
                    }

                    composable(MainTab.AI_TUTOR.route) {
                        AiTutorScreen(
                            user = user,
                            aiTutorViewModel = aiTutorViewModel,
                            speechManager = speechManager
                        )
                    }

                    composable(MainTab.PRACTICE.route) {
                        PracticeQuizScreen(
                            user = user,
                            appLanguage = appLanguage,
                            quizResults = quizResults,
                            speechManager = speechManager,
                            getQuestions = mainViewModel::getQuizQuestions,
                            onQuizCompleted = { category, score, total ->
                                mainViewModel.recordQuizResult(category, score, total)
                                scope.launch {
                                    snackbarHostState.showSnackbar("स्कोर सहेजा गया: $score/$total ✓")
                                }
                            },
                            onAddSpeakingMinute = { mainViewModel.recordSpeakingMinutes(1) }
                        )
                    }

                    composable(MainTab.ROLEPLAY.route) {
                        ConversationListScreen(
                            scenarios = mainViewModel.getScenarios(),
                            progressList = conversationProgress,
                            appLanguage = appLanguage,
                            onOpenScenario = { id -> navController.navigate("conversation_detail/$id") }
                        )
                    }

                    composable(MainTab.PROGRESS.route) {
                        ProgressAndSettingsScreen(
                            user = user,
                            lessonProgress = lessonProgress,
                            quizResults = quizResults,
                            themeMode = themeMode,
                            appLanguage = appLanguage,
                            onSetThemeMode = mainViewModel::setThemeMode,
                            onSetAppLanguage = mainViewModel::setAppLanguage,
                            onSwitchLevel = mainViewModel::switchUserLevel,
                            onLogout = mainViewModel::logout
                        )
                    }

                    composable(
                        route = "lesson_detail/{dayNumber}",
                        arguments = listOf(navArgument("dayNumber") { type = NavType.IntType })
                    ) { entry ->
                        val day = entry.arguments?.getInt("dayNumber") ?: 1
                        val lesson = remember(day) { mainViewModel.getLesson(day) }
                        LessonDetailScreen(
                            lesson = lesson,
                            learnedWords = learnedWords,
                            lessonProgress = lessonProgress,
                            speechManager = speechManager,
                            onMarkWordLearned = { word ->
                                mainViewModel.markWordLearned(word, day)
                                scope.launch {
                                    snackbarHostState.showSnackbar("'${word.word}' शब्द आपकी सूची में जुड़ गया!")
                                }
                            },
                            onCompleteLesson = {
                                mainViewModel.completeLesson(day, lesson.words)
                                scope.launch {
                                    snackbarHostState.showSnackbar("दिन $day का पाठ पूर्ण! 10 नए शब्द सहेजे गए ✓")
                                }
                                navController.popBackStack()
                            },
                            onAddSpeakingMinute = { mainViewModel.recordSpeakingMinutes(1) },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(
                        route = "conversation_detail/{scenarioId}",
                        arguments = listOf(navArgument("scenarioId") { type = NavType.StringType })
                    ) { entry ->
                        val scenarioId = entry.arguments?.getString("scenarioId").orEmpty()
                        val scenario = remember(scenarioId) { mainViewModel.getScenario(scenarioId) }
                        ConversationDetailScreen(
                            scenario = scenario,
                            speechManager = speechManager,
                            onCompleted = { accuracy ->
                                mainViewModel.recordConversationCompleted(scenarioId, accuracy)
                                scope.launch {
                                    snackbarHostState.showSnackbar("बातचीत अभ्यास पूर्ण! सटीकता: $accuracy%")
                                }
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
