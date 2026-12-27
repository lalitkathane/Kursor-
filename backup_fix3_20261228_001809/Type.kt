package dev.arnv.bluke.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val Typography = Typography(
    headlineLarge = TextStyle(FontFamily.Default, FontWeight.Bold, 30.sp, 36.sp, 0.sp),
    headlineMedium = TextStyle(FontFamily.Default, FontWeight.Bold, 24.sp, 30.sp, 0.sp),
    headlineSmall = TextStyle(FontFamily.Default, FontWeight.SemiBold, 20.sp, 26.sp, 0.sp),
    titleLarge = TextStyle(FontFamily.Default, FontWeight.SemiBold, 20.sp, 26.sp, 0.sp),
    titleMedium = TextStyle(FontFamily.Default, FontWeight.Medium, 16.sp, 22.sp, 0.1.sp),
    bodyLarge = TextStyle(FontFamily.Default, FontWeight.Normal, 15.sp, 22.sp, 0.15.sp),
    bodyMedium = TextStyle(FontFamily.Default, FontWeight.Normal, 14.sp, 20.sp, 0.15.sp),
    bodySmall = TextStyle(FontFamily.Default, FontWeight.Normal, 12.sp, 16.sp, 0.4.sp),
    labelLarge = TextStyle(FontFamily.Default, FontWeight.Medium, 14.sp, 20.sp, 0.1.sp),
    labelMedium = TextStyle(FontFamily.Default, FontWeight.Medium, 12.sp, 16.sp, 0.6.sp),
    labelSmall = TextStyle(FontFamily.Default, FontWeight.Medium, 11.sp, 16.sp, 0.5.sp)
)