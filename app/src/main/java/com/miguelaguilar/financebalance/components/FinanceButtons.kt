package com.miguelaguilar.financebalance.components

import android.R.attr.maxWidth
import android.content.res.Configuration.UI_MODE_NIGHT_NO
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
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
fun FinanceGeneralLoadingButton(
    modifier: Modifier = Modifier,
    enabled: Boolean,
    isLoading: Boolean = false,
    text: String,
    color: ButtonColors?,
    onClick: () -> Unit
) {
    BoxWithConstraints(modifier = modifier, contentAlignment = Alignment.Center) {
        val height = ButtonDefaults.MinHeight          // 40.dp, igual que hoy
        val width by animateDpAsState(
            targetValue = if (isLoading) height else maxWidth,
            animationSpec = tween(300),
            label = "buttonWidth"
        )
        val corner by animateDpAsState(
            targetValue = if (isLoading) height / 2 else 10.dp,
            animationSpec = tween(300),
            label = "buttonCorner"
        )

        Button(
            modifier = Modifier.width(width).height(height),
            enabled = enabled,
            onClick = { if (!isLoading) onClick() },
            shape = RoundedCornerShape(corner),
            contentPadding = PaddingValues(0.dp),
            colors = color?.copy(
                contentColor = color.contentColor,
                containerColor = color.containerColor
            ) ?: ButtonDefaults.buttonColors(
                contentColor = MaterialTheme.colorScheme.onPrimary,
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            AnimatedContent(
                targetState = isLoading,
                transitionSpec = { fadeIn(tween(150, delayMillis = 100)) togetherWith fadeOut(tween(100)) },
                label = "buttonContent"
            ) { loading ->
                if (loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                        color = LocalContentColor.current
                    )
                } else {
                    Text(text = text, maxLines = 1, softWrap = false)
                }
            }
        }
    }
}

@Composable
fun FinanceTranslucentButton(modifier: Modifier = Modifier, enabled : Boolean, text : String, color : ButtonColors?, onClick : () -> Unit) {
    Button(
        modifier = modifier,
        onClick = { onClick() },
        enabled = enabled,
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
        FinanceGeneralLoadingButton(isLoading = true, enabled = true, text = "Iniciar sesión", color = null) { }
    }    
}