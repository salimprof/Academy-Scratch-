package com.example.i18n

data class LocalizedText(
    val ar: String,
    val fr: String,
    val en: String
) {
    fun get(language: AppLanguage): String = when (language) {
        AppLanguage.AR -> ar
        AppLanguage.FR -> fr
        AppLanguage.EN -> en
    }
}

fun lt(ar: String, fr: String, en: String): LocalizedText = LocalizedText(ar, fr, en)
