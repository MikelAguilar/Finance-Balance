package com.miguelaguilar.financebalance.screens.splash

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.fragment.app.FragmentActivity
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import kotlinx.coroutines.delay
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

// onAuthorized y onLoginRequired los conecta Luis en NavigationWrapper.
@Composable
fun SplashScreen(
    onNext: () -> Unit,
    onAuthorized: () -> Unit = {},
    onLoginRequired: () -> Unit = {},
    viewModel: SplashViewModel = hiltViewModel()
) {
    val activity = LocalActivity.current as FragmentActivity
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        delay(3_000L)
        viewModel.start(activity)
    }
    LaunchedEffect(uiState) {
        when (uiState) {
            SplashUiState.Loading -> Unit
            SplashUiState.NoSession -> onNext()
            SplashUiState.Authorized -> onAuthorized()
            SplashUiState.LoginRequired -> onLoginRequired()
        }
    }

    SplashContent()
}

@Composable
private fun SplashContent() {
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
                painter = painterResource( R.drawable.ic_name), contentDescription = "Finance Balance")
        }
    )
}

@Preview(showBackground = true, showSystemUi = true, uiMode = UI_MODE_NIGHT_YES)
@Composable
fun ShowSplashScreen(modifier: Modifier = Modifier) {
    SplashContent()
}