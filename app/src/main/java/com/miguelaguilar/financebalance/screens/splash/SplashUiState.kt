package com.miguelaguilar.financebalance.screens.splash

sealed interface SplashUiState {
    data object Loading : SplashUiState
    data object NoSession : SplashUiState
    data object Authorized : SplashUiState
    data object LoginRequired : SplashUiState
}
