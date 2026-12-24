/*
 * Copyright © 2026 Bangla Browser (Mamun015)
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.mamun015.banglabrowser.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mamun015.banglabrowser.R

object ThemeMode {
    const val SYSTEM = "system"
    const val LIGHT = "light"
    const val DARK = "dark"
    const val FORCE = "force"
}

val BanglaDisplayFamily = FontFamily(Font(R.font.hind_siliguri))
val BanglaBodyFamily = FontFamily(Font(R.font.hind_siliguri))
val BanglaMonoFamily = FontFamily.Monospace

// Sonar Bangla Editorial Palette: Deep Bengal Emerald + Crimson Sun + Warm Ivory
val BanglaLightColors = lightColorScheme(
    primary = Color(0xFF006A4E),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFCDEEE2),
    onPrimaryContainer = Color(0xFF002117),
    secondary = Color(0xFFC92A3E),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFDADE),
    onSecondaryContainer = Color(0xFF40000D),
    tertiary = Color(0xFFB37412),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFE5B8),
    onTertiaryContainer = Color(0xFF2D1900),
    background = Color(0xFFF5F7F2),
    onBackground = Color(0xFF101915),
    surface = Color(0xFFF0F4EE),
    onSurface = Color(0xFF101915),
    surfaceVariant = Color(0xFFDFE6DC),
    onSurfaceVariant = Color(0xFF47554D),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF4F8F2),
    surfaceContainer = Color(0xFFEAF1E8),
    surfaceContainerHigh = Color(0xFFDFEAE0),
    surfaceContainerHighest = Color(0xFFD4E2D5),
    outline = Color(0xFF7D8C83),
    outlineVariant = Color(0xFFC8D5CA),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002)
)

// Deep Botanical Forest Charcoal + Emerald Glow + Soft Crimson
val BanglaDarkColors = darkColorScheme(
    primary = Color(0xFF4CDAA6),
    onPrimary = Color(0xFF003827),
    primaryContainer = Color(0xFF00513B),
    onPrimaryContainer = Color(0xFFCDEEE2),
    secondary = Color(0xFFFF6B7D),
    onSecondary = Color(0xFF4A0010),
    secondaryContainer = Color(0xFF7A1224),
    onSecondaryContainer = Color(0xFFFFDADE),
    tertiary = Color(0xFFF2BE65),
    onTertiary = Color(0xFF3E2600),
    tertiaryContainer = Color(0xFF5D3A00),
    onTertiaryContainer = Color(0xFFFFE5B8),
    background = Color(0xFF0A110E),
    onBackground = Color(0xFFE9F2EC),
    surface = Color(0xFF101A15),
    onSurface = Color(0xFFE9F2EC),
    surfaceVariant = Color(0xFF1E2B24),
    onSurfaceVariant = Color(0xFF9FB2A7),
    surfaceContainerLowest = Color(0xFF060B09),
    surfaceContainerLow = Color(0xFF111B16),
    surfaceContainer = Color(0xFF16221C),
    surfaceContainerHigh = Color(0xFF1E2D25),
    surfaceContainerHighest = Color(0xFF26382E),
    outline = Color(0xFF52665B),
    outlineVariant = Color(0xFF293B31),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6)
)

val BanglaTypography = Typography(
    headlineSmall = TextStyle(
        fontFamily = BanglaDisplayFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 23.sp,
        lineHeight = 30.sp
    ),
    titleLarge = TextStyle(
        fontFamily = BanglaDisplayFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 27.sp
    ),
    titleMedium = TextStyle(
        fontFamily = BanglaDisplayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 23.sp
    ),
    titleSmall = TextStyle(
        fontFamily = BanglaDisplayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = BanglaBodyFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 23.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = BanglaBodyFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 21.sp
    ),
    bodySmall = TextStyle(
        fontFamily = BanglaBodyFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 18.sp
    ),
    labelLarge = TextStyle(
        fontFamily = BanglaBodyFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontFamily = BanglaBodyFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    labelSmall = TextStyle(
        fontFamily = BanglaBodyFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 15.sp
    )
)

val BanglaShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

fun Color.toCssHex(): String = String.format("#%06X", 0xFFFFFF and this.toArgb())
fun Color.toBareHex6(): String = String.format("%06x", 0xFFFFFF and this.toArgb())

private fun Color.blendToward(target: Color, ratio: Float): Color {
    val t = ratio.coerceIn(0f, 1f)
    return Color(
        red = red + (target.red - red) * t,
        green = green + (target.green - green) * t,
        blue = blue + (target.blue - blue) * t,
        alpha = 1f
    )
}

private fun polishDynamicScheme(base: ColorScheme, isDark: Boolean): ColorScheme {
    return if (isDark) {
        val deepBg = base.background.blendToward(Color(0xFF0A110E), 0.4f)
        base.copy(
            background = deepBg,
            surface = deepBg.blendToward(base.primary, 0.05f),
            surfaceContainerLowest = Color(0xFF060B09),
            surfaceContainerLow = deepBg.blendToward(base.primary, 0.07f),
            surfaceContainer = deepBg.blendToward(base.primary, 0.11f),
            surfaceContainerHigh = deepBg.blendToward(base.primary, 0.16f),
            surfaceContainerHighest = deepBg.blendToward(base.primary, 0.22f),
            outlineVariant = base.outlineVariant.blendToward(base.onSurface, 0.09f)
        )
    } else {
        val warmBg = base.background.blendToward(Color(0xFFF5F7F2), 0.45f)
        base.copy(
            background = warmBg,
            surface = warmBg.blendToward(base.primary, 0.04f),
            surfaceContainerLowest = Color.White,
            surfaceContainerLow = warmBg.blendToward(base.primary, 0.06f),
            surfaceContainer = warmBg.blendToward(base.primary, 0.10f),
            surfaceContainerHigh = warmBg.blendToward(base.primary, 0.14f),
            surfaceContainerHighest = warmBg.blendToward(base.primary, 0.19f),
            outlineVariant = base.outlineVariant.blendToward(base.primary, 0.12f)
        )
    }
}

@Composable
fun resolveBanglaColors(
    themeMode: String,
    materialYou: Boolean
): Pair<ColorScheme, Boolean> {
    val systemDark = isSystemInDarkTheme()
    val isDark = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK, ThemeMode.FORCE -> true
        else -> systemDark
    }
    val context = LocalContext.current
    val scheme = if (materialYou && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val raw = if (isDark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        polishDynamicScheme(raw, isDark)
    } else {
        if (isDark) BanglaDarkColors else BanglaLightColors
    }
    return scheme to isDark
}

@Composable
fun BanglaTheme(
    themeMode: String = ThemeMode.SYSTEM,
    materialYou: Boolean = false,
    content: @Composable () -> Unit
) {
    val (scheme, _) = resolveBanglaColors(themeMode, materialYou)
    MaterialTheme(
        colorScheme = scheme,
        typography = BanglaTypography,
        shapes = BanglaShapes,
        content = content
    )
}
