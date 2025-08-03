package com.lakshman.tripmate.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryDefault, // Color(0xFF3F52B4)
    onPrimary = NeutralBGDefault, // Color(0xFFFFFFFF)
    primaryContainer = PrimaryWeak, // Color(0xFFF2F4FC)
    onPrimaryContainer = PrimaryPressed, // Color(0xFF323D76)

    secondary = SecondaryDefault, // Color(0xFFB22459)
    onSecondary = NeutralBGDefault, // Color(0xFFFFFFFF)
    secondaryContainer = SecondaryWeak, // Color(0xFFFCF3F6)
    onSecondaryContainer = SecondaryPressed, // Color(0xFF7B2041)

    tertiary = InfoDefault, // Color(0xFF1D4ED8)
    onTertiary = NeutralBGDefault, // Color(0xFFFFFFFF)
    tertiaryContainer = InfoWeak, // Color(0xFFEFF3FF)
    onTertiaryContainer = InfoPressed, // Color(0xFF1E3A8A)

    error = ErrorDefault, // Color(0xFFB91C21)
    onError = NeutralBGDefault, // Color(0xFFFFFFFF)
    errorContainer = ErrorWeak, // Color(0xFFFEF2F2)
    onErrorContainer = ErrorPressed, // Color(0xFF7F1D20)

    background = NeutralBGDefault, // Color(0xFFFFFFFF)
    onBackground = TextIconStrong, // Color(0xFF111527)

    surface = NeutralBGDefault, // Color(0xFFFFFFFF)
    onSurface = TextIconDefault, // Color(0xFF373B51)
    surfaceVariant = NeutralBGWeak, // Color(0xFFF7F7FA)
    onSurfaceVariant = TextIconWeak1, // Color(0xFF4B4F63)

    surfaceTint = PrimaryDefault, // Color(0xFF3F52B4)
    inverseSurface = TextIconStrong, // Color(0xFF111527)
    inverseOnSurface = NeutralBGDefault, // Color(0xFFFFFFFF)
    inversePrimary = PrimaryWeak, // Color(0xFFF2F4FC)

    outline = NeutralBorderDefault, // Color(0xFF9C9FAF)
    outlineVariant = NeutralBorderWeak, // Color(0xFFD1D3DB)

    scrim = TextIconStrong, // Color(0xFF111527)

    surfaceBright = NeutralBGDefault, // Color(0xFFFFFFFF)
    surfaceDim = NeutralBGWeak, // Color(0xFFF7F7FA)
    surfaceContainer = NeutralBGWeak, // Color(0xFFF7F7FA)
    surfaceContainerHigh = NeutralBGDisabled, // Color(0xFFE5E6EB)
    surfaceContainerHighest = NeutralBorderWeak, // Color(0xFFD1D3DB)
    surfaceContainerLow = NeutralBGDefault, // Color(0xFFFFFFFF)
    surfaceContainerLowest = NeutralBGDefault // Color(0xFFFFFFFF)
)

@Composable
fun TripMateTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    // Handle system UI
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    val tripMateColors = remember { TripMateCustomColors() }
    val tripMateTypography = remember { TripMateTypography() }

    CompositionLocalProvider (LocalTripMateCustomColors provides tripMateColors,
            LocalTripMateTypography provides tripMateTypography,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = tripMateTypography.toMaterial3Typography(),
            content = content
        )
    }
}
val MaterialTheme.tripMateColors: TripMateCustomColors
    @Composable
    @ReadOnlyComposable
    get() = LocalTripMateCustomColors.current

val MaterialTheme.tripMateTypography: TripMateTypography
    @Composable
    @ReadOnlyComposable
    get() = LocalTripMateTypography.current
