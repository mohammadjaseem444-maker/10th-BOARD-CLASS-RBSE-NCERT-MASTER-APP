package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.data.CurriculumRepository
import com.example.model.SubjectId
import com.example.ui.MainUiState
import com.example.ui.components.PassbookQuestionCard
import com.example.ui.components.subjectAccentColor

@Composable
fun PassbookHubScreen(
    state: MainUiState,
    onQueryChange: (String) -> Unit,
    onSubjectFilterChange: (SubjectId?) -> Unit,
    onToggleBookmarksOnly: () -> Unit,
    onToggleBookmark: (String) -> Unit,
    onOpenChapter: (SubjectId, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = state.language

    val results = remember(
        state.passbookQuery,
        state.passbookSubjectFilter,
        state.passbookBookmarksOnly,
        state.bookmarkedQuestionIds,
        lang
    ) {
        val base = CurriculumRepository.searchPassbook(
            query = state.passbookQuery,
            subjectFilter = state.passbookSubjectFilter,
            language = lang
        )
        if (state.passbookBookmarksOnly) {
            base.filter { it.question.id in state.bookmarkedQuestionIds }
        } else {
            base
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 860.dp)
                .align(Alignment.TopCenter)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = AppStrings.passbookAllHeader.get(lang),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    OutlinedTextField(
                        value = state.passbookQuery,
                        onValueChange = onQueryChange,
                        placeholder = { Text(AppStrings.searchPlaceholder.get(lang)) },
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                        trailingIcon = {
                            if (state.passbookQuery.isNotEmpty()) {
                                IconButton(onClick = { onQueryChange("") }) {
                                    Icon(Icons.Filled.Close, contentDescription = "Clear search")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("passbook_search_input")
                    )

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = state.passbookBookmarksOnly,
                                onClick = onToggleBookmarksOnly,
                                label = {
                                    Text("${AppStrings.bookmarksOnly.get(lang)} (${state.bookmarkedQuestionIds.size})")
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Filled.Bookmark,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                modifier = Modifier.testTag("filter_bookmarks_only")
                            )
                        }
                        item {
                            FilterChip(
                                selected = state.passbookSubjectFilter == null,
                                onClick = { onSubjectFilterChange(null) },
                                label = { Text(AppStrings.allFilter.get(lang)) },
                                modifier = Modifier.testTag("filter_subject_all")
                            )
                        }
                        items(CurriculumRepository.subjects) { subject ->
                            FilterChip(
                                selected = state.passbookSubjectFilter == subject.id,
                                onClick = {
                                    onSubjectFilterChange(
                                        if (state.passbookSubjectFilter == subject.id) null else subject.id
                                    )
                                },
                                label = { Text(subject.name.get(lang)) },
                                modifier = Modifier.testTag("filter_subject_${subject.id.routeKey}")
                            )
                        }
                    }
                }
            }

            if (results.isEmpty()) {
                item {
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = if (state.passbookBookmarksOnly) Icons.Filled.Bookmark else Icons.Filled.Search,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = if (state.passbookBookmarksOnly && state.bookmarkedQuestionIds.isEmpty()) {
                                    AppStrings.savedEmpty.get(lang)
                                } else {
                                    AppStrings.noResults.get(lang)
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(results, key = { it.question.id }) { item ->
                    val accent = subjectAccentColor(item.subject.id)
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = accent.copy(alpha = 0.1f),
                            border = BorderStroke(1.dp, accent.copy(alpha = 0.25f)),
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { onOpenChapter(item.subject.id, item.chapter.id) }
                        ) {
                            Text(
                                text = "${item.subject.name.get(lang)} • ${item.chapter.title.get(lang)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = accent,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        PassbookQuestionCard(
                            question = item.question,
                            language = lang,
                            subjectId = item.subject.id,
                            isBookmarked = item.question.id in state.bookmarkedQuestionIds,
                            onToggleBookmark = { onToggleBookmark(item.question.id) },
                            defaultExpanded = false
                        )
                    }
                }
            }
        }
    }
}
