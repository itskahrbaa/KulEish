package com.hiredcamp.kuleish.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.hiredcamp.kuleish.R

val Greta = FontFamily(
    Font(resId = R.font.greta_arabic_regular, weight = FontWeight.Normal),
    Font(resId = R.font.greta_arabic_medium, weight = FontWeight.Medium),
    Font(resId = R.font.greta_arabic_bold, weight = FontWeight.Bold)
)

val DroidArabicKufi = FontFamily(
    Font(resId = R.font.droid_arabic_kufi_bold, weight = FontWeight.Bold),
)


val KulEishTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = DroidArabicKufi,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 28.sp,
    ),
    headlineLarge = TextStyle(
        fontFamily = DroidArabicKufi,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = DroidArabicKufi,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = DroidArabicKufi,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
    ),
    labelMedium = TextStyle(
        fontFamily = DroidArabicKufi,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
    )
)