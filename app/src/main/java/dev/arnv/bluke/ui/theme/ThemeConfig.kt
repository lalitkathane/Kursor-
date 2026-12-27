package dev.arnv.bluke.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable

val AccentColors = listOf(
    Color(0xFF0A3D91), // Bluke Blue
    Color(0xFFD32F2F), Color(0xFFC2185B), Color(0xFF7B1FA2), Color(0xFF512DA8),
    Color(0xFF303F9F), Color(0xFF1976D2), Color(0xFF0288D1), Color(0xFF0097A7),
    Color(0xFF00796B), Color(0xFF388E3C), Color(0xFF689F38), Color(0xFFAFB42B),
    Color(0xFFFBC02D), Color(0xFFFFA000), Color(0xFFF57C00), Color(0xFFE64A19),
    Color(0xFF5D4037), Color(0xFF616161), Color(0xFF455A64)
)

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun getCookieShape(sides: Int): androidx.compose.ui.graphics.Shape {
    return if (sides <= 5) MaterialShapes.Pentagon.toShape() else MaterialShapes.Cookie7Sided.toShape()
}

