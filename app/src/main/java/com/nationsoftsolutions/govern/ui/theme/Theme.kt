package com.nationsoftsolutions.govern.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Typography

private val LightColors = lightColorScheme(
    primary = Teal,
    onPrimary = Color(0xFF04201E),
    secondary = NavyMid,
    onSecondary = Color.White,
    background = Concrete,
    onBackground = Ink,
    surface = Paper,
    onSurface = Ink,
    surfaceVariant = Color(0xFFDCE3EC),
    onSurfaceVariant = Color(0xFF5B6B82),
    outline = Color(0x1F0C1B33),
    error = Poor,
)

private val DarkColors = darkColorScheme(
    primary = Teal,
    onPrimary = Color(0xFF04201E),
    secondary = TealDeep,
    onSecondary = Color.White,
    background = Night,
    onBackground = Color(0xFFE8EEF6),
    surface = SurfaceDark,
    onSurface = Color(0xFFE8EEF6),
    surfaceVariant = NavyMid,
    onSurfaceVariant = SteelDark,
    outline = Color(0x1FE8EEF6),
    error = PoorDark,
)

private val GovernType = Typography(
    displayLarge = TextStyle(fontWeight = FontWeight.Bold, fontSize = 44.sp, fontFamily = FontFamily.SansSerif),
    headlineMedium = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 24.sp),
    titleLarge = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 20.sp),
    titleMedium = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 16.sp),
    bodyLarge = TextStyle(fontSize = 16.sp, lineHeight = 22.sp),
    bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 20.sp),
    labelSmall = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.sp,
        letterSpacing = 1.4.sp,
        fontFamily = FontFamily.Monospace,
    ),
)

@Composable
fun GovernTheme(dark: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (dark) DarkColors else LightColors,
        typography = GovernType,
        content = content,
    )
}
