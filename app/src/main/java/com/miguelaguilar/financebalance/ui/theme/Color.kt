package com.miguelaguilar.financebalance.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

// Laguna, tema claro
val LightPrimary = Color(0xFF00796B)
val LightOnPrimary = Color(0xFFFFFFFF)
val LightPrimaryContainer = Color(0xFFB2F0E6)
val LightOnPrimaryContainer = Color(0xFF00201C)
val LightSecondary = Color(0xFFFFC24B)
val LightOnSecondary = Color(0xFF3D2A00)
val LightTertiary = Color(0xFF6A4FB3)
val LightOnTertiary = Color(0xFFFFFFFF)
val LightSurface = Color(0xFFF7FBFA)
val LightOnSurface = Color(0xFF15201E)
val LightOnSurfaceVariant = Color(0xFF4F5E5B)
val LightSurfaceContainer = Color(0xFFFFFFFF)
val LightSurfaceContainerHigh = Color(0xFFEAF2F0)
val LightError = Color(0xFFC62828)

// Laguna, tema oscuro
val DarkPrimary = Color(0xFF5FD4C0)
val DarkOnPrimary = Color(0xFF003731)
val DarkPrimaryContainer = Color(0xFF005047)
val DarkOnPrimaryContainer = Color(0xFFB2F0E6)
val DarkSecondary = Color(0xFF5C4300)
val DarkOnSecondary = Color(0xFFFFE49A)
val DarkTertiary = Color(0xFFC7B8FF)
val DarkOnTertiary = Color(0xFF2A1763)
val DarkSurface = Color(0xFF0E1716)
val DarkOnSurface = Color(0xFFDCE8E5)
val DarkOnSurfaceVariant = Color(0xFFA9BAB6)
val DarkSurfaceContainer = Color(0xFF16221F)
val DarkSurfaceContainerHigh = Color(0xFF22302D)
val DarkError = Color(0xFFFF8A80)

@Immutable
data class ExtendedColors(
    val ingreso: Color,
    val pendingBg: Color,
    val pendingText: Color,
    val heroA: Color,
    val heroB: Color,
    val heroTrack: Color,
    val splashA: Color,
    val splashMid: Color,
    val splashB: Color,
)

val LightExtendedColors = ExtendedColors(
    ingreso = Color(0xFF1B7F3B),
    pendingBg = Color(0xFFFFF1D6),
    pendingText = Color(0xFF7A4B00),
    heroA = Color(0xFF00796B),
    heroB = Color(0xFF00463D),
    heroTrack = Color(0x38FFFFFF),
    splashA = Color(0xFFFFFFFF),
    splashMid = Color(0xFFF0FDF8),
    splashB = Color(0xFFC7F5E2),
)

val DarkExtendedColors = ExtendedColors(
    ingreso = Color(0xFF7BD994),
    pendingBg = Color(0xFF4A3600),
    pendingText = Color(0xFFFFDEA3),
    heroA = Color(0xFF005047),
    heroB = Color(0xFF002E28),
    heroTrack = Color(0x2EDCE8E5),
    splashA = Color(0xFF0F1B3D),
    splashMid = Color(0xFF0E4D5C),
    splashB = Color(0xFF10B981),
)
