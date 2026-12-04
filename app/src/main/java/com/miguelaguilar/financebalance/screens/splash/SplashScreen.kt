package com.miguelaguilar.financebalance.screens.splash

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.miguelaguilar.financebalance.R
import kotlin.arrayOf

@Composable
fun SplashScreen() {

    val splashStopsLight = arrayOf(
        0f to Color(0xFFFFFFFF),
        0.55f to Color(0xFFF0FDF8),
        1f to Color(0xFFC7F5E2)
    )

    val splashStopsDark = arrayOf(
        0f to Color(0xFF0F1B3D),
        0.55f to Color(0xFF0E4D5C),
        1f to Color(0xFF10B981)
    )
    
    val darkTheme : Boolean = isSystemInDarkTheme()
    val stops = if (darkTheme) splashStopsDark else splashStopsLight

    Box(
        modifier = Modifier
            .fillMaxSize()
            .drawBehind {
            drawRect(
                brush = Brush.linearGradient(
                    colorStops = stops,
                    start = Offset(0f, size.height), // abajo a la izquierda
                    end = Offset(size.width, 0f)     // arriba a la derecha
                )
            )
        },
        contentAlignment = Alignment.Center,
        content = {
            Image(
                modifier = Modifier.size(400.dp, ),
                painter = painterResource(if(darkTheme) R.drawable.ic_light_name else R.drawable.ic_dark_name ), contentDescription = "Finance Balance")
        }
    )
}

@Preview(showBackground = true, showSystemUi = true, uiMode = UI_MODE_NIGHT_NO)
@Composable
fun ShowSplashScreen(modifier: Modifier = Modifier) {
    SplashScreen()
    
}