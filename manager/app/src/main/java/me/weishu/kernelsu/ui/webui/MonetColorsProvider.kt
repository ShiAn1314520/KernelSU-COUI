package me.weishu.kernelsu.ui.webui

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import me.weishu.kernelsu.ui.LocalUiMode
import me.weishu.kernelsu.ui.UiMode
import io.github.suqi8.coui.kmp.theme.COUITheme
import java.util.concurrent.atomic.AtomicReference

/**
 * @author rifsxd
 * @date 2025/6/2.
 */
object MonetColorsProvider {

    private val colorsCss: AtomicReference<String?> = AtomicReference(null)

    fun getColorsCss(): String {
        return colorsCss.get() ?: ""
    }

    @Composable
    fun UpdateCss(materialColorScheme: ColorScheme? = null) {
        when (LocalUiMode.current) {
            UiMode.Coui -> UpdateCssMiuix()
            UiMode.Material -> UpdateCssMaterial(materialColorScheme ?: MaterialTheme.colorScheme)
        }
    }

    @Composable
    private fun UpdateCssMiuix() {
        val colorScheme = COUITheme.colorScheme

        LaunchedEffect(colorScheme) {
            val monetColors = mapOf(
                "primary" to colorScheme.primary.toCssValue(),
                "onPrimary" to colorScheme.onPrimary.toCssValue(),
                "primaryContainer" to colorScheme.primary.toCssValue(),
                "onPrimaryContainer" to colorScheme.onPrimary.toCssValue(),
                "inversePrimary" to colorScheme.primary.toCssValue(),
                "secondary" to colorScheme.secondary.toCssValue(),
                "onSecondary" to colorScheme.labelOnColor.toCssValue(),
                "secondaryContainer" to colorScheme.secondaryContainer.toCssValue(),
                "onSecondaryContainer" to colorScheme.labelSecondary.toCssValue(),
                "tertiary" to colorScheme.containerTheme.toCssValue(),
                "onTertiary" to colorScheme.containerTheme.toCssValue(),
                "tertiaryContainer" to colorScheme.containerTheme.toCssValue(),
                "onTertiaryContainer" to colorScheme.labelOnColor.toCssValue(),
                "background" to colorScheme.background.toCssValue(),
                "onBackground" to colorScheme.labelPrimary.toCssValue(),
                "surface" to colorScheme.surface.toCssValue(),
                "tonalSurface" to colorScheme.backgroundElevated.toCssValue(),
                "onSurface" to colorScheme.labelPrimary.toCssValue(),
                "surfaceVariant" to colorScheme.controls.toCssValue(),
                "onSurfaceVariant" to colorScheme.labelSecondary.toCssValue(),
                "surfaceTint" to colorScheme.primary.toCssValue(),
                "inverseSurface" to colorScheme.disabledNeutral.toCssValue(),
                "inverseOnSurface" to colorScheme.backgroundElevated.toCssValue(),
                "error" to colorScheme.error.toCssValue(),
                "onError" to colorScheme.onError.toCssValue(),
                "errorContainer" to colorScheme.containerRed.toCssValue(),
                "onErrorContainer" to colorScheme.onError.toCssValue(),
                "outline" to colorScheme.outline.toCssValue(),
                "outlineVariant" to colorScheme.divider.toCssValue(),
                "scrim" to colorScheme.mask.toCssValue(),
                "surfaceBright" to colorScheme.surface.toCssValue(),
                "surfaceDim" to colorScheme.surface.toCssValue(),
                "surfaceContainer" to colorScheme.backgroundElevated.toCssValue(),
                "surfaceContainerHigh" to colorScheme.backgroundElevated.toCssValue(),
                "surfaceContainerHighest" to colorScheme.backgroundElevatedWithCard.toCssValue(),
                "surfaceContainerLow" to colorScheme.backgroundElevated.toCssValue(),
                "surfaceContainerLowest" to colorScheme.backgroundElevated.toCssValue(),
                "filledTonalButtonContentColor" to colorScheme.onPrimary.toCssValue(),
                "filledTonalButtonContainerColor" to colorScheme.secondaryContainer.toCssValue(),
                "filledTonalButtonDisabledContentColor" to colorScheme.labelSecondary.toCssValue(),
                "filledTonalButtonDisabledContainerColor" to colorScheme.controls.toCssValue(),
                "filledCardContentColor" to colorScheme.onPrimary.toCssValue(),
                "filledCardContainerColor" to colorScheme.primary.toCssValue(),
                "filledCardDisabledContentColor" to colorScheme.labelSecondary.toCssValue(),
                "filledCardDisabledContainerColor" to colorScheme.controls.toCssValue()
            )

            colorsCss.set(monetColors.toCssVars())
        }
    }

