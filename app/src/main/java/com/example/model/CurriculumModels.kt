package com.example.model

enum class SubjectId(val routeKey: String) {
    MATHS("maths"),
    SCIENCE("science"),
    SOCIAL_SCIENCE("social_science"),
    ENGLISH("english"),
    HINDI("hindi"),
    URDU("urdu"),
    SANSKRIT("sanskrit");

    companion object {
        fun fromKey(key: String?): SubjectId =
            entries.firstOrNull { it.routeKey == key } ?: MATHS
    }
}

enum class QuestionType(val label: LocalizedText) {
    MCQ(lt("MCQ", "बहुविकल्पीय", "MCQ (Option Wala)")),
    VERY_SHORT(lt("Very Short (1 Mark)", "अतिलघुत्तरात्मक (1 अंक)", "Very Short (1 Mark)")),
    SHORT(lt("Short (2-3 Marks)", "लघुत्तरात्मक (2-3 अंक)", "Short Answer (2-3 Marks)")),
    LONG(lt("Long (4-5 Marks)", "निबंधात्मक (4-5 अंक)", "Long Answer (4-5 Marks)")),
    NUMERICAL(lt("Step-by-Step Math", "गणित हल (स्टेप-दर-स्टेप)", "Maths Step-by-Step")),
    GRAMMAR(lt("Grammar", "व्याकरण", "Grammar Practice"))
}

data class MathStep(
    val stepNumber: Int,
    val expression: String,
    val ruleUsed: LocalizedText,
    val whyDetail: LocalizedText
)

data class PassbookQuestion(
    val id: String,
    val type: QuestionType,
    val marks: Int,
    val sourceTag: String,
    val question: LocalizedText,
    val answer: LocalizedText,
    val kidExplain: LocalizedText,
    val mathSteps: List<MathStep> = emptyList(),
    val options: List<String> = emptyList(),
    val correctOptionIndex: Int? = null
)

data class NotePoint(
    val heading: LocalizedText,
    val body: LocalizedText,
    val highlight: String? = null
)

data class KeyTerm(
    val term: String,
    val meaning: LocalizedText
)

data class Chapter(
    val id: String,
    val subjectId: SubjectId,
    val number: Int,
    val bookSection: LocalizedText,
    val title: LocalizedText,
    val ncertSummary: LocalizedText,
    val kidSimpleExplain: LocalizedText,
    val notes: List<NotePoint>,
    val keyTerms: List<KeyTerm>,
    val questions: List<PassbookQuestion>
)

data class SubjectInfo(
    val id: SubjectId,
    val name: LocalizedText,
    val bookTitle: LocalizedText,
    val tagline: LocalizedText,
    val chapters: List<Chapter>
)

data class GrammarExample(
    val prompt: String,
    val answer: String,
    val breakdown: LocalizedText
)

data class GrammarTopic(
    val id: String,
    val subjectId: SubjectId,
    val title: LocalizedText,
    val ruleSummary: LocalizedText,
    val kidAnalogy: LocalizedText,
    val rules: List<NotePoint>,
    val examples: List<GrammarExample>
)

data class PyqSection(
    val title: LocalizedText,
    val questions: List<PassbookQuestion>
)

data class PyqPaper(
    val id: String,
    val year: Int,
    val subjectId: SubjectId,
    val boardLabel: String,
    val totalMarks: Int,
    val duration: String,
    val sections: List<PyqSection>
)
