
package com.hiredcamp.kuleish

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hiredcamp.kuleish.ui.theme.KulEishTheme
import com.hiredcamp.kuleish.ui.theme.TitleText

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            KulEishTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    WelcomeScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun WelcomeScreen(modifier: Modifier = Modifier) {

    val backgroundColor = Color(0xFFEEEEEE)

    val tajawalBold = FontFamily(
        Font(R.font.tajawal_bold)
    )

    val tajawalMedium = FontFamily(
        Font(R.font.tajawal_medium)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {

        // Header Image and Logo
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.35f)
        ) {

            Image(
                painter = painterResource(R.drawable.homebackground),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Gradient Overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colorStops = arrayOf(
                                0.0f to Color.Transparent,
                                0.50f to Color.Transparent,
                                0.75f to backgroundColor.copy(alpha = 0.5f),
                                1.0f to backgroundColor
                            )
                        )
                    )
            )

            // App Logo
            ElevatedCard(
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 5.dp
                ),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = Color.White
                ),
                modifier = Modifier
                    .size(112.dp)
                    .align(Alignment.BottomCenter)
                    .offset(y = 56.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = "App Logo",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }

        Spacer(modifier = Modifier.height(70.dp))


        TitleText(
            text = "كل عيش -- خطط"
        )

        TitleText(
            text =  "وجباتك بكل سهولة"
        )

        // Welcome Title
//        Text(
//            text = "كل عيش -- خطط",
//            color = Color.Black,
//            fontSize = 30.sp,
//            fontWeight = FontWeight.Bold,
//            fontFamily = tajawalBold,
//            textAlign = TextAlign.Center,
//            modifier = Modifier.fillMaxWidth()
//        )

        // Subtitle
//        Text(
//            text = "وجباتك بكل سهولة",
//            color = Color.Black,
//            fontSize = 30.sp,
//            fontFamily = tajawalBold,
//            textAlign = TextAlign.Center,
//            modifier = Modifier.fillMaxWidth()
//        )

        // Description
        Text(
            text = "اكتشف أشهى الوصفات اليومية، شاهد فيديوهات\n" +
                    "التحضير خطوة بخطوة، ونظّم جدول وجباتك الأسبوعي مع\n" +
                    "المزامنة السحابية.",
            textAlign = TextAlign.Center,
            fontFamily = tajawalMedium,
            color = Color(0xFF59413A),
            modifier = Modifier.fillMaxWidth()
        )

        // Push Buttons to Bottom
        Spacer(modifier = Modifier.weight(1f))

        // Action Buttons
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 24.dp,
                    vertical = 20.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {


            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFA53500)
                )
            ) {
                Text(
                    text = "ابدأ الآن",
                    fontSize = 18.sp,
                    color = Color.White,
                    fontFamily = tajawalBold
                )

                Spacer(modifier = Modifier.width(8.dp))

                Icon(
                    painter = painterResource(
                        R.drawable.baseline_arrow_back_24
                    ),
                    contentDescription = null
                )
            }


            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color(0xFF59413A)
                )
            ) {
                Text(
                    text = "تسجيل الدخول",
                    fontSize = 18.sp,
                    fontFamily = tajawalBold
                )

                Spacer(modifier = Modifier.width(8.dp))
            }
        }
    }
}