    @Composable
    private fun UpdateCssMaterial(colorScheme: ColorScheme) {
        LaunchedEffect(colorScheme) {
            val monetColors = mapOf(
                "primary" to colorScheme.primary.toCssValue(),
                "onPrimary" to colorScheme.onPrimary.toCssValue(),
                "primaryContainer" to colorScheme.primaryContainer.toCssValue(),
                "onPrimaryContainer" to colorScheme.onPrimaryContainer.toCssValue(),
                "inversePrimary" to colorScheme.inversePrimary.toCssValue(),
                "secondary" to colorScheme.secondary.toCssValue(),
                "onSecondary" to colorScheme.onSecondary.toCssValue(),
                "secondaryContainer" to colorScheme.secondaryContainer.toCssValue(),
                "onSecondaryContainer" to colorScheme.onSecondaryContainer.toCssValue(),
                "tertiary" to colorScheme.tertiary.toCssValue(),
                "onTertiary" to colorScheme.onTertiary.toCssValue(),
                "tertiaryContainer" to colorScheme.tertiaryContainer.toCssValue(),
                "onTertiaryContainer" to colorScheme.onTertiaryContainer.toCssValue(),
                "background" to colorScheme.background.toCssValue(),
                "onBackground" to colorScheme.onBackground.toCssValue(),
                "surface" to colorScheme.surface.toCssValue(),
                "tonalSurface" to colorScheme.surfaceColorAtElevation(1.dp).toCssValue(),
                "onSurface" to colorScheme.onSurface.toCssValue(),
                "surfaceVariant" to colorScheme.surfaceVariant.toCssValue(),
                "onSurfaceVariant" to colorScheme.onSurfaceVariant.toCssValue(),
                "surfaceTint" to colorScheme.surfaceTint.toCssValue(),
                "inverseSurface" to colorScheme.inverseSurface.toCssValue(),
                "inverseOnSurface" to colorScheme.inverseOnSurface.toCssValue(),
                "error" to colorScheme.error.toCssValue(),
                "onError" to colorScheme.onError.toCssValue(),
                "errorContainer" to colorScheme.errorContainer.toCssValue(),
                "onErrorContainer" to colorScheme.onErrorContainer.toCssValue(),
                "outline" to colorScheme.outline.toCssValue(),
                "outlineVariant" to colorScheme.outlineVariant.toCssValue(),
                "scrim" to colorScheme.scrim.toCssValue(),
                "surfaceBright" to colorScheme.surfaceBright.toCssValue(),
                "surfaceDim" to colorScheme.surfaceDim.toCssValue(),
                "surfaceContainer" to colorScheme.surfaceContainer.toCssValue(),
                "surfaceContainerHigh" to colorScheme.surfaceContainerHigh.toCssValue(),
                "surfaceContainerHighest" to colorScheme.surfaceContainerHighest.toCssValue(),
                "surfaceContainerLow" to colorScheme.surfaceContainerLow.toCssValue(),
                "surfaceContainerLowest" to colorScheme.surfaceContainerLowest.toCssValue(),
                "filledTonalButtonContentColor" to colorScheme.onPrimaryContainer.toCssValue(),
                "filledTonalButtonContainerColor" to colorScheme.secondaryContainer.toCssValue(),
                "filledTonalButtonDisabledContentColor" to colorScheme.onSurfaceVariant.toCssValue(),
                "filledTonalButtonDisabledContainerColor" to colorScheme.surfaceVariant.toCssValue(),
                "filledCardContentColor" to colorScheme.onPrimaryContainer.toCssValue(),
                "filledCardContainerColor" to colorScheme.primaryContainer.toCssValue(),
                "filledCardDisabledContentColor" to colorScheme.onSurfaceVariant.toCssValue(),
                "filledCardDisabledContainerColor" to colorScheme.surfaceVariant.toCssValue()
            )

            colorsCss.set(monetColors.toCssVars())
        }
    }

    private fun Map<String, String>.toCssVars(): String {
        return buildString {
            append(":root {\n")
            for ((k, v) in this@toCssVars) {
                append("  --$k: $v;\n")
            }
            append("}\n")
        }
    }

    private fun Color.toCssValue(): String {
        fun Float.toHex(): String {
            return (this * 255).toInt().coerceIn(0, 255).toString(16).padStart(2, '0')
        }
        return if (alpha == 1f) {
            "#${red.toHex()}${green.toHex()}${blue.toHex()}"
        } else {
            "#${red.toHex()}${green.toHex()}${blue.toHex()}${alpha.toHex()}"
        }
    }
}
