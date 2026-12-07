package me.weishu.kernelsu.ui

import androidx.compose.runtime.staticCompositionLocalOf

enum class UiMode(val value: String) {
    Coui("coui"),
    Material("material");

    companion object {
        fun fromValue(value: String): UiMode = when (value) {
            Material.value -> Material
            else -> Coui
        }

        val DEFAULT_VALUE = Coui.value
    }
}

val LocalUiMode = staticCompositionLocalOf { UiMode.Coui }
