package com.miguelaguilar.financebalance.components

import android.R.attr.contentDescription
import android.content.res.Configuration.UI_MODE_NIGHT_NO
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.miguelaguilar.financebalance.ui.theme.FinanceBalanceTheme

@Composable
fun FinanceCircleGreenImage(modifier: Modifier = Modifier, image : Painter, size : Dp) {
    Row(
        modifier = Modifier
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer)
            .size(size),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(
            modifier = Modifier
                .size(size.div(2)),
            painter = image,
            tint = MaterialTheme.colorScheme.onPrimaryContainer,
            contentDescription = "Icon"
        )
    }
}

@Preview(showBackground = true, uiMode = UI_MODE_NIGHT_YES)
@Composable
fun ShowImage(modifier: Modifier = Modifier) {
    FinanceBalanceTheme{
        FinanceCircleGreenImage(image = painterResource(com.miguelaguilar.financebalance.R.drawable.ic_receipt), size = 50.dp)
    }
    
}