package com.miguelaguilar.financebalance.screens.login

import android.R.attr.contentDescription
import android.R.attr.text
import android.content.res.Configuration.UI_MODE_NIGHT_NO
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.miguelaguilar.financebalance.R
import com.miguelaguilar.financebalance.components.FinanceGeneralButton
import com.miguelaguilar.financebalance.components.FinanceGeneralLoadingButton
import com.miguelaguilar.financebalance.components.FinancePasswordTextField
import com.miguelaguilar.financebalance.components.FinanceTextDescription
import com.miguelaguilar.financebalance.components.FinanceTextField
import com.miguelaguilar.financebalance.components.FinanceTextGeneralTitle
import com.miguelaguilar.financebalance.components.FinanceTextTitle
import com.miguelaguilar.financebalance.components.FinanceTranslucentButton
import com.miguelaguilar.financebalance.ui.theme.FinanceBalanceTheme

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier, 
    loginViewModel : LoginViewModel = hiltViewModel(),
    onRegisterClicked: () -> Unit) {
    
    val uiState by loginViewModel.state.collectAsStateWithLifecycle()
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),

        ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FinanceTextGeneralTitle(
                text = stringResource(R.string.login_screen_header)
            )
        }

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                modifier = Modifier.size(200.dp),
                painter = painterResource(R.drawable.ic_name),
                contentDescription = "Logo"
            )
            Spacer(modifier = Modifier.height(16.dp))

            FinanceTextTitle(
                text = stringResource(R.string.login_screen_title)
            )
            Spacer(modifier = Modifier.height(26.dp))

            FinanceTextField(
                modifier = Modifier.fillMaxWidth(),
                text = uiState.email,
                isEnabled = !uiState.isLoading,
                placeholder = stringResource(R.string.login_screen_email)
            ) { loginViewModel.onEmailChange(it)}
            Spacer(modifier = Modifier.height(10.dp))

            FinancePasswordTextField(
                modifier = Modifier.fillMaxWidth(),
                state = rememberTextFieldState(),
                isEnabled = !uiState.isLoading,
                placeholder = stringResource(R.string.login_screen_password),
                onTextChanged = { password ->
                    loginViewModel.onPasswordChange(password)
                }
            )
            Spacer(modifier = Modifier.height(20.dp))

            FinanceGeneralLoadingButton(
                modifier = Modifier.fillMaxWidth(),
                enabled = uiState.isLoginButtonEnabled && !uiState.isLoading,
                isLoading = uiState.isLoading,
                text = stringResource(R.string.login_screen_login_button),
                color = null,
            ) {
                loginViewModel.doLogin()
            }
            Spacer(modifier = Modifier.height(40.dp))

            FinanceTranslucentButton(
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.isLoading,
                text = stringResource(R.string.login_screen_register_button),
                color = null
            ) { onRegisterClicked() }
        }
    }

}

@Preview(showBackground = true, uiMode = UI_MODE_NIGHT_NO)
@Composable
fun ShowLoginScreen(modifier: Modifier = Modifier) {
    FinanceBalanceTheme {
        LoginScreen() {}
    }

}