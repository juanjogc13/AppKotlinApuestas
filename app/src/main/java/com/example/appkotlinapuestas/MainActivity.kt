package com.example.appkotlinapuestas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.appkotlinapuestas.ui.theme.AppKotlinApuestasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
                Pantallaregistro()
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello, soy juanjo, $name!",
        modifier = modifier
    )
}

@Composable
fun Pantallaregistro(){
    Column(modifier = Modifier.fillMaxSize()){
        Image(
            painter = painterResource(R.drawable.fotologin),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
        )

    }
}

@Composable
fun Column(modifier: Modifier, content: @Composable () -> Unit) {
    TODO("Not yet implemented")
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppKotlinApuestasTheme {
        Greeting("Android")
    }
}