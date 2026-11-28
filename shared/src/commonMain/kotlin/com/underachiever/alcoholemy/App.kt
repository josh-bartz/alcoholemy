package com.underachiever.alcoholemy

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.underachiever.alcoholemy.ui.AlchemyPalette
import com.underachiever.alcoholemy.ui.AlcoholemyScreen

private val AlcoholemyColorScheme = darkColorScheme(
    primary = AlchemyPalette.BrassGold,
    secondary = AlchemyPalette.ElixirGreen,
    tertiary = AlchemyPalette.RegretCrimson,
    background = AlchemyPalette.ObsidianBg,
    surface = AlchemyPalette.PanelSurface,
    onPrimary = AlchemyPalette.ObsidianBg,
    onBackground = AlchemyPalette.ParchmentLight,
    onSurface = AlchemyPalette.ParchmentLight
)

@Composable
@Preview
fun App() {
    MaterialTheme(colorScheme = AlcoholemyColorScheme) {
        AlcoholemyScreen()
    }
}
