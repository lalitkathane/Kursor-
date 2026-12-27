package dev.arnv.bluke.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private fun style(w: FontWeight, s: Int, lh: Int, ls: Double = 0.0) = TextStyle(
    fontFamily = FontFamily.Default,
    fontWeight = w,
    fontSize = s.sp,
    lineHeight = lh.sp,
    letterSpacing = ls.sp
)

val Typography = Typography(
    headlineLarge  = style(FontWeight.Bold,     30, 36),
    headlineMedium = style(FontWeight.Bold,     24, 30),
    headlineSmall  = style(FontWeight.SemiBold, 20, 26),
    titleLarge     = style(FontWeight.SemiBold, 20, 26),
    titleMedium    = style(FontWeight.Medium,   16, 22, 0.1),
    bodyLarge      = style(FontWeight.Normal,   15, 22, 0.15),
    bodyMedium     = style(FontWeight.Normal,   14, 20, 0.15),
    bodySmall      = style(FontWeight.Normal,   12, 16, 0.4),
    labelLarge     = style(FontWeight.Medium,   14, 20, 0.1),
    labelMedium    = style(FontWeight.Medium,   12, 16, 0.6),
    labelSmall     = style(FontWeight.Medium,   11, 16, 0.5)
)
