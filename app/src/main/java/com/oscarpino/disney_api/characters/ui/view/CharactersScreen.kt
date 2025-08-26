package com.oscarpino.disney_api.characters.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.oscarpino.disney_api.R
import com.oscarpino.disney_api.characters.ui.intent.CharactersIntent
import com.oscarpino.disney_api.characters.ui.viewmodel.CharactersViewModel
import com.oscarpino.domain.model.Disney

@Composable
fun CharactersScreen(viewModel: CharactersViewModel = CharactersViewModel()) {

    val state = viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.sendIntent(CharactersIntent.GeAllCharacters)
    }

    Scaffold { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(color = colorResource(R.color.purple_500))
        ) {
            when {
                state.value.loading -> {
                    LoadingScreen(modifier = Modifier.matchParentSize())
                }

                state.value.error -> {
                    ErrorScreen(Modifier.matchParentSize())
                }

                else -> {
                    Items(state.value.list)
                }
            }
        }
    }
}

@Composable
fun LoadingScreen(modifier: Modifier) {

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = Color.Yellow, modifier = Modifier.scale(0.9f))
    }
}

@Composable
fun ErrorScreen(modifier: Modifier) {

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(R.drawable.ic_launcher_background),
                contentDescription = "",
                modifier = Modifier.size(100.dp)
            )

            Text(text = "Ha ocurrido un error!", fontWeight = FontWeight(700))
        }
    }
}

@Composable
fun Items(characters: List<Disney>) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(items = characters, itemContent = { disney ->
            Item(disney)
        })
    }
}

@Composable
@Preview
fun previewItems() {
    Items(
        listOf(
            Disney(name = "Mickey"),
            Disney(name = "Pato lucas"), Disney(name = "Minnie")
        )
    )
}

@Composable
fun Item(disney: Disney) {
    Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.elevatedCardElevation(2.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(Color.White)
            ) {
                Column(
                    modifier = Modifier
                        .width(100.dp)
                        .padding(8.dp)
                ) {

                    AsyncImage(
                        model = disney.imageUrl,
                        modifier = Modifier.size(100.dp).clip(CircleShape),
                        contentDescription = "",
                        contentScale = ContentScale.Crop,
                        error = painterResource(R.drawable.ic_launcher_background)
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                ) {
                    Text(
                        text = disney.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .padding(vertical = 8.dp)
                    )

                    Text(
                        text = disney.name,
                        fontSize = 12.sp,
                        modifier = Modifier
                            .padding(vertical = 4.dp)
                    )
                }
            }
        }
    }
}
