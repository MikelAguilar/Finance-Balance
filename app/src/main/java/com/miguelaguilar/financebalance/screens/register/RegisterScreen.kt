package com.miguelaguilar.financebalance.screens.register

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.miguelaguilar.financebalance.R
import com.miguelaguilar.financebalance.components.FinanceGeneralLoadingButton
import com.miguelaguilar.financebalance.components.FinancePasswordTextField
import com.miguelaguilar.financebalance.components.FinanceTextDescription
import com.miguelaguilar.financebalance.components.FinanceTextField
import com.miguelaguilar.financebalance.components.FinanceTextGeneralTitle
import com.miguelaguilar.financebalance.components.FinanceTranslucentButton
import com.miguelaguilar.financebalance.ui.theme.FinanceBalanceTheme
import com.miguelaguilar.financebalance.utils.setNoEmojisNoNumbersNoSpecialCharFilter

@Composable
fun RegisterScreen(modifier: Modifier = Modifier,
                   regVM : RegisterViewModel = hiltViewModel(),
                   onLoginClicked : () -> Unit,
                   onRegister : () -> Unit) {

    val state by regVM.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    
    Column(
        modifier = modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.Start
    ) {
        Row(modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FinanceTextGeneralTitle(
                text = stringResource(R.string.register_screen_header)
            )
        }
        
        Column(modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {

            FinanceTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                text = state.name,
                placeholder = stringResource(R.string.register_screen_name),
                isEnabled = !state.isLoading,
                inputTransformation = { it.setNoEmojisNoNumbersNoSpecialCharFilter() }
            ) { regVM.onNameChanged(it) }
            Spacer(modifier = Modifier.height(20.dp))
            
            FinanceTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                text = state.lastName,
                placeholder = stringResource(R.string.register_screen_last_name),
                isEnabled = !state.isLoading,
                inputTransformation = { it.setNoEmojisNoNumbersNoSpecialCharFilter() }
            ) { regVM.onLastNameChanged(it) }
            Spacer(modifier = Modifier.height(20.dp))
            
            FinanceTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                text = state.email,
                inputTransformation = {it.setNoEmojisNoNumbersNoSpecialCharFilter() },
                placeholder = stringResource(R.string.register_screen_email),
                isEnabled = !state.isLoading
            ) { regVM.onEmailChanged(it) }
            Spacer(modifier = Modifier.height(20.dp))

            FinancePasswordTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                state = rememberTextFieldState(),
                placeholder = stringResource(R.string.register_screen_password),
                isEnabled = !state.isLoading
            ) { regVM.onPasswordChanged(it) }
            Spacer(modifier = Modifier.height(20.dp))
            
            FinancePasswordTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                state = rememberTextFieldState(),
                placeholder = stringResource(R.string.register_screen_confirm_password),
                isEnabled = !state.isLoading
            ) { regVM.onConfirmPasswordChanged(it)}
            Spacer(modifier = Modifier.height(20.dp))

            FinanceTextDescription(
                modifier = Modifier.padding(top = 14.dp),
                style = MaterialTheme.typography.bodySmall,
                text = stringResource(R.string.register_screen_password_length)
            )
            Spacer(modifier = Modifier.height(20.dp))

            FinanceGeneralLoadingButton(
                modifier = Modifier
                    .fillMaxWidth(),
                enabled = state.isButtonEnabled,
                isLoading = state.isLoading,
                text = stringResource(R.string.register_screen_register_button),
                color = null
            ){ regVM.onRegisterButtonClicked(context = context)}
            Spacer(modifier = Modifier.height(20.dp))

            FinanceTranslucentButton(
                modifier = Modifier
                    .fillMaxWidth(),
                enabled = true,
                text = stringResource(R.string.register_screen_login_button),
                color = null
            ) { onLoginClicked() }
        }
    }
}

@Preview(showBackground = true, uiMode = UI_MODE_NIGHT_NO)
@Composable
fun ShowRegisterScreen(modifier: Modifier = Modifier) {
    FinanceBalanceTheme{
        Scaffold(){
            RegisterScreen(modifier = Modifier.padding(it), onLoginClicked = {}, onRegister = {})
        }
    }
    
}