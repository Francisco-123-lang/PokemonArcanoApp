package com.example.minecraftcommunityapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import androidx.compose.ui.unit.sp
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
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center

            ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(0.9f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.SpaceEvenly,

                        ) {
                        Image(
                            painter = painterResource(R.drawable.pokemon_logo),
                            contentDescription = "Logo de Pokemon",
                            contentScale = ContentScale.Fit,
                        )

                        Text(
                            text = "¡Regístrate!",
                            color = Color.Cyan,
                            fontSize = 25.sp
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1.2f),
                        verticalArrangement = Arrangement.SpaceEvenly,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "Nombre de usuario",
                            color = Color.White,
                            fontSize = 21.sp
                        )

                        FieldTexto(usuarioNuevo, onValueChange = { usuarioNuevo = it })

                        Text(
                            text = "Contraseña",
                            color = Color.White,
                            fontSize = 21.sp
                        )

                        FieldTexto(claveNueva, onValueChange = { claveNueva = it })

                        Text(
                            text = "Repite la contraseña",
                            color = Color.White,
                            fontSize = 21.sp
                        )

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
    )
}