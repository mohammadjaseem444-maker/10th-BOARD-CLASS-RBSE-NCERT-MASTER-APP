package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppStrings
import com.example.data.CurriculumRepository
import com.example.model.SubjectId
import com.example.ui.MainUiState
import com.example.ui.components.PassbookQuestionCard
import com.example.ui.components.subjectAccentColor

@Composable
fun PyqScreen(
    state: MainUiState,
    onSelectYear: (Int?) -> Unit,
    onSelectSubject: (SubjectId?) -> Unit,
    onToggleBookmark: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = state.language
    val years = remember { (2025 downTo 2016).toList() }

    val filteredPapers = remember(state.pyqSelectedYear, state.pyqSelectedSubject) {
        CurriculumRepository.pyqPapers.filter { paper ->
            (state.pyqSelectedYear == null || paper.year == state.pyqSelectedYear) &&
                (state.pyqSelectedSubject == null || paper.subjectId == state.pyqSelectedSubject)
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 860.dp)
                .align(Alignment.TopCenter)
        ) {
            item {
                Card(
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_pyq_banner),
                            contentDescription = AppStrings.pyqTitle.get(lang),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(145.dp)
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(Color(0xE60E2A38), Color(0x990E2A38))
                                    )
                                )
                        )
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = AppStrings.pyqTitle.get(lang),
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = AppStrings.pyqSubtitle.get(lang),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }

            // Year chips (2025 down to 2016)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = state.pyqSelectedYear == null,
                                onClick = { onSelectYear(null) },
                                label = { Text(AppStrings.allFilter.get(lang)) },
                                modifier = Modifier.testTag("pyq_year_all")
                            )
                        }
                        items(years) { yr ->
                            FilterChip(
                                selected = state.pyqSelectedYear == yr,
                                onClick = { onSelectYear(if (state.pyqSelectedYear == yr) null else yr) },
                                label = { Text("$yr") },
                                modifier = Modifier.testTag("pyq_year_$yr")
                            )
                        }
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = state.pyqSelectedSubject == null,
                                onClick = { onSelectSubject(null) },
                                label = { Text(AppStrings.allFilter.get(lang)) }
                            )
                        }
                        items(CurriculumRepository.subjects) { subject ->
                            FilterChip(
                                selected = state.pyqSelectedSubject == subject.id,
                                onClick = {
                                    onSelectSubject(if (state.pyqSelectedSubject == subject.id) null else subject.id)
                                },
                                label = { Text(subject.name.get(lang)) }
                            )
                        }
                    }
                }
            }

            if (filteredPapers.isEmpty()) {
                item {
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = AppStrings.noResults.get(lang),
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                }
            } else {
                items(filteredPapers, key = { it.id }) { paper ->
                    val subject = CurriculumRepository.getSubject(paper.subjectId)
                    val accent = subjectAccentColor(paper.subjectId)
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = accent.copy(alpha = 0.12f),
                            border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "${paper.boardLabel} • ${subject.name.get(lang)}",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = accent
                                    )
                                    Text(
                                        text = "${paper.totalMarks} Marks • ${paper.duration}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        paper.sections.forEach { section ->
                            Text(
                                text = section.title.get(lang),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            section.questions.forEach { q ->
                                PassbookQuestionCard(
                                    question = q,
                                    language = lang,
                                    subjectId = paper.subjectId,
                                    isBookmarked = q.id in state.bookmarkedQuestionIds,
                                    onToggleBookmark = { onToggleBookmark(q.id) },
                                    defaultExpanded = false
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
