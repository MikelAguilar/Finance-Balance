package com.miguelaguilar.financebalance.screens.register

import android.content.Context
import androidx.lifecycle.ViewModel
import com.miguelaguilar.financebalance.R
import com.miguelaguilar.financebalance.data.models.register.RegisterRequestModel
import com.miguelaguilar.financebalance.domain.usecase.RegisterUseCase
import com.miguelaguilar.financebalance.utils.isValidEmail
import com.miguelaguilar.financebalance.utils.isValidPassword
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val regUseCase: RegisterUseCase
) : ViewModel(){
    private val _uiState = MutableStateFlow(RegisterUIState())
    val state: StateFlow<RegisterUIState> = _uiState

    fun onNameChanged(name: String) {
        _uiState.update { it.copy(name = name) }
        validateForm()
    }
    
    fun onLastNameChanged(lastName : String){
        _uiState.update { it.copy(lastName = lastName) }
        validateForm()
    } 

    fun onEmailChanged(email: String) {
        _uiState.update { it.copy(email = email) }
        validateForm()
    }

    fun onPasswordChanged(pass: String) {
        _uiState.update { it.copy(password = pass) }
        validateForm()
    }

    fun onConfirmPasswordChanged(pass: String) {
        _uiState.update { it.copy(confirmPassword = pass) }
        validateForm()
    }
    
    fun onRegisterButtonClicked(context : Context){
        if(_uiState.value.password != _uiState.value.confirmPassword) _uiState.update { it.copy(error = context.getString(R.string.register_screen_password_mismatch_error)) }
        val request = RegisterRequestModel(
            firstName = _uiState.value.name,
            lastName = _uiState.value.lastName,
            email = _uiState.value.email,
            password = _uiState.value.password
            
        )
        
    }

    private fun validateForm() {
        val valor = _uiState.value
        val enabled = valor.name.isNotEmpty() &&
                valor.lastName.isNotEmpty() &&
                isValidEmail(valor.email) &&
                isValidPassword(valor.password) &&
                valor.password == valor.confirmPassword
        _uiState.update { it.copy(isButtonEnabled = enabled) }
    }
}