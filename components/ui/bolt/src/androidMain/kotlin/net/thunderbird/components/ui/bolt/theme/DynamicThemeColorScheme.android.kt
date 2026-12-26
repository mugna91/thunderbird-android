package net.thunderbird.components.ui.bolt.theme

import android.os.Build
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

@Composable
internal actual fun dynamicThemeColorScheme(base: ThemeColorScheme, darkTheme: Boolean): ThemeColorScheme? {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return null

    val context = LocalContext.current
    val dynamic = if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)

    return base.withMaterialColors(dynamic)
}

private fun ThemeColorScheme.withMaterialColors(colors: ColorScheme) = copy(
    primary = colors.primary,
    onPrimary = colors.onPrimary,
    primaryContainer = colors.primaryContainer,
    onPrimaryContainer = colors.onPrimaryContainer,
    secondary = colors.secondary,
    onSecondary = colors.onSecondary,
    secondaryContainer = colors.secondaryContainer,
    onSecondaryContainer = colors.onSecondaryContainer,
    tertiary = colors.tertiary,
    onTertiary = colors.onTertiary,
    tertiaryContainer = colors.tertiaryContainer,
    onTertiaryContainer = colors.onTertiaryContainer,
    error = colors.error,
    onError = colors.onError,
    errorContainer = colors.errorContainer,
    onErrorContainer = colors.onErrorContainer,
    surfaceDim = colors.surfaceDim,
    surface = colors.surface,
    surfaceBright = colors.surfaceBright,
    onSurface = colors.onSurface,
    onSurfaceVariant = colors.onSurfaceVariant,
    surfaceContainerLowest = colors.surfaceContainerLowest,
    surfaceContainerLow = colors.surfaceContainerLow,
    surfaceContainer = colors.surfaceContainer,
    surfaceContainerHigh = colors.surfaceContainerHigh,
    surfaceContainerHighest = colors.surfaceContainerHighest,
    inverseSurface = colors.inverseSurface,
    inverseOnSurface = colors.inverseOnSurface,
    inversePrimary = colors.inversePrimary,
    outline = colors.outline,
    outlineVariant = colors.outlineVariant,
    scrim = colors.scrim,
)
