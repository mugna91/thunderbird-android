package net.thunderbird.components.ui.bolt.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight

@Immutable
data class ThemeTypography(
    val displayLarge: TextStyle,
    val displayMedium: TextStyle,
    val displaySmall: TextStyle,
    val headlineLarge: TextStyle,
    val headlineMedium: TextStyle,
    val headlineSmall: TextStyle,
    val titleLarge: TextStyle,
    val titleMedium: TextStyle,
    val titleSmall: TextStyle,
    val bodyLarge: TextStyle,
    val bodyMedium: TextStyle,
    val bodySmall: TextStyle,
    val labelLarge: TextStyle,
    val labelMedium: TextStyle,
    val labelSmall: TextStyle,
)

/**
 *  Convert [ThemeTypography] to Material 3 [Typography]
 */
internal fun ThemeTypography.toMaterial3Typography() = Typography(
    displayLarge = displayLarge,
    displayMedium = displayMedium,
    displaySmall = displaySmall,
    headlineLarge = headlineLarge,
    headlineMedium = headlineMedium,
    headlineSmall = headlineSmall,
    titleLarge = titleLarge,
    titleMedium = titleMedium,
    titleSmall = titleSmall,
    bodyLarge = bodyLarge,
    bodyMedium = bodyMedium,
    bodySmall = bodySmall,
    labelLarge = labelLarge,
    labelMedium = labelMedium,
    labelSmall = labelSmall,
    displayLargeEmphasized = displayLarge.copy(fontWeight = FontWeight.Medium),
    displayMediumEmphasized = displayMedium.copy(fontWeight = FontWeight.Medium),
    displaySmallEmphasized = displaySmall.copy(fontWeight = FontWeight.Medium),
    headlineLargeEmphasized = headlineLarge.copy(fontWeight = FontWeight.Medium),
    headlineMediumEmphasized = headlineMedium.copy(fontWeight = FontWeight.Medium),
    headlineSmallEmphasized = headlineSmall.copy(fontWeight = FontWeight.Medium),
    titleLargeEmphasized = titleLarge.copy(fontWeight = FontWeight.Medium),
    titleMediumEmphasized = titleMedium.copy(fontWeight = FontWeight.Bold),
    titleSmallEmphasized = titleSmall.copy(fontWeight = FontWeight.Bold),
    bodyLargeEmphasized = bodyLarge.copy(fontWeight = FontWeight.Medium),
    bodyMediumEmphasized = bodyMedium.copy(fontWeight = FontWeight.Medium),
    bodySmallEmphasized = bodySmall.copy(fontWeight = FontWeight.Medium),
    labelLargeEmphasized = labelLarge.copy(fontWeight = FontWeight.Bold),
    labelMediumEmphasized = labelMedium.copy(fontWeight = FontWeight.Bold),
    labelSmallEmphasized = labelSmall.copy(fontWeight = FontWeight.Bold),
)

internal val LocalThemeTypography = staticCompositionLocalOf<ThemeTypography> {
    error("No ThemeTypography provided")
}
