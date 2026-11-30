package com.mlls.music.desktop.ui

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import com.mlls.music.desktop.DesktopContainer
import com.mlls.music.desktop.player.PlayerController

val LocalDesktopContainer = staticCompositionLocalOf<DesktopContainer> { error("no desktop container") }

val LocalPlayer = staticCompositionLocalOf<PlayerController> { error("no player") }

val LocalTrayAvailable = staticCompositionLocalOf { true }

val LocalBackdropAvailable = staticCompositionLocalOf { false }

val LocalWindowShown = compositionLocalOf { true }
