/*
 * Copyright © 2026 Bangla Browser (Mamun015)
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.mamun015.banglabrowser.core

data class TranslateLanguage(
    val code: String,
    val enName: String,
    val bnName: String
) {
    fun display(isEn: Boolean = false): String = if (isEn) enName else bnName
}

object Langs {
    val CODES = arrayOf(
        "bn", "en", "hi", "ar", "ur", "as", "ta", "te", "gu", "mr", "pa", "ne", "si",
        "es", "fr", "de", "pt", "ru", "zh-CN", "zh-TW", "ja", "ko", "tr", "id", "ms",
        "th", "vi", "it", "nl", "pl", "uk", "fa", "he", "sv", "no", "da", "fi", "el"
    )

    val EN = arrayOf(
        "Bengali", "English", "Hindi", "Arabic", "Urdu", "Assamese", "Tamil", "Telugu",
        "Gujarati", "Marathi", "Punjabi", "Nepali", "Sinhala",
        "Spanish", "French", "German", "Portuguese", "Russian", "Chinese (Simplified)",
        "Chinese (Traditional)", "Japanese", "Korean", "Turkish", "Indonesian", "Malay",
        "Thai", "Vietnamese", "Italian", "Dutch", "Polish", "Ukrainian", "Persian",
        "Hebrew", "Swedish", "Norwegian", "Danish", "Finnish", "Greek"
    )

    val BN = arrayOf(
        "বাংলা", "ইংরেজি", "হিন্দি", "আরবি", "উর্দু", "অসমীয়া", "তামিল", "তেলুগু",
        "গুজরাটি", "মারাঠি", "পাঞ্জাবি", "নেপালি", "সিংহলি",
        "স্পেনীয়", "ফরাসি", "জার্মান", "পর্তুগিজ", "রুশ", "চীনা (সরলীকৃত)",
        "চীনা (প্রথাগত)", "জাপানি", "কোরীয়", "তুর্কি", "ইন্দোনেশীয়", "মালয়",
        "থাই", "ভিয়েতনামি", "ইতালীয়", "ডাচ", "পোলিশ", "ইউক্রেনীয়", "ফারসি",
        "হিব্রু", "সুইডিশ", "নরওয়েজীয়", "ডেনিশ", "ফিনিশ", "গ্রিক"
    )

    val all: List<TranslateLanguage> by lazy {
        CODES.indices.map { i -> TranslateLanguage(CODES[i], EN[i], BN[i]) }
    }

    fun name(code: String?, en: Boolean = false): String {
        if (code == null) return if (en) "Bengali" else "বাংলা"
        val idx = CODES.indexOfFirst { it.equals(code, ignoreCase = true) }
        return if (idx >= 0) (if (en) EN[idx] else BN[idx]) else (if (en) "Bengali" else "বাংলা")
    }
}
