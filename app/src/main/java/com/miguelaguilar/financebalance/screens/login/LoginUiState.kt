package com.miguelaguilar.financebalance.screens.login

data class LoginUiState(
    val email : String = "",
    val password : String = "",
    val isLoading : Boolean = false,
    val isLoginButtonEnabled : Boolean = false,
    val errorMessage : String = "",
    val isLoggedInSuccessfully : Boolean = false
)
