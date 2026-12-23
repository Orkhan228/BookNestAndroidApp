package com.example.booknest.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.booknest.ui.ButtonUiModel

@Composable
fun BookNestStateContent(
    @DrawableRes iconRes: Int,
    titleText: String,
    descriptionText: String,
    modifier: Modifier = Modifier,
    iconShape: Shape = CircleShape,
    primaryBtn: ButtonUiModel? = null,
    secondaryBtn: ButtonUiModel? = null,
    btnTextStyle: TextStyle = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium)
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {

        Spacer(Modifier.weight(1f))

        Box(
            modifier = Modifier
                .size(100.dp)
                .background(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = iconShape
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(40.dp)
            )
        }

        Spacer(Modifier.height(18.dp))

        Text(
            text = titleText,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(18.dp))

        Text(
            text = descriptionText,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        primaryBtn?.let { btnInf ->
            Spacer(Modifier.height(18.dp))

            Button(
                onClick = btnInf.clickHandler,
                contentPadding = PaddingValues(horizontal = 22.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                ButtonContent(
                    btnInf = btnInf,
                    btnTextStyle = btnTextStyle
                )
            }

        }

        secondaryBtn?.let { btnInf ->
            Spacer(Modifier.height(18.dp))

            Button(
                onClick = btnInf.clickHandler,
                contentPadding = PaddingValues(horizontal = 22.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = MaterialTheme.colorScheme.primary
                )
            ) {
                ButtonContent(
                    btnInf = btnInf,
                    btnTextStyle = btnTextStyle
                )
            }

        }

        Spacer(Modifier.weight(2f))
    }

}

@Composable
private fun ButtonContent(
    btnInf: ButtonUiModel,
    btnTextStyle: TextStyle? = null
) {

    btnInf.iconRes?.let {
        Icon(
            painter = painterResource(it),
            contentDescription = null,
            modifier = Modifier.size(14.dp)
        )

        Spacer(Modifier.width(6.dp))
    }

    Text(
        text = btnInf.text,
        style = btnTextStyle ?: MaterialTheme.typography.bodyMedium
    )

}