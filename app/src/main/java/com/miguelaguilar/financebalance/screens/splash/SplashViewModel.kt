package com.miguelaguilar.financebalance.screens.splash

import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.miguelaguilar.financebalance.data.network.api.APIService
import com.miguelaguilar.financebalance.data.security.TokenVault
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val tokenVault: TokenVault,
    private val apiService: APIService
) : ViewModel() {

    private val _uiState = MutableStateFlow<SplashUiState>(SplashUiState.Loading)
    val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    private var started = false

    fun start(activity: FragmentActivity) {
        if (started) return
        started = true
        viewModelScope.launch {
            _uiState.value = when {
                !tokenVault.hasSavedSession() -> SplashUiState.NoSession
                !tokenVault.unlock(activity) -> SplashUiState.LoginRequired
                else -> checkSession()
            }
        }
    }

    // Un 401 aquí significa que el refresh también falló: la sesión ya no sirve.
    private suspend fun checkSession(): SplashUiState = try {
        if (apiService.me().code() == 401) {
            tokenVault.clear()
            SplashUiState.LoginRequired
        } else {
            SplashUiState.Authorized
        }
    } catch (e: IOException) {
        // Sin red se entra igual: la app es offline-first.
        SplashUiState.Authorized
    }
}
