package com.oscarpino.disney_api.characters.ui.view
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.oscarpino.disney_api.R
import com.oscarpino.disney_api.characters.ui.intent.CharactersIntent
import com.oscarpino.disney_api.characters.ui.viewmodel.CharactersViewModel
import com.oscarpino.domain.model.Disney
import kotlinx.coroutines.launch

@Composable
fun CharactersScreen(viewModel: CharactersViewModel) {

    val state = viewModel.state.collectAsState()
    val snackbarState = SnackbarHostState()
    val coroutine = rememberCoroutineScope()
    var text by remember { mutableStateOf("") }


    LaunchedEffect(Unit) {
        viewModel.sendIntent(CharactersIntent.GeAllCharacters)
    }

    LaunchedEffect(text) {
        viewModel.sendIntent(CharactersIntent.FilterByName(text))
    }

    Scaffold(snackbarHost = {
        SnackbarHost(hostState = snackbarState) { data ->
            DisneyBar(data.visuals.message)
        }
    }) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)

        ) {

            Wallpaper()

            when {
                state.value.loading -> {
                    LoadingScreen(modifier = Modifier.matchParentSize())
                }

                state.value.error -> {
                    ErrorScreen(Modifier.matchParentSize())
                }

                else -> {
                    Items(
                        state.value.list,
                        onClick = {
                            coroutine.launch {
                                snackbarState.showSnackbar(it.name)
                            }
                        }, onValueChange = {
                            text = it
                        },
                        currentValue = {
                            text
                        }
                    )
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
fun Items(
    characters: List<Disney>,
    onClick: (Disney) -> Unit,
    onValueChange: (String) -> Unit,
    currentValue: () -> String
) {

    Column(modifier = Modifier.fillMaxSize()) {

        Box(modifier = Modifier.padding(16.dp)) {
            OutlinedTextField(
                textStyle = TextStyle(color = Color.White, fontSize = 18.sp),
                modifier = Modifier.fillMaxWidth(),
                value = currentValue(),
                leadingIcon = {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.baseline_auto_awesome_24),
                        tint = Color.Gray,
                        contentDescription = ""
                    )
                },
                singleLine = true,
                onValueChange = {
                    if (it.length < 30) {
                        onValueChange(it)
                    }

                }, placeholder = {
                    Text("Nombre del personaje", color = Color.LightGray, fontSize = 16.sp)
                }
            )
        }
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(items = characters, itemContent = { disney ->
                if (disney.show) {
                    Item(disney = disney, onClick = {
                        onClick(it)
                    }
                    )
                }
            })
        }
    }
}

@Composable
fun Wallpaper() {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.wallpaper),
            contentDescription = "",
            contentScale = ContentScale.FillHeight,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun Item(disney: Disney, onClick: (disney: Disney) -> Unit) {
    Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.6f)),
            elevation = CardDefaults.elevatedCardElevation(2.dp),
            modifier = Modifier.clickable {
                onClick(disney)
            }
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)

            ) {
                Column(
                    modifier = Modifier
                        .width(100.dp)
                        .padding(8.dp)
                ) {

                    AsyncImage(
                        model = disney.imageUrl,
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape),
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
                        color = Color.White,
                        modifier = Modifier
                            .padding(vertical = 8.dp)
                    )

                    Text(
                        text = disney.name,
                        fontSize = 12.sp,
                        color = Color.White,
                        modifier = Modifier
                            .padding(vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun DisneyBar(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Snackbar(
            shape = RoundedCornerShape(16.dp),
            containerColor = Color.DarkGray,
            modifier = Modifier
                .shadow(elevation = 4.dp, shape = RoundedCornerShape(16.dp))
                .border(2.dp, Color.White, RoundedCornerShape(16.dp))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Image(
                    imageVector = ImageVector.vectorResource(R.drawable.baseline_check_circle_24),
                    contentDescription = "",
                    modifier = Modifier.size(32.dp),
                    colorFilter = ColorFilter.tint(colorResource(R.color.purple_700))
                )
                Text(
                    text = buildAnnotatedString {
                        append("Ha seleccionado ")
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                            append(text = text)
                        }
                        append(" como personaje")

                    },
                    fontSize = 18.sp,
                    modifier = Modifier.padding(vertical = 8.dp),
                    color = Color.White
                )
            }
        }
    }
}