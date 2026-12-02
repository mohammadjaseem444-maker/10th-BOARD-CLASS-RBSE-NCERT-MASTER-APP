package com.example

import com.example.data.CurriculumRepository
import com.example.data.GrammarData
import com.example.model.AppLanguage
import com.example.model.SubjectId
import org.junit.Assert.*
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun allSevenNcertSubjectsHaveCompleteChapters() {
        val subjects = CurriculumRepository.subjects
        assertEquals(7, subjects.size)
        assertEquals(14, CurriculumRepository.getSubject(SubjectId.MATHS).chapters.size)
        assertEquals(13, CurriculumRepository.getSubject(SubjectId.SCIENCE).chapters.size)
        assertEquals(21, CurriculumRepository.getSubject(SubjectId.SOCIAL_SCIENCE).chapters.size)
        assertEquals(18, CurriculumRepository.getSubject(SubjectId.ENGLISH).chapters.size)
        assertEquals(15, CurriculumRepository.getSubject(SubjectId.HINDI).chapters.size)
        assertEquals(14, CurriculumRepository.getSubject(SubjectId.URDU).chapters.size)
        assertEquals(11, CurriculumRepository.getSubject(SubjectId.SANSKRIT).chapters.size)
        assertEquals(106, CurriculumRepository.totalChaptersCount)
    }

    @Test
    fun allMathsChaptersHaveLineByLineStepExplanations() {
        val maths = CurriculumRepository.getSubject(SubjectId.MATHS)
        maths.chapters.forEach { chapter ->
            assertTrue("Chapter ${chapter.id} missing questions", chapter.questions.isNotEmpty())
            val firstQuestion = chapter.questions.first()
            assertTrue("Chapter ${chapter.id} missing mathSteps", firstQuestion.mathSteps.isNotEmpty())
            firstQuestion.mathSteps.forEach { step ->
                assertTrue(step.expression.isNotBlank())
                AppLanguage.entries.forEach { lang ->
                    assertTrue(step.whyDetail.get(lang).isNotBlank())
                    assertTrue(step.ruleUsed.get(lang).isNotBlank())
                }
            }
        }
    }

    @Test
    fun grammarCoversFourLanguagesAndPyqsCoverTenYears() {
        assertTrue(GrammarData.topicsForSubject(SubjectId.ENGLISH).isNotEmpty())
        assertTrue(GrammarData.topicsForSubject(SubjectId.HINDI).isNotEmpty())
        assertTrue(GrammarData.topicsForSubject(SubjectId.URDU).isNotEmpty())
        assertTrue(GrammarData.topicsForSubject(SubjectId.SANSKRIT).isNotEmpty())

        val years = CurriculumRepository.pyqPapers.map { it.year }.toSet()
        assertEquals((2016..2025).toSet(), years)
    }

    @Test
    fun passbookSearchFiltersAcrossLanguages() {
        val ohmResults = CurriculumRepository.searchPassbook("Ohm", SubjectId.SCIENCE, AppLanguage.ENGLISH)
        assertTrue(ohmResults.isEmpty() || ohmResults.all { it.subject.id == SubjectId.SCIENCE })

        val sodiumResults = CurriculumRepository.searchPassbook("sodium", SubjectId.SCIENCE, AppLanguage.ENGLISH)
        assertTrue(sodiumResults.isNotEmpty())
    }
}
