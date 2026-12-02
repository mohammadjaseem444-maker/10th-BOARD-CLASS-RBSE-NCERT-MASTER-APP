package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppStrings
import com.example.data.CurriculumRepository
import com.example.model.SubjectId
import com.example.ui.MainUiState
import com.example.ui.components.KidSimpleCard
import com.example.ui.components.PassbookQuestionCard
import com.example.ui.components.scriptFontFor
import com.example.ui.components.subjectAccentColor
import com.example.ui.theme.EmeraldScholar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterDetailScreen(
    subjectId: SubjectId,
    chapterId: String,
    state: MainUiState,
    onBack: () -> Unit,
    onToggleCompleted: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = state.language
    val chapter = CurriculumRepository.getChapter(subjectId, chapterId) ?: return
    val accent = subjectAccentColor(subjectId)
    val fontFamily = scriptFontFor(lang, subjectId)
    val isDone = chapter.id in state.completedChapterIds

    var selectedTab by remember(chapterId) { mutableIntStateOf(0) }
    val tabs = listOf(
        AppStrings.tabBook.get(lang),
        AppStrings.tabPassbook.get(lang),
        AppStrings.tabNotes.get(lang)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = chapter.title.get(lang),
                            style = MaterialTheme.typography.titleMedium.copy(fontFamily = fontFamily),
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = chapter.bookSection.get(lang),
                            style = MaterialTheme.typography.labelSmall,
                            color = accent
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("chapter_back_btn")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    FilledTonalButton(
                        onClick = { onToggleCompleted(chapter.id) },
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = if (isDone) EmeraldScholar.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceVariant
                        ),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .testTag("chapter_done_btn")
                    ) {
                        Icon(
                            imageVector = if (isDone) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircleOutline,
                            contentDescription = null,
                            tint = if (isDone) EmeraldScholar else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = if (isDone) AppStrings.markedDone.get(lang) else AppStrings.markDone.get(lang),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isDone) EmeraldScholar else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = accent
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        modifier = Modifier.testTag("chapter_tab_$index")
                    )
                }
            }

            Box(modifier = Modifier.fillMaxSize()) {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 840.dp)
                        .align(Alignment.TopCenter)
                ) {
                    when (selectedTab) {
                        0 -> {
                            // NCERT BOOK SUMMARY + 4-5 YEAR KID EXPLANATION
                            item {
                                KidSimpleCard(
                                    title = AppStrings.kidModeBannerTitle.get(lang),
                                    text = chapter.kidSimpleExplain.get(lang)
                                )
                            }
                            item {
                                Card(
                                    shape = MaterialTheme.shapes.medium,
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(
                                            text = AppStrings.ncertCoreTitle.get(lang),
                                            style = MaterialTheme.typography.titleMedium,
                                            color = accent,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = chapter.ncertSummary.get(lang),
                                            style = MaterialTheme.typography.bodyLarge.copy(
                                                fontFamily = fontFamily,
                                                lineHeight = 25.sp
                                            )
                                        )
                                    }
                                }
                            }
                            if (chapter.keyTerms.isNotEmpty()) {
                                item {
                                    Text(
                                        text = AppStrings.keyTermsTitle.get(lang),
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                items(chapter.keyTerms) { kt ->
                                    Surface(
                                        shape = MaterialTheme.shapes.small,
                                        color = MaterialTheme.colorScheme.surface,
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp)) {
                                            Text(
                                                text = kt.term,
                                                style = MaterialTheme.typography.titleSmall.copy(fontFamily = fontFamily),
                                                color = accent,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Spacer(modifier = Modifier.height(3.dp))
                                            Text(
                                                text = kt.meaning.get(lang),
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        1 -> {
                            // PASSBOOK Q&A
                            items(chapter.questions, key = { it.id }) { q ->
                                PassbookQuestionCard(
                                    question = q,
                                    language = lang,
                                    subjectId = subjectId,
                                    isBookmarked = q.id in state.bookmarkedQuestionIds,
                                    onToggleBookmark = { onToggleBookmark(q.id) },
                                    defaultExpanded = true
                                )
                            }
                        }

                        else -> {
                            // NOTES & FORMULAS
                            items(chapter.notes) { note ->
                                Card(
                                    shape = MaterialTheme.shapes.medium,
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    border = BorderStroke(1.dp, accent.copy(alpha = 0.4f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(
                                            text = note.heading.get(lang),
                                            style = MaterialTheme.typography.titleMedium.copy(fontFamily = fontFamily),
                                            color = accent,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = note.body.get(lang),
                                            style = MaterialTheme.typography.bodyMedium.copy(
                                                fontFamily = fontFamily,
                                                lineHeight = 22.sp
                                            )
                                        )
                                        if (!note.highlight.isNullOrBlank()) {
                                            Spacer(modifier = Modifier.height(10.dp))
                                            Surface(
                                                shape = RoundedCornerShape(8.dp),
                                                color = accent.copy(alpha = 0.12f),
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Text(
                                                    text = note.highlight,
                                                    style = MaterialTheme.typography.labelLarge,
                                                    color = accent,
                                                    fontWeight = FontWeight.Bold,
                                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
