package com.oscarpino.disney_api.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.oscarpino.disney_api.characters.ui.view.CharactersScreen
import com.oscarpino.disney_api.characters.ui.viewmodel.CharactersViewModel
import com.oscarpino.disney_api.ui.theme.Disney_apiTheme

class MainActivity : ComponentActivity() {
    val viewmodel = CharactersViewModel()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Disney_apiTheme {
               CharactersScreen(viewmodel)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Disney_apiTheme {
        Greeting("Android")
    }
}