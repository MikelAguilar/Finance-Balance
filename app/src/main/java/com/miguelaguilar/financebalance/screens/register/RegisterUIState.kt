package com.miguelaguilar.financebalance.screens.register

data class RegisterUIState(
    val name : String = "",
    val lastName : String = "",
    val email : String = "",
    val password : String = "",
    val confirmPassword : String = "",
    
    val success : Boolean = false,
    val error : String = "",
    val isLoading : Boolean = false,
    val isButtonEnabled : Boolean = false
)
