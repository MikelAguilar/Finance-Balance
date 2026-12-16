package com.miguelaguilar.financebalance.screens.login

import android.os.SystemClock
import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.miguelaguilar.financebalance.data.models.login.LoginRequestModel
import com.miguelaguilar.financebalance.domain.error_manage.DomainResult
import com.miguelaguilar.financebalance.domain.usecase.LoginUseCase
import com.miguelaguilar.financebalance.utils.DEVICE_ID
import com.miguelaguilar.financebalance.utils.DEVICE_NAME
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val useCase : LoginUseCase
) : ViewModel(){
    private val _uiState = MutableStateFlow(LoginUiState())
    val state : StateFlow<LoginUiState> = _uiState
    
    fun onEmailChange(email : String){
        _uiState.update { it.copy(email = email) }
        verifyLogin()
    }
    
    fun onPasswordChange(pass : String){
        _uiState.update { it.copy(password = pass) }
        verifyLogin()
    }
    
    fun doLogin(){
        if (_uiState.value.isLoading) return

        viewModelScope.launch {
            val loadingStartedAt = SystemClock.elapsedRealtime()
            _uiState.update { it.copy(isLoading = true) }
            try {
                val request = LoginRequestModel(
                    email = _uiState.value.email,
                    password = _uiState.value.password,
                    device_id = DEVICE_ID,
                    device_name = DEVICE_NAME
                )
                when (val response = useCase.invoke(request)) {
                    is DomainResult.Failure -> {
                        _uiState.update {
                            it.copy(errorMessage = response.message ?: "Error desconocido")
                        }
                    }
                    is DomainResult.Success<*> -> {
                        _uiState.update { it.copy(isLoginButtonEnabled = true) }
                    }
                }
            } finally {
                val elapsed = SystemClock.elapsedRealtime() - loadingStartedAt
                val remaining = MINIMUM_LOADING_DURATION_MS - elapsed
                if (remaining > 0) delay(remaining)
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }
    
    private fun verifyLogin(){
        val enableLogin : Boolean = isValidEmail(_uiState.value.email) && isValidPassword(_uiState.value.password)
        _uiState.update { it.copy(isLoginButtonEnabled =  enableLogin) }
    }
    
    private fun isValidEmail(email : String) : Boolean = Patterns.EMAIL_ADDRESS.matcher(email).matches()
    private fun isValidPassword(pass : String) : Boolean = pass.length >= 8

    private companion object {
        const val MINIMUM_LOADING_DURATION_MS = 3_000L
    }
}