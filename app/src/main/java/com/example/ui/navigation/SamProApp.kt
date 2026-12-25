package com.example.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.FolderSpecial
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SupervisorAccount
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.local.AcademyRepository
import com.example.data.local.UserSettings
import com.example.i18n.AppStrings
import com.example.ui.lab.LabScreen
import com.example.ui.lab.LabViewModel
import com.example.ui.screens.ChallengesScreen
import com.example.ui.screens.JourneyMapScreen
import com.example.ui.screens.LessonScreen
import com.example.ui.screens.ParentTeacherScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.ProjectsScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.AcademyBlue
import kotlinx.coroutines.launch

private data class TopLevelNavItem(
    val route: String,
    val icon: ImageVector,
    val label: String,
    val testTag: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SamProApp(
    repository: AcademyRepository,
    startDestination: String = NavRoutes.ROUTE_WELCOME
) {
    val settings by repository.settings.collectAsStateWithLifecycle(initialValue = UserSettings())
    val lessonProgress by repository.lessonProgress.collectAsStateWithLifecycle(initialValue = emptyList())
    val conceptMastery by repository.conceptMastery.collectAsStateWithLifecycle(initialValue = emptyList())
    val userProjects by repository.userProjects.collectAsStateWithLifecycle(initialValue = emptyList())
    val unlockedBadges by repository.unlockedBadges.collectAsStateWithLifecycle(initialValue = emptyList())
    val completedChallenges by repository.completedChallenges.collectAsStateWithLifecycle(initialValue = emptyList())

    val labViewModel: LabViewModel = viewModel()
    LaunchedEffect(settings.soundEnabled, settings.stepDelayMs, settings.showGridByDefault) {
        labViewModel.soundEnabled = settings.soundEnabled
        labViewModel.stepDelayMs = settings.stepDelayMs
    }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: startDestination
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val lang = settings.language

    val navItems = listOf(
        TopLevelNavItem(NavRoutes.ROUTE_JOURNEY, Icons.Filled.Explore, AppStrings.navJourney.get(lang), "nav_journey"),
        TopLevelNavItem(NavRoutes.ROUTE_LAB, Icons.Filled.Code, AppStrings.navLab.get(lang), "nav_lab"),
        TopLevelNavItem(NavRoutes.ROUTE_CHALLENGES, Icons.Filled.Psychology, AppStrings.navChallenges.get(lang), "nav_challenges"),
        TopLevelNavItem(NavRoutes.ROUTE_PROJECTS, Icons.Filled.FolderSpecial, AppStrings.navProjects.get(lang), "nav_projects"),
        TopLevelNavItem(NavRoutes.ROUTE_PROGRESS, Icons.Filled.EmojiEvents, AppStrings.navProgress.get(lang), "nav_progress")
    )

    val showChrome = currentRoute in navItems.map { it.route }

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    CompositionLocalProvider(LocalLayoutDirection provides lang.layoutDirection) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 700.dp && showChrome

            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                topBar = {
                    if (showChrome) {
                        CenterAlignedTopAppBar(
                            title = {
                                Text(
                                    text = AppStrings.appTitle.get(lang),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = AcademyBlue
                                )
                            },
                            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                                containerColor = Color.White
                            ),
                            actions = {
                                IconButton(
                                    onClick = { navController.navigate(NavRoutes.ROUTE_PARENT) },
                                    modifier = Modifier.testTag("topbar_parent_button")
                                ) {
                                    Icon(
                                        Icons.Filled.SupervisorAccount,
                                        contentDescription = AppStrings.parentSpaceTitle.get(lang),
                                        tint = AcademyBlue
                                    )
                                }
                                IconButton(
                                    onClick = { navController.navigate(NavRoutes.ROUTE_SETTINGS) },
                                    modifier = Modifier.testTag("topbar_settings_button")
                                ) {
                                    Icon(
                                        Icons.Filled.Settings,
                                        contentDescription = AppStrings.settingsTitle.get(lang),
                                        tint = AcademyBlue
                                    )
                                }
                            }
                        )
                    }
                },
                bottomBar = {
                    if (showChrome && !useNavRail) {
                        NavigationBar(containerColor = Color.White) {
                            navItems.forEach { item ->
                                NavigationBarItem(
                                    selected = currentRoute == item.route,
                                    onClick = { navigateTopLevel(item.route) },
                                    icon = { Icon(item.icon, contentDescription = item.label) },
                                    label = { Text(item.label, style = MaterialTheme.typography.labelMedium) },
                                    modifier = Modifier.testTag(item.testTag)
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
                    if (useNavRail) {
                        NavigationRail(containerColor = Color.White) {
                            navItems.forEach { item ->
                                NavigationRailItem(
                                    selected = currentRoute == item.route,
                                    onClick = { navigateTopLevel(item.route) },
                                    icon = { Icon(item.icon, contentDescription = item.label) },
                                    label = { Text(item.label) },
                                    modifier = Modifier.testTag(item.testTag)
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f)) {
                        NavHost(
                            navController = navController,
                            startDestination = startDestination
                        ) {
                            composable(NavRoutes.ROUTE_WELCOME) {
                                WelcomeScreen(
                                    language = lang,
                                    onSelectLanguage = { newLang -> scope.launch { repository.setLanguage(newLang) } },
                                    onStartJourney = {
                                        scope.launch { repository.markWelcomeSeen() }
                                        navController.navigate(NavRoutes.ROUTE_JOURNEY) {
                                            popUpTo(NavRoutes.ROUTE_WELCOME) { inclusive = true }
                                        }
                                    },
                                    onOpenLab = {
                                        scope.launch { repository.markWelcomeSeen() }
                                        navController.navigate(NavRoutes.ROUTE_LAB) {
                                            popUpTo(NavRoutes.ROUTE_WELCOME) { inclusive = true }
                                        }
                                    },
                                    onOpenParentSpace = { navController.navigate(NavRoutes.ROUTE_PARENT) }
                                )
                            }

                            composable(NavRoutes.ROUTE_JOURNEY) {
                                JourneyMapScreen(
                                    language = lang,
                                    lessonProgress = lessonProgress,
                                    conceptMastery = conceptMastery,
                                    teacherUnlockAll = settings.teacherUnlockAll,
                                    onOpenLesson = { lessonId ->
                                        navController.navigate(NavRoutes.lessonRoute(lessonId))
                                    }
                                )
                            }

                            composable(
                                route = NavRoutes.ROUTE_LESSON,
                                arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                            ) { entry ->
                                val lessonId = entry.arguments?.getString("lessonId") ?: "u01_l1"
                                LessonScreen(
                                    lessonId = lessonId,
                                    repository = repository,
                                    language = lang,
                                    soundEnabled = settings.soundEnabled,
                                    showGrid = settings.showGridByDefault,
                                    stepDelayMs = settings.stepDelayMs,
                                    onBack = { navController.popBackStack() }
                                )
                            }

                            composable(NavRoutes.ROUTE_LAB) {
                                LabScreen(
                                    labViewModel = labViewModel,
                                    repository = repository,
                                    language = lang,
                                    snackbarHostState = snackbarHostState
                                )
                            }

                            composable(NavRoutes.ROUTE_CHALLENGES) {
                                ChallengesScreen(
                                    repository = repository,
                                    completedChallenges = completedChallenges,
                                    language = lang,
                                    soundEnabled = settings.soundEnabled,
                                    showGrid = settings.showGridByDefault,
                                    stepDelayMs = settings.stepDelayMs
                                )
                            }

                            composable(NavRoutes.ROUTE_PROJECTS) {
                                ProjectsScreen(
                                    repository = repository,
                                    userProjects = userProjects,
                                    language = lang,
                                    snackbarHostState = snackbarHostState,
                                    onOpenInLab = { projId, title, preset, scripts ->
                                        labViewModel.loadWorkspace(
                                            projectId = projId,
                                            title = title,
                                            preset = preset,
                                            initialScripts = scripts,
                                            showGrid = settings.showGridByDefault
                                        )
                                        navigateTopLevel(NavRoutes.ROUTE_LAB)
                                    }
                                )
                            }

                            composable(NavRoutes.ROUTE_PROGRESS) {
                                ProgressScreen(
                                    language = lang,
                                    lessonProgress = lessonProgress,
                                    conceptMastery = conceptMastery,
                                    unlockedBadges = unlockedBadges
                                )
                            }

                            composable(NavRoutes.ROUTE_SETTINGS) {
                                SettingsScreen(
                                    repository = repository,
                                    settings = settings,
                                    onBack = { navController.popBackStack() },
                                    onOpenParentSpace = { navController.navigate(NavRoutes.ROUTE_PARENT) }
                                )
                            }

                            composable(NavRoutes.ROUTE_PARENT) {
                                ParentTeacherScreen(
                                    repository = repository,
                                    language = lang,
                                    teacherUnlockAll = settings.teacherUnlockAll,
                                    lessonProgress = lessonProgress,
                                    conceptMastery = conceptMastery,
                                    onBack = { navController.popBackStack() }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
