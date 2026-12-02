package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "rbse_master_prefs")

data class UserPreferences(
    val language: AppLanguage = AppLanguage.HINGLISH,
    val darkTheme: Boolean = false,
    val completedChapterIds: Set<String> = emptySet(),
    val bookmarkedQuestionIds: Set<String> = emptySet()
)

class UserPreferencesStore(private val context: Context) {
    private object Keys {
        val LANGUAGE = stringPreferencesKey("app_language")
        val DARK_THEME = booleanPreferencesKey("dark_theme")
        val COMPLETED_CHAPTERS = stringSetPreferencesKey("completed_chapters")
        val BOOKMARKED_QUESTIONS = stringSetPreferencesKey("bookmarked_questions")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        UserPreferences(
            language = AppLanguage.fromCode(prefs[Keys.LANGUAGE]),
            darkTheme = prefs[Keys.DARK_THEME] ?: false,
            completedChapterIds = prefs[Keys.COMPLETED_CHAPTERS] ?: emptySet(),
            bookmarkedQuestionIds = prefs[Keys.BOOKMARKED_QUESTIONS] ?: emptySet()
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { it[Keys.LANGUAGE] = language.code }
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DARK_THEME] = enabled }
    }

    suspend fun toggleChapterCompleted(chapterId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_CHAPTERS] ?: emptySet()
            prefs[Keys.COMPLETED_CHAPTERS] = if (chapterId in current) {
                current - chapterId
            } else {
                current + chapterId
            }
        }
    }

    suspend fun toggleQuestionBookmark(questionId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_QUESTIONS] ?: emptySet()
            prefs[Keys.BOOKMARKED_QUESTIONS] = if (questionId in current) {
                current - questionId
            } else {
                current + questionId
            }
        }
    }
}
