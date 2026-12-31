package com.hiredcamp.kuleish.signin

import android.graphics.Paint
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.hiredcamp.kuleish.R

@Composable
fun HeaderText(text : String,modifier: Modifier = Modifier,
               textAlign: TextAlign) {

    Text(
        text = text,
        color = Color.Black,
        fontSize = 30.sp,
        fontFamily = FontFamily(Font(R.font.thmanyahserifdisplay_bold)),
        textAlign = textAlign

    )
}