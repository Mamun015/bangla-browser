/*
 * Copyright © 2026 Bangla Browser (Mamun015)
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.mamun015.banglabrowser.core

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AppLanguage(
    val code: String,
    val nativeName: String,
    val englishName: String,
    val translateCode: String = code,
    val isRtl: Boolean = false
)

object Lang {
    private val BENGALI = AppLanguage("bn", "বাংলা", "বাংলা", translateCode = "bn", isRtl = false)

    val supportedLanguages: List<AppLanguage> = listOf(BENGALI)

    private val _isEnFlow = MutableStateFlow(false)
    val isEnFlow: StateFlow<Boolean> = _isEnFlow.asStateFlow()

    private val _langFlow = MutableStateFlow("bn")
    val langFlow: StateFlow<String> = _langFlow.asStateFlow()

    fun init(context: Context, prefs: SharedPreferences) {
        prefs.edit()
            .putString("lang", "bn")
            .apply()
        _isEnFlow.value = false
        _langFlow.value = "bn"
    }

    fun code(): String = "bn"

    fun isEn(): Boolean = false

    fun isRtl(code: String? = null): Boolean = false

    fun defaultTranslateCode(): String = "bn"

    fun currentLanguage(): AppLanguage = BENGALI

    fun find(code: String?): AppLanguage = BENGALI

    fun setLanguage(prefs: SharedPreferences, code: String) {
        prefs.edit().putString("lang", "bn").apply()
        _isEnFlow.value = false
        _langFlow.value = "bn"
    }

    fun setEn(prefs: SharedPreferences, enabled: Boolean) {
        setLanguage(prefs, "bn")
    }

    fun t(bn: String): String = bn

    fun onOff(on: Boolean): String = if (on) "চালু" else "বন্ধ"

    fun f(bn: String, vararg args: Any?): String {
        return try {
            String.format(bn, *args)
        } catch (_: Exception) {
            bn
        }
    }
}
