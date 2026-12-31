package com.hiredcamp.kuleish.signin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hiredcamp.kuleish.R

@Composable
fun SighninScreen(modifier: Modifier = Modifier) {
    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFFEEEEEE))
        .padding(14.dp)) {



        HeaderText(
            text = stringResource(R.string.sign_in_link),
            textAlign = TextAlign.Center



        )
    }
}

@Preview
@Composable
private fun asd() {
    SighninScreen()
}