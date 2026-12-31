package com.hiredcamp.kuleish.welcome.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hiredcamp.kuleish.R

@Composable
fun WelcomeScreen(modifier: Modifier = Modifier) {

    val backgroundColor = Color(0xFFEEEEEE)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {

        // 1) الهيدر
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {

            Box(
                modifier = Modifier
                    .padding(bottom = 56.dp)
                    .fillMaxWidth()
                    .aspectRatio(1.3f)
            ) {
                Image(
                    painter = painterResource(R.drawable.homebackground),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color.Transparent, backgroundColor)
                            )
                        )
                )
            }

            ElevatedCard(
                colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
                modifier = Modifier
                    .size(112.dp)
                    .align(Alignment.BottomCenter)
            ) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = "App Logo",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp)
                )
            }
        }

        // 2) النصوص
        TitleText(text = stringResource(R.string.title_first))
        TitleText(text = stringResource(R.string.title_second))

        Text(
            text = stringResource(R.string.description),
            textAlign = TextAlign.Center,
            fontFamily = FontFamily(Font(R.font.thmanyahserifdisplay_medium)),
            color = Color(0xFF59413A),
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        )

        Spacer(modifier = Modifier.weight(1f))

        // 3) الزراير
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            WelcomeScreenButton(
                text = stringResource(R.string.start_now),
                icon = R.drawable.baseline_arrow_back_24,
                containerColor = Color(0xFFA53500),
                contentColor = Color.White
            ) { }

            WelcomeScreenButton(
                text = stringResource(R.string.login),
                icon = R.drawable.baseline_person_24,
                containerColor = Color(0xFFFEAE2C),
                contentColor = Color(0xFF6B3D00)
            ) { }
        }

        // مساحة تحت الزراير
        Spacer(modifier = Modifier.height(80.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(text = stringResource(R.string.have_account))

            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text = stringResource(R.string.sign_in_link),
                color = Color(0xFFA53500),
                textDecoration = TextDecoration.Underline,
                modifier = Modifier.clickable {
                    // هنا الكود اللي يحصل لما تدوس
                }
            )
        }
    }
}


