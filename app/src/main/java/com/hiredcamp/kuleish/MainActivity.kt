package com.hiredcamp.kuleish

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.hiredcamp.kuleish.ui.theme.KulEishTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KulEishTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ThanksFor(
                        name = "HiredCamp",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ThanksFor(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Thanks $name!, for this opportunity!",
        modifier = modifier
    )
}