package com.miguelaguilar.financebalance.components

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.miguelaguilar.financebalance.R

@Composable
fun FinanceHeader(onFinish : () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            modifier = Modifier
                .padding(start = 16.dp
                )
                .size(80.dp),
            painter = painterResource(R.drawable.ic_name), contentDescription = "Finance Balance")
        Spacer(modifier = Modifier.size(6.dp))
        
        FinanceTextTitle(text = stringResource(R.string.app_name_large))
        Spacer(modifier = Modifier.weight(1f))
        
        FinanceTextClickable(
            modifier = Modifier
                .padding(end = 16.dp),
            text = stringResource(R.string.onboarding_skip),
        ) { onFinish() }
        
    }
    
}

@Preview(showBackground = true, uiMode = UI_MODE_NIGHT_NO)
@Composable
fun ShowFinanceHeader(modifier: Modifier = Modifier) {
    MaterialTheme(){
        FinanceHeader(){}
    }
    
}