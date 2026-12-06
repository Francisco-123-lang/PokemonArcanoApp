package com.example.minecraftcommunityapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.minecraftcommunityapp.R

@Preview
@Composable
fun PantallaRegister() {
    var usuarioNuevo by remember { mutableStateOf("") }

    var claveNueva by remember { mutableStateOf("") }

    var repetirClave by remember {mutableStateOf("")}

    Scaffold(
        content = { paddingValues ->
            Image(
                modifier = Modifier.fillMaxSize(),
                painter = painterResource(R.drawable.fondo_pokemon),
                contentDescription = "fondo de pokemon",
                contentScale = ContentScale.Crop
            )

            Image(
                modifier = Modifier
                    .padding(15.dp, 15.dp)
                    .clip(RoundedCornerShape(15.dp))
                    .fillMaxSize()
                    .graphicsLayer(alpha = 0.7f),
                painter = painterResource(R.drawable.fondo_negro),
                contentDescription = "fondo negro",
                contentScale = ContentScale.Crop,
            )
            Box(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Column(
                    verticalArrangement = Arrangement.SpaceEvenly,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(0.9f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(R.drawable.pokemon_logo),
                            contentDescription = "Logo de Pokemon",
                            contentScale = ContentScale.Inside,
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(0.9f),
                        verticalArrangement = Arrangement.SpaceEvenly,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                    FieldTexto(usuarioNuevo, onValueChange = { usuarioNuevo = it })
                        FieldTexto(claveNueva, onValueChange = { claveNueva = it })
                        FieldTexto(repetirClave, onValueChange = { repetirClave = it })
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxSize().weight(0.3f),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {

                        BotonTexto("Aceptar", Color.Blue)
                        BotonTexto("Limpiar", Color.Red)
                    }
                }
            }

        }
    )
}