package com.example.data

import com.example.model.*

object CurriculumRepository {
    val subjects: List<SubjectInfo> = listOf(
        MathsCurriculumData.subject,
        ScienceCurriculumData.subject,
        SocialScienceCurriculumData.subject,
        EnglishCurriculumData.subject,
        HindiCurriculumData.subject,
        UrduAndSanskritData.urduSubject,
        UrduAndSanskritData.sanskritSubject
    )

    val grammarTopics: List<GrammarTopic> = GrammarData.allTopics

    val pyqPapers: List<PyqPaper> = PyqData.allPapers

    val totalChaptersCount: Int = subjects.sumOf { it.chapters.size }

    fun getSubject(id: SubjectId): SubjectInfo =
        subjects.firstOrNull { it.id == id } ?: subjects.first()

    fun getChapter(subjectId: SubjectId, chapterId: String): Chapter? =
        getSubject(subjectId).chapters.firstOrNull { it.id == chapterId }

    fun findChapterById(chapterId: String): Chapter? =
        subjects.asSequence().flatMap { it.chapters.asSequence() }.firstOrNull { it.id == chapterId }

    data class SearchResultQuestion(
        val subject: SubjectInfo,
        val chapter: Chapter,
        val question: PassbookQuestion
    )

    fun allPassbookQuestions(): List<SearchResultQuestion> =
        subjects.flatMap { subject ->
            subject.chapters.flatMap { chapter ->
                chapter.questions.map { q -> SearchResultQuestion(subject, chapter, q) }
            }
        }

    fun searchPassbook(query: String, subjectFilter: SubjectId?, language: AppLanguage): List<SearchResultQuestion> {
        val trimmed = query.trim().lowercase()
        return allPassbookQuestions().filter { item ->
            val subjectMatch = subjectFilter == null || item.subject.id == subjectFilter
            if (!subjectMatch) return@filter false
            if (trimmed.isEmpty()) return@filter true
            item.chapter.title.get(language).lowercase().contains(trimmed) ||
                item.question.question.get(language).lowercase().contains(trimmed) ||
                item.question.answer.get(language).lowercase().contains(trimmed) ||
                item.question.sourceTag.lowercase().contains(trimmed) ||
                item.question.question.en.lowercase().contains(trimmed) ||
                item.question.question.hi.lowercase().contains(trimmed)
        }
    }
}
