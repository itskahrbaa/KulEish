package com.hiredcamp.kuleish.ui.componentes

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hiredcamp.kuleish.R


sealed interface ButtonStyle {
    data object Default : ButtonStyle
    data object Secondary : ButtonStyle
}

@Composable
fun DefaultButton(
    content: @Composable () -> Unit = {},
    buttonStyle: ButtonStyle = ButtonStyle.Default,
    icon: (@Composable () -> Unit)? = null,
    iconAtEnd: Boolean = true,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    Button(
        modifier = Modifier
            .height(48.dp)
            .fillMaxWidth(),
        colors = when (buttonStyle) {
            ButtonStyle.Default -> ButtonDefaults.buttonColors()
            ButtonStyle.Secondary -> ButtonDefaults.buttonColors(
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        },
        enabled = enabled,
        onClick = onClick,
    ) {

        if (!iconAtEnd && icon != null) {
            icon()
            Spacer(Modifier.width(8.dp))
        }

        content()

        if (iconAtEnd && icon != null) {
            Spacer(Modifier.width(10.dp))
            icon()
        }

    }
}