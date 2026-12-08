package com.miguelaguilar.financebalance.screens.onboarding

import android.R.attr.text
import android.content.res.Configuration.UI_MODE_NIGHT_NO
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.miguelaguilar.financebalance.R
import com.miguelaguilar.financebalance.components.FinanceCircleGreenImage
import com.miguelaguilar.financebalance.components.FinanceTextDescription
import com.miguelaguilar.financebalance.components.FinanceTextGeneralTitle
import com.miguelaguilar.financebalance.components.FinanceTextTitle
import com.miguelaguilar.financebalance.ui.theme.FinanceBalanceTheme

@Composable
fun OnboardingThree() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        FinanceCircleGreenImage(
            image = painterResource(R.drawable.ic_lock),
            size = 150.dp
        )
        Spacer(modifier = Modifier.size(30.dp))
        FinanceTextGeneralTitle(
            modifier = Modifier.padding(horizontal = 16.dp),
            text = stringResource(R.string.onboarding_three_title),
        )
        Spacer(modifier = Modifier.height(30.dp))
        FinanceTextDescription(
            modifier = Modifier.padding(horizontal = 16.dp)
                .align(Alignment.CenterHorizontally),
            text = stringResource(R.string.onboarding_three_description),
            align = TextAlign.Center
        )
    }
}

@Preview(showBackground = true, uiMode = UI_MODE_NIGHT_NO, showSystemUi = true)
@Composable
fun ShowOnboardingThree(modifier: Modifier = Modifier) {
    FinanceBalanceTheme {
        OnboardingThree()
    }
}
