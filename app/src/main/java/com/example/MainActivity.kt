package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Spellcheck
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Spellcheck
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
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
import com.example.data.AppStrings
import com.example.model.LocalizedText
import com.example.model.SubjectId
import com.example.ui.MainUiState
import com.example.ui.MainViewModel
import com.example.ui.components.TopLanguageBar
import com.example.ui.screens.*
import com.example.ui.theme.RbseMasterTheme

private enum class TopTab(
    val route: String,
    val label: LocalizedText,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME("tab_home", AppStrings.navHome, Icons.Filled.Home, Icons.Outlined.Home),
    PASSBOOK("tab_passbook", AppStrings.navPassbook, Icons.AutoMirrored.Filled.MenuBook, Icons.AutoMirrored.Filled.MenuBook),
    GRAMMAR("tab_grammar", AppStrings.navGrammar, Icons.Filled.Spellcheck, Icons.Outlined.Spellcheck),
    PYQ("tab_pyq", AppStrings.navPyq, Icons.Filled.Quiz, Icons.Outlined.Quiz)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MainViewModel = viewModel()
            val state by viewModel.uiState.collectAsStateWithLifecycle()

            RbseMasterTheme(darkTheme = state.darkTheme) {
                RbseMasterApp(
                    state = state,
                    viewModel = viewModel
                )
            }
        }
    }
}

@Composable
fun RbseMasterApp(
    state: MainUiState,
    viewModel: MainViewModel
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: TopTab.HOME.route
    val isTopLevel = TopTab.entries.any { it.route == currentRoute }
    val lang = state.language

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            topBar = {
                if (isTopLevel) {
                    TopLanguageBar(
                        currentLanguage = lang,
                        darkTheme = state.darkTheme,
                        onLanguageSelected = viewModel::setLanguage,
                        onToggleDarkTheme = viewModel::toggleDarkTheme,
                        modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)
                    )
                }
            },
            bottomBar = {
                if (isTopLevel && !useNavRail) {
                    NavigationBar(
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        TopTab.entries.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label.get(lang)
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.label.get(lang),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                modifier = Modifier.testTag("nav_${tab.route}")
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
                if (isTopLevel && useNavRail) {
                    NavigationRail {
                        TopTab.entries.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label.get(lang)
                                    )
                                },
                                label = { Text(tab.label.get(lang), maxLines = 1) }
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = TopTab.HOME.route,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(TopTab.HOME.route) {
                        HomeScreen(
                            state = state,
                            onSubjectClick = { subId ->
                                navController.navigate("subject/${subId.routeKey}")
                            },
                            onOpenPassbookScience = {
                                viewModel.setPassbookSubjectFilter(SubjectId.SCIENCE)
                                navController.navigate(TopTab.PASSBOOK.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            onOpenMaths = {
                                navController.navigate("subject/${SubjectId.MATHS.routeKey}")
                            },
                            onOpenGrammar = {
                                navController.navigate(TopTab.GRAMMAR.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            onOpenPyq = {
                                navController.navigate(TopTab.PYQ.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }

                    composable(TopTab.PASSBOOK.route) {
                        PassbookHubScreen(
                            state = state,
                            onQueryChange = viewModel::updatePassbookQuery,
                            onSubjectFilterChange = viewModel::setPassbookSubjectFilter,
                            onToggleBookmarksOnly = viewModel::togglePassbookBookmarksOnly,
                            onToggleBookmark = viewModel::toggleQuestionBookmark,
                            onOpenChapter = { subId, chId ->
                                navController.navigate("chapter/${subId.routeKey}/$chId")
                            }
                        )
                    }

                    composable(TopTab.GRAMMAR.route) {
                        GrammarScreen(
                            state = state,
                            onSelectGrammarLanguage = viewModel::setGrammarLanguage
                        )
                    }

                    composable(TopTab.PYQ.route) {
                        PyqScreen(
                            state = state,
                            onSelectYear = viewModel::setPyqYear,
                            onSelectSubject = viewModel::setPyqSubject,
                            onToggleBookmark = viewModel::toggleQuestionBookmark
                        )
                    }

                    composable(
                        route = "subject/{subjectKey}",
                        arguments = listOf(navArgument("subjectKey") { type = NavType.StringType })
                    ) { entry ->
                        val subjectId = SubjectId.fromKey(entry.arguments?.getString("subjectKey"))
                        SubjectDetailScreen(
                            subjectId = subjectId,
                            state = state,
                            onBack = { navController.popBackStack() },
                            onChapterClick = { chId ->
                                navController.navigate("chapter/${subjectId.routeKey}/$chId")
                            }
                        )
                    }

                    composable(
                        route = "chapter/{subjectKey}/{chapterId}",
                        arguments = listOf(
                            navArgument("subjectKey") { type = NavType.StringType },
                            navArgument("chapterId") { type = NavType.StringType }
                        )
                    ) { entry ->
                        val subjectId = SubjectId.fromKey(entry.arguments?.getString("subjectKey"))
                        val chapterId = entry.arguments?.getString("chapterId") ?: ""
                        ChapterDetailScreen(
                            subjectId = subjectId,
                            chapterId = chapterId,
                            state = state,
                            onBack = { navController.popBackStack() },
                            onToggleCompleted = viewModel::toggleChapterCompleted,
                            onToggleBookmark = viewModel::toggleQuestionBookmark
                        )
                    }
                }
            }
        }
    }
}
