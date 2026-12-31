package com.hiredcamp.kuleish.presentation.welcome_screen

import android.content.Context
import android.widget.Space
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.hiredcamp.kuleish.R
import com.hiredcamp.kuleish.ui.componentes.ButtonStyle
import com.hiredcamp.kuleish.ui.componentes.DefaultButton
import com.hiredcamp.kuleish.ui.theme.KulEishTheme
import com.hiredcamp.kuleish.ui.theme.LightOnSecondaryContainer
import com.hiredcamp.kuleish.ui.theme.LightSecondaryContainer


@Composable
fun WelcomeScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val background = Brush.verticalGradient(
        colorStops = arrayOf(
            0f to Color.Transparent,
            0.35f to MaterialTheme.colorScheme.background
        )
    )

    Box( // background
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Image(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .matchParentSize()
                .aspectRatio(1f)
                .offset(
                    y = (-30).dp
                ),
            painter = painterResource(R.drawable.background),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(brush = background)
        )
        // UI start From Here
        BottomSection(
            Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 50.dp), context = context
        )
        Column(
            modifier = Modifier
                .matchParentSize()
                .padding(bottom = 40.dp)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                modifier = Modifier
                    .shadow(12.dp, RoundedCornerShape(24.dp))
                    .background(
                        MaterialTheme.colorScheme.surfaceContainerLowest,
                        RoundedCornerShape(24.dp)
                    )
                    .border(
                        width = 0.1.dp,
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(24.dp)
                    )
                    .padding(10.dp)
                    .size(90.dp),
                painter = painterResource(R.drawable.ic_kuleish),
                contentDescription = null
            )
            Text(
                text = stringResource(R.string.welcome_screen_heading),
                style = MaterialTheme.typography.displayLarge,
                fontSize = 24.sp,
                lineHeight = 1.3.em,
                textAlign = TextAlign.Center
            )
            Text(
                text = stringResource(R.string.welcome_screen_description),
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 10.sp,
                textAlign = TextAlign.Center
            )
        }

    }
}

@Composable
private fun BottomSection(
    modifier: Modifier = Modifier,
    context: Context
) {
    Column(
        modifier = modifier
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DefaultButton(
            content = {
                Text(
                    text = stringResource(R.string.signup_btn),
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 10.sp,
                    textAlign = TextAlign.Center
                )
            },
            icon = {
                Icon(
                    modifier = Modifier,
                    painter = painterResource(R.drawable.outline_arrow_forward_24),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            },
        ) {}
        Spacer(modifier = Modifier.height(10.dp))
        DefaultButton(
            content = {
                Text(
                    text = stringResource(R.string.contine_as_guest),
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 10.sp,
                    textAlign = TextAlign.Center
                )
            },
            buttonStyle = ButtonStyle.Secondary,
            icon = {
                Icon(
                    modifier = Modifier,
                    painter = painterResource(R.drawable.outline_person_24),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            },
            iconAtEnd = false
        ) {}
        Spacer(modifier = Modifier.height(10.dp))
        var isClicked by remember { mutableStateOf(false) }
        Text(
            buildAnnotatedString {
                // append "Hello" with red text color
                withStyle(
                    SpanStyle(
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 10.sp
                    ),
                ) {
                    append(
                        stringResource(R.string.login_ask)
                    )
                }
                append(" ")
                withLink(
                    LinkAnnotation.Clickable(
                        tag = "login",
                        styles = TextLinkStyles(
                            SpanStyle(
                                color = if (isClicked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                                textDecoration = TextDecoration.Underline,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp
                            )
                        )
                    ) {
                        isClicked = !isClicked
                        Toast.makeText(context, "Logged In", Toast.LENGTH_SHORT).show()
                    }) {
                    append(stringResource(R.string.login_text_btn))
                }
            }, // TODO: Text "Login In" Make it Clickable
            style = MaterialTheme.typography.bodyMedium,
            fontSize = 10.sp,
            textAlign = TextAlign.Center
        )
    }
}