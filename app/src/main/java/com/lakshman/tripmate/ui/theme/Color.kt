package com.lakshman.tripmate.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

val NeutralBGDefault = Color(0xFFFFFFFF)
val NeutralBGWeak = Color(0xFFF7F7FA)
val NeutralBGDisabled = Color(0xFFE5E6EB)
val NeutralBorderWeak = Color(0xFFD1D3DB)
val NeutralBorderDefault = Color(0xFF9C9FAF)
val NeutralBorderPressed = Color(0xFF111527)
val PrimaryWeak = Color(0xFFF2F4FC)
val PrimaryDefault = Color(0xFF3F52B4)
val PrimaryPressed = Color(0xFF323D76)
val SecondaryWeak = Color(0xFFFCF3F6)
val SecondaryDefault = Color(0xFFB22459)
val SecondaryPressed = Color(0xFF7B2041)
val SuccessWeak = Color(0xFFECFDF8)
val SuccessDefault = Color(0xFF047857)
val SuccessPressed = Color(0xFF074E3A)
val WarningWeak = Color(0xFFFFF4EB)
val WarningDefault = Color(0xFFB45309)
val WarningPressed = Color(0xFF783C10)
val ErrorWeak = Color(0xFFFEF2F2)
val ErrorDefault = Color(0xFFB91C21)
val ErrorPressed = Color(0xFF7F1D20)
val InfoWeak = Color(0xFFEFF3FF)
val InfoDefault = Color(0xFF1D4ED8)
val InfoPressed = Color(0xFF1E3A8A)
val TextIconStrong = Color(0xFF111527)
val TextIconDefault = Color(0xFF373B51)
val TextIconWeak1 = Color(0xFF4B4F63)
val TextIconWeak2 = Color(0xFF6B6E80)
val TextIconDisabled = Color(0xFF9C9FAF)

@Immutable
data class TripMateCustomColors(
    val neutralBorderPressed: Color = NeutralBorderPressed,
    val successWeak: Color = SuccessWeak,
    val successDefault: Color = SuccessDefault,
    val successPressed: Color = SuccessPressed,
    val warningWeak: Color = WarningWeak,
    val warningDefault: Color = WarningDefault,
    val warningPressed: Color = WarningPressed,
    val textIconWeak2: Color = TextIconWeak2,
    val textIconDisabled: Color = TextIconDisabled,
)

// Create CompositionLocal for custom colors
val LocalTripMateCustomColors = staticCompositionLocalOf { TripMateCustomColors() }

