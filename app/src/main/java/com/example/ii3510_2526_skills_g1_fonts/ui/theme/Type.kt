package com.example.ii3510_2526_skills_g1_fonts.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Instructions:
 *
 * 1) Add your font files to `app/src/main/res/font/` (lowercase filenames only. underscores can be used).
 * 2) Create a `FontFamily` that references your fonts (see `res/font/README_fonts.txt`).
 * 3) Replace `FontFamily.Default` below with your `FontFamily` so your fonts are used
 *    throughout the app via `AppTypography`.
 *
 * Example (Kotlin):
 *   val customFont = FontFamily(
 *       Font(R.font.custom_regular, FontWeight.Normal),
 *       Font(R.font.custom_bold, FontWeight.Bold)
 *   )
 *
 * Then update `bodyLarge = TextStyle(fontFamily = customFont, ...)`.
 *
 * This file intentionally leaves `FontFamily.Default` so you can complete the task.
 */

val AppTypography = Typography(
    bodyLarge = TextStyle(
        // Default font family for now — students should swap this for their custom font family
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)