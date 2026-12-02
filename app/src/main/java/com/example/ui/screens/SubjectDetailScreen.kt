package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.data.CurriculumRepository
import com.example.model.Chapter
import com.example.model.SubjectId
import com.example.ui.MainUiState
import com.example.ui.components.scriptFontFor
import com.example.ui.components.subjectAccentColor
import com.example.ui.components.subjectIcon
import com.example.ui.theme.EmeraldScholar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectDetailScreen(
    subjectId: SubjectId,
    state: MainUiState,
    onBack: () -> Unit,
    onChapterClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = state.language
    val subject = CurriculumRepository.getSubject(subjectId)
    val accent = subjectAccentColor(subjectId)
    val fontFamily = scriptFontFor(lang, subjectId)
    var searchQuery by remember(subjectId) { mutableStateOf("") }

    val filteredChapters = remember(subject, searchQuery, lang) {
        val q = searchQuery.trim().lowercase()
        if (q.isEmpty()) subject.chapters
        else subject.chapters.filter { ch ->
            ch.title.get(lang).lowercase().contains(q) ||
                ch.bookSection.get(lang).lowercase().contains(q) ||
                ch.ncertSummary.get(lang).lowercase().contains(q)
        }
    }

    val grouped = remember(filteredChapters, lang) {
        filteredChapters.groupBy { it.bookSection.get(lang) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = subject.name.get(lang),
                            style = MaterialTheme.typography.titleLarge.copy(fontFamily = fontFamily),
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = subject.bookTitle.get(lang),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("subject_back_btn")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 820.dp)
                    .align(Alignment.TopCenter)
            ) {
                item {
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = accent.copy(alpha = 0.1f),
                        border = BorderStroke(1.dp, accent.copy(alpha = 0.3f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = subjectIcon(subjectId),
                                contentDescription = null,
                                tint = accent,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = subject.tagline.get(lang),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "${subject.chapters.count { it.id in state.completedChapterIds }} / ${subject.chapters.size} ${AppStrings.completedLabel.get(lang)}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = accent
                                )
                            }
                        }
                    }
                }

                item {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text(AppStrings.searchPlaceholder.get(lang)) },
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("subject_search_input")
                    )
                }

                grouped.forEach { (sectionTitle, chaptersInSection) ->
                    item(key = "header_$sectionTitle") {
                        Text(
                            text = sectionTitle,
                            style = MaterialTheme.typography.labelLarge,
                            color = accent,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 6.dp)
                        )
                    }
                    items(chaptersInSection, key = { it.id }) { chapter ->
                        ChapterListItemCard(
                            chapter = chapter,
                            isCompleted = chapter.id in state.completedChapterIds,
                            accent = accent,
                            state = state,
                            onClick = { onChapterClick(chapter.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChapterListItemCard(
    chapter: Chapter,
    isCompleted: Boolean,
    accent: androidx.compose.ui.graphics.Color,
    state: MainUiState,
    onClick: () -> Unit
) {
    val lang = state.language
    val fontFamily = scriptFontFor(lang, chapter.subjectId)

    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            if (isCompleted) EmeraldScholar.copy(alpha = 0.6f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .testTag("chapter_item_${chapter.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = if (isCompleted) EmeraldScholar.copy(alpha = 0.15f) else accent.copy(alpha = 0.13f),
                modifier = Modifier.size(42.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (isCompleted) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = AppStrings.markedDone.get(lang),
                            tint = EmeraldScholar,
                            modifier = Modifier.size(22.dp)
                        )
                    } else {
                        Text(
                            text = "${chapter.number}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = accent
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = chapter.title.get(lang),
                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = fontFamily),
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = chapter.ncertSummary.get(lang),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
