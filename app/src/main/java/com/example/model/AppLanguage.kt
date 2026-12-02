package com.example.model

enum class AppLanguage(val code: String, val chipLabel: String, val nativeName: String) {
    ENGLISH("en", "EN", "English"),
    HINDI("hi", "हिन्दी", "हिन्दी"),
    HINGLISH("hg", "Hinglish", "Hinglish");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: HINGLISH
    }
}

data class LocalizedText(
    val en: String,
    val hi: String,
    val hinglish: String
) {
    fun get(language: AppLanguage): String = when (language) {
        AppLanguage.ENGLISH -> en
        AppLanguage.HINDI -> hi
        AppLanguage.HINGLISH -> hinglish
    }
}

fun lt(en: String, hi: String, hinglish: String) = LocalizedText(en, hi, hinglish)
