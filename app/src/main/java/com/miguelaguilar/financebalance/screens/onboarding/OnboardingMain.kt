package com.miguelaguilar.financebalance.screens.onboarding

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.miguelaguilar.financebalance.R
import com.miguelaguilar.financebalance.components.FinanceHeader
import com.miguelaguilar.financebalance.ui.theme.FinanceBalanceTheme
import kotlinx.coroutines.launch

// Contenedor del onboarding: recibe cualquier número de pantallas.
@Composable
fun OnboardingMain(pages: List<@Composable () -> Unit>, onFinish: () -> Unit) {
    // El pager guarda la pantalla actual y ya incluye el gesto de deslizar.
    val pagerState = rememberPagerState { pages.size }
    // Para lanzar la animación de cambio de pantalla desde el botón.
    val scope = rememberCoroutineScope()

    // Column y no Scaffold: MainActivity ya aplica los insets del sistema.
    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        FinanceHeader(onFinish)

        HorizontalPager(state = pagerState, modifier = Modifier.weight(1f)) { page ->
            pages[page]()
        }

        OnboardingIndicator(total = pages.size, selected = pagerState.currentPage)

        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // "Atrás" solo desde la segunda pantalla; anima a la anterior.
            if (pagerState.currentPage > 0) {
                TextButton(onClick = {
                    scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) }
                }) {
                    Text(stringResource(R.string.onboarding_button_back))
                }
            }
            // Empuja "Siguiente" a la derecha aunque "Atrás" no se muestre.
            Spacer(modifier = Modifier.weight(1f))

            Button(
                modifier = Modifier.height(48.dp),
                onClick = {
                    // En la última pantalla termina; si no, anima a la siguiente.
                    if (pagerState.currentPage == pages.lastIndex) onFinish()
                    else scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                }
            ) {
                Text(stringResource(R.string.onbarding_button_next))
            }
        }
    }
}

// Un indicador por pantalla: el seleccionado es una barra redondeada y los demás, puntos.
@Composable
private fun OnboardingIndicator(total: Int, selected: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
    ) {
        repeat(total) { index ->
            val isSelected = index == selected
            // Anima el ancho al cambiar de pantalla.
            val width by animateDpAsState(if (isSelected) 24.dp else 8.dp, label = "indicatorWidth")
            Box(
                modifier = Modifier
                    .size(width = width, height = 8.dp)
                    .clip(CircleShape)
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.outlineVariant
                    )
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun OnboardingMainPreview() {
    FinanceBalanceTheme {
        OnboardingMain(pages = listOf({ OnboardingOne() }, { OnboardingOne() }, { OnboardingOne() })) {}
    }
}
