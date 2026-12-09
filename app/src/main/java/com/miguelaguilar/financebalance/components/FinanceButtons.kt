package com.miguelaguilar.financebalance.components

import android.R.attr.onClick
import android.R.attr.text
import android.content.res.Configuration.UI_MODE_NIGHT_NO
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.miguelaguilar.financebalance.ui.theme.FinanceBalanceTheme

@Composable
fun FinanceGeneralButton(modifier: Modifier = Modifier, enabled : Boolean, text : String, color : ButtonColors?, onClick : () -> Unit) {
    Button(
        modifier = modifier,
        onClick = { onClick() },
        shape = RoundedCornerShape(10.dp),
        colors = color?.copy(
           contentColor = color.contentColor,
            containerColor = color.containerColor
        ) ?: ButtonDefaults.buttonColors(
            contentColor = MaterialTheme.colorScheme.onPrimary,
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Text(text = text)
    }
}

@Composable
fun FinanceTranslucentButton(modifier: Modifier = Modifier, enabled : Boolean, text : String, color : ButtonColors?, onClick : () -> Unit) {
    Button(
        modifier = modifier,
        onClick = { onClick() },
        shape = RoundedCornerShape(10.dp),
        colors = color?.copy(
            contentColor = color.contentColor,
            containerColor = color.containerColor
        ) ?: ButtonDefaults.buttonColors(
            contentColor = MaterialTheme.colorScheme.primary,
            containerColor = Color.Transparent
        )
    ) {
        Text(text = text)
    }
}

@Preview(showBackground = true, uiMode = UI_MODE_NIGHT_NO)
@Composable
fun ShowButtons(modifier: Modifier = Modifier) {
    FinanceBalanceTheme{
        FinanceTranslucentButton(enabled = true, text = "Iniciar sesión", color = null) { }
    }    
}