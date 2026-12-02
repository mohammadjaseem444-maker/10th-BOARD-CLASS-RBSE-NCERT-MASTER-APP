package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CurriculumRepository
import com.example.data.UserPreferences
import com.example.data.UserPreferencesStore
import com.example.model.AppLanguage
import com.example.model.SubjectId
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MainUiState(
    val language: AppLanguage = AppLanguage.HINGLISH,
    val darkTheme: Boolean = false,
    val completedChapterIds: Set<String> = emptySet(),
    val bookmarkedQuestionIds: Set<String> = emptySet(),
    val passbookQuery: String = "",
    val passbookSubjectFilter: SubjectId? = null,
    val passbookBookmarksOnly: Boolean = false,
    val grammarSelectedLanguage: SubjectId = SubjectId.ENGLISH,
    val pyqSelectedYear: Int? = null,
    val pyqSelectedSubject: SubjectId? = null
) {
    val totalChapters: Int get() = CurriculumRepository.totalChaptersCount
    val completedCount: Int get() = completedChapterIds.size
}

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val prefsStore = UserPreferencesStore(application)

    private val passbookQuery = MutableStateFlow("")
    private val passbookSubjectFilter = MutableStateFlow<SubjectId?>(null)
    private val passbookBookmarksOnly = MutableStateFlow(false)
    private val grammarLanguage = MutableStateFlow(SubjectId.ENGLISH)
    private val pyqYear = MutableStateFlow<Int?>(null)
    private val pyqSubject = MutableStateFlow<SubjectId?>(null)

    val uiState: StateFlow<MainUiState> = combine(
        prefsStore.preferencesFlow,
        passbookQuery,
        passbookSubjectFilter,
        passbookBookmarksOnly,
        grammarLanguage,
        pyqYear,
        pyqSubject
    ) { values ->
        val prefs = values[0] as UserPreferences
        @Suppress("UNCHECKED_CAST")
        MainUiState(
            language = prefs.language,
            darkTheme = prefs.darkTheme,
            completedChapterIds = prefs.completedChapterIds,
            bookmarkedQuestionIds = prefs.bookmarkedQuestionIds,
            passbookQuery = values[1] as String,
            passbookSubjectFilter = values[2] as SubjectId?,
            passbookBookmarksOnly = values[3] as Boolean,
            grammarSelectedLanguage = values[4] as SubjectId,
            pyqSelectedYear = values[5] as Int?,
            pyqSelectedSubject = values[6] as SubjectId?
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainUiState()
    )

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch { prefsStore.setLanguage(language) }
    }

    fun toggleDarkTheme() {
        viewModelScope.launch { prefsStore.setDarkTheme(!uiState.value.darkTheme) }
    }

    fun toggleChapterCompleted(chapterId: String) {
        viewModelScope.launch { prefsStore.toggleChapterCompleted(chapterId) }
    }

    fun toggleQuestionBookmark(questionId: String) {
        viewModelScope.launch { prefsStore.toggleQuestionBookmark(questionId) }
    }

    fun updatePassbookQuery(query: String) {
        passbookQuery.value = query
    }

    fun setPassbookSubjectFilter(subjectId: SubjectId?) {
        passbookSubjectFilter.value = subjectId
    }

    fun togglePassbookBookmarksOnly() {
        passbookBookmarksOnly.value = !passbookBookmarksOnly.value
    }

    fun setGrammarLanguage(subjectId: SubjectId) {
        grammarLanguage.value = subjectId
    }

    fun setPyqYear(year: Int?) {
        pyqYear.value = year
    }

    fun setPyqSubject(subjectId: SubjectId?) {
        pyqSubject.value = subjectId
    }
}
