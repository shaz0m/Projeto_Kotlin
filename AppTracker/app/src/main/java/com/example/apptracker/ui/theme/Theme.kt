package com.example.apptracker.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val EsquemaClaroDefault = lightColorScheme()
private val EsqueraEscuroDefault = darkColorScheme()

@Composable
fun AppTrackerTheme(
    temaEscuro: Boolean = isSystemInDarkTheme(),
    corDinamica: Boolean = true,
    content: @Composable () -> Unit
) {
    val esquemaCores = when {
        corDinamica && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (temaEscuro) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        temaEscuro -> EsqueraEscuroDefault
        else -> EsquemaClaroDefault
    }

    MaterialTheme(
        colorScheme = esquemaCores,
        content = content
    )
}
