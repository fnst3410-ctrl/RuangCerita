package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

val DisplayFontFamily = FontFamily(
    Font(R.font.playfair_display, FontWeight.Normal),
    Font(R.font.playfair_display, FontWeight.Medium),
    Font(R.font.playfair_display, FontWeight.SemiBold),
    Font(R.font.playfair_display, FontWeight.Bold),
)

val SerifFontFamily = FontFamily(
    Font(R.font.source_serif_4, FontWeight.Normal),
    Font(R.font.source_serif_4, FontWeight.Medium),
    Font(R.font.source_serif_4, FontWeight.SemiBold),
)

val MonoFontFamily = FontFamily(
    Font(R.font.ibm_plex_mono, FontWeight.Normal),
    Font(R.font.ibm_plex_mono, FontWeight.Medium),
)

@Immutable
data class EditorialColors(
    val paperBackground: Color,
    val cardSurface: Color,
    val elevatedSurface: Color,
    val inkPrimary: Color,
    val inkBody: Color,
    val inkMuted: Color,
    val inkSubtle: Color,
    val borderHairline: Color,
    val borderStrong: Color,
    val accent: Color,
    val accentPressed: Color,
    val accentOnAccent: Color,
    val inverseSurface: Color,
    val onInverseSurface: Color,
)

val LightEditorialColors = EditorialColors(
    paperBackground = Color(0xFFFBF9F5),
    cardSurface = Color(0xFFF4F0E8),
    elevatedSurface = Color(0xFFFFFFFF),
    inkPrimary = Color(0xFF0C0A09),
    inkBody = Color(0xFF292524),
    inkMuted = Color(0xFF57534E),
    inkSubtle = Color(0xFF78716C),
    borderHairline = Color(0xFFE7E5E4),
    borderStrong = Color(0xFFD6D3D1),
    accent = Color(0xFF7C2D12),
    accentPressed = Color(0xFF66240E),
    accentOnAccent = Color(0xFFFAFAF9),
    inverseSurface = Color(0xFF1C1917),
    onInverseSurface = Color(0xFFFAFAF9),
)

val DarkEditorialColors = EditorialColors(
    paperBackground = Color(0xFF141311),
    cardSurface = Color(0xFF1B1916),
    elevatedSurface = Color(0xFF221F1B),
    inkPrimary = Color(0xFFFAFAF9),
    inkBody = Color(0xFFEAE5DD),
    inkMuted = Color(0xFFA8A29E),
    inkSubtle = Color(0xFF78716C),
    borderHairline = Color(0xFF292524),
    borderStrong = Color(0xFF44403C),
    accent = Color(0xFFE2A890),
    accentPressed = Color(0xFFC2785C),
    accentOnAccent = Color(0xFF141311),
    inverseSurface = Color(0xFFF5F5F4),
    onInverseSurface = Color(0xFF0C0A09),
)

val LocalEditorialColors = staticCompositionLocalOf { LightEditorialColors }

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF7C2D12),
    onPrimary = Color(0xFFFAFAF9),
    primaryContainer = Color(0xFFF4F0E8),
    onPrimaryContainer = Color(0xFF7C2D12),
    secondary = Color(0xFF1C1917),
    onSecondary = Color(0xFFFAFAF9),
    background = Color(0xFFFBF9F5),
    onBackground = Color(0xFF1C1917),
    surface = Color(0xFFFBF9F5),
    onSurface = Color(0xFF1C1917),
    surfaceVariant = Color(0xFFF4F0E8),
    onSurfaceVariant = Color(0xFF57534E),
    outline = Color(0xFFD6D3D1),
    outlineVariant = Color(0xFFE7E5E4),
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFC2785C),
    onPrimary = Color(0xFF141311),
    primaryContainer = Color(0xFF29211C),
    onPrimaryContainer = Color(0xFFE2A890),
    secondary = Color(0xFFF5F5F4),
    onSecondary = Color(0xFF141311),
    background = Color(0xFF141311),
    onBackground = Color(0xFFEAE5DD),
    surface = Color(0xFF141311),
    onSurface = Color(0xFFEAE5DD),
    surfaceVariant = Color(0xFF1B1916),
    onSurfaceVariant = Color(0xFFA8A29E),
    outline = Color(0xFF44403C),
    outlineVariant = Color(0xFF292524),
)

val EditorialTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = DisplayFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 36.sp,
        lineHeight = 42.sp,
        letterSpacing = (-0.5).sp,
    ),
    headlineLarge = TextStyle(
        fontFamily = DisplayFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 28.sp,
        lineHeight = 35.sp,
        letterSpacing = (-0.25).sp,
    ),
    headlineMedium = TextStyle(
        fontFamily = DisplayFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 23.sp,
        lineHeight = 30.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = DisplayFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 20.sp,
        lineHeight = 27.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = DisplayFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp,
        lineHeight = 23.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = SerifFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 17.sp,
        lineHeight = 30.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = SerifFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 24.sp,
    ),
    bodySmall = TextStyle(
        fontFamily = SerifFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 20.sp,
    ),
    labelLarge = TextStyle(
        fontFamily = SerifFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp,
        lineHeight = 18.sp,
    ),
    labelMedium = TextStyle(
        fontFamily = MonoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.2.sp,
    ),
    labelSmall = TextStyle(
        fontFamily = MonoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.3.sp,
    ),
)

val EditorialShapes = Shapes(
    extraSmall = RoundedCornerShape(2.dp),
    small = RoundedCornerShape(2.dp),
    medium = RoundedCornerShape(4.dp),
    large = RoundedCornerShape(4.dp),
    extraLarge = RoundedCornerShape(6.dp),
)

@Composable
fun RuangCeritaTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val editorialColors = if (darkTheme) DarkEditorialColors else LightEditorialColors

    CompositionLocalProvider(LocalEditorialColors provides editorialColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = EditorialTypography,
            shapes = EditorialShapes,
            content = content,
        )
    }
}
