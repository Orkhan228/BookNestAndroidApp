package com.example.booknest.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldLabelPosition
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun BookNestTextField(
    state: TextFieldState,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    lineLimits: TextFieldLineLimits = TextFieldLineLimits.SingleLine,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    inputTransformation: InputTransformation? = null,
    textStyle: TextStyle = MaterialTheme.typography.labelMedium.copy(
        fontWeight = FontWeight.Normal
    ),
    shape: Shape = RoundedCornerShape(8.dp),
    errorMessage: String? = null
) {

    OutlinedTextField(
        state = state,
        label = {
            Text(
                text = label
            )
        },
        placeholder = placeholder?.let { text ->
            {
                Text(
                    text = text
                )
            }
        },
        labelPosition = TextFieldLabelPosition.Attached(
            alwaysMinimize = true
        ),
        lineLimits = lineLimits,
        keyboardOptions = keyboardOptions,
        inputTransformation = inputTransformation,
        shape = shape,
        modifier = modifier,
        textStyle = textStyle,
        isError = errorMessage != null,
        supportingText = errorMessage?.let { text ->
            {
                Text(
                    text = text
                )
            }
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant,
            focusedLabelColor = MaterialTheme.colorScheme.primary,
            unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    )

}