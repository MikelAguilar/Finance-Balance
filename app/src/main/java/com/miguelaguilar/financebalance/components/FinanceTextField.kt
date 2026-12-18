package com.miguelaguilar.financebalance.components

import android.R.attr.singleLine
import android.content.res.Configuration.UI_MODE_NIGHT_NO
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.miguelaguilar.financebalance.R
import com.miguelaguilar.financebalance.ui.theme.FinanceBalanceTheme
import com.miguelaguilar.financebalance.utils.filterNoEmojis
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.collectLatest

@Composable
fun FinanceTextField(
    modifier: Modifier = Modifier,
    text: String,
    placeholder: String,
    isEnabled: Boolean = true,
    inputTransformation: (String) -> String = { it },
    onTextChanged: (String) -> Unit
) {
    OutlinedTextField(
        value = text,
        onValueChange = { onTextChanged(inputTransformation(it)) },
        placeholder = { Text(text = placeholder) },
        modifier = modifier
            .fillMaxWidth(),
        singleLine = true,
        maxLines = 1,
        enabled = isEnabled,
        shape = RoundedCornerShape(CornerSize(10.dp)),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant,
            errorBorderColor = MaterialTheme.colorScheme.error,
        )

    )
}

@Composable
fun FinancePasswordTextField(modifier: Modifier = Modifier, state: TextFieldState, placeholder: String, isEnabled : Boolean = true, onTextChanged: (String) -> Unit) {
    var passwordHidden: Boolean by rememberSaveable() { mutableStateOf(true) }
    LaunchedEffect(state) {
        snapshotFlow { state.text.toString() }.collectLatest(onTextChanged)
    }
    OutlinedSecureTextField(
        modifier = modifier,
        state = state,
        enabled = isEnabled,
        placeholder = { Text(text = placeholder) },
        trailingIcon = {
            Icon(
                painter = painterResource(if (passwordHidden) R.drawable.ic_password_visible else R.drawable.ic_password_not_visible),
                contentDescription = if (passwordHidden) "Ocultar contraseña" else "Mostrar contraseña",
                modifier = Modifier.clickable {
                    passwordHidden = !passwordHidden
                }
            )
        },
        textObfuscationMode = if (passwordHidden) TextObfuscationMode.RevealLastTyped else TextObfuscationMode.Visible,
        inputTransformation = InputTransformation {
            filterNoEmojis()
            for (index in length - 1 downTo 0) if (charAt(index) == '\n' || charAt(index) == '\r') replace(
                index,
                index + 1,
                ""
            )
        },
        shape = RoundedCornerShape(CornerSize(10.dp)),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant,
            errorBorderColor = MaterialTheme.colorScheme.error,
        )
    )
}

@Preview(showBackground = true, uiMode = UI_MODE_NIGHT_NO)
@Composable
fun ShowTextField(modifier: Modifier = Modifier) {
    FinanceBalanceTheme {
        FinancePasswordTextField(
            modifier = Modifier,
            state = rememberTextFieldState(),
            placeholder = "Correo",
            onTextChanged = {}
        )
    }

}