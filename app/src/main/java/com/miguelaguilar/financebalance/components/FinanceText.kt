package com.miguelaguilar.financebalance.components

import android.R.attr.onClick
import android.R.attr.text
import androidx.compose.foundation.clickable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.miguelaguilar.financebalance.R
import com.miguelaguilar.financebalance.ui.theme.FinanceBalanceTheme
import org.w3c.dom.Text

@Composable
fun FinanceTextTitle(
    modifier : Modifier = Modifier,
    text: String,
) {
    Text(
        modifier = modifier,
        text = text,
        style = MaterialTheme.typography.labelLarge,

        )
}

@Composable
fun FinanceTextGeneralTitle(modifier: Modifier = Modifier,
                            text : String) {
    Text(
        modifier = modifier,
        text = text,
        style = MaterialTheme.typography.titleLargeEmphasized,

        )
}

@Composable
fun FinanceTextDescription(modifier: Modifier = Modifier, text : String, style: TextStyle = MaterialTheme.typography.bodyLarge, align : TextAlign = TextAlign.Start) {
    Text(
        modifier = modifier,
        text = text,
        style = style,
        textAlign = align
        )
    
}

@Composable
fun FinanceTextClickable(
    modifier : Modifier = Modifier,
    text: String,
    color: Color = MaterialTheme.colorScheme.primary,
    onClick: () -> Unit
) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = color,
        modifier = modifier
            .clickable{ onClick() },
        
    )

}

@Preview(showBackground = true)
@Composable
fun ShowFinanceTextTitle(modifier: Modifier = Modifier) {
    FinanceBalanceTheme{
        FinanceTextClickable(text = stringResource(R.string.app_name)) {}
    }
}