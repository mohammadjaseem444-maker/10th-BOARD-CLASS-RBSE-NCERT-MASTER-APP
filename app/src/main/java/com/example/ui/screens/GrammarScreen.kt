package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppStrings
import com.example.data.GrammarData
import com.example.model.SubjectId
import com.example.ui.MainUiState
import com.example.ui.components.KidSimpleCard
import com.example.ui.components.scriptFontFor
import com.example.ui.components.subjectAccentColor
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.OnEmeraldContainer

@Composable
fun GrammarScreen(
    state: MainUiState,
    onSelectGrammarLanguage: (SubjectId) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = state.language
    val grammarSubjects = remember {
        listOf(
            SubjectId.ENGLISH to "English Grammar",
            SubjectId.HINDI to "हिन्दी व्याकरण",
            SubjectId.URDU to "اُردو قواعد",
            SubjectId.SANSKRIT to "संस्कृत व्याकरणम्"
        )
    }

    val topics = remember(state.grammarSelectedLanguage) {
        GrammarData.topicsForSubject(state.grammarSelectedLanguage)
    }
    val accent = subjectAccentColor(state.grammarSelectedLanguage)
    val fontFamily = scriptFontFor(lang, state.grammarSelectedLanguage)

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
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = AppStrings.grammarTitle.get(lang),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = AppStrings.grammarSubtitle.get(lang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(grammarSubjects) { (subId, label) ->
                            val selected = state.grammarSelectedLanguage == subId
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectGrammarLanguage(subId) },
                                label = {
                                    Text(
                                        text = label,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                    )
                                },
                                modifier = Modifier.testTag("grammar_lang_${subId.routeKey}")
                            )
                        }
                    }
                }
            }

            items(topics, key = { it.id }) { topic ->
                Card(
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = topic.title.get(lang),
                            style = MaterialTheme.typography.titleLarge.copy(fontFamily = fontFamily),
                            color = accent,
                            fontWeight = FontWeight.Bold
                        )

                        KidSimpleCard(
                            title = AppStrings.kidModeBannerTitle.get(lang),
                            text = topic.kidAnalogy.get(lang)
                        )

                        Text(
                            text = topic.ruleSummary.get(lang),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontFamily = fontFamily,
                                lineHeight = 22.sp
                            )
                        )

                        topic.rules.forEach { note ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = note.heading.get(lang),
                                        style = MaterialTheme.typography.titleSmall.copy(fontFamily = fontFamily),
                                        fontWeight = FontWeight.Bold,
                                        color = accent
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = note.body.get(lang),
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontFamily = fontFamily,
                                            lineHeight = 21.sp
                                        )
                                    )
                                }
                            }
                        }

                        Text(
                            text = AppStrings.examplesHeader.get(lang),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )

                        topic.examples.forEach { ex ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = EmeraldContainer.copy(alpha = 0.4f),
                                border = BorderStroke(1.dp, EmeraldContainer),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = "Q: ${ex.prompt}",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontFamily = fontFamily),
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = "Ans: ${ex.answer}",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontFamily = fontFamily),
                                        fontWeight = FontWeight.Bold,
                                        color = OnEmeraldContainer
                                    )
                                    Text(
                                        text = ex.breakdown.get(lang),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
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
