package com.example.minecraftcommunityapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults.buttonColors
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.minecraftcommunityapp.R

@Composable
fun PantallaLogin() {
    var text by remember { mutableStateOf("") }
    var text2 by remember { mutableStateOf("") }

    Scaffold(
        content = { paddingValues ->
            Image(
                painter = painterResource(id = R.drawable.fondo_pokemon),
                contentDescription = "fondo de mapa pokemon",
                modifier = Modifier
                    .fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Image(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp, 0.dp)

                    .graphicsLayer(
                        alpha = 0.7f
                    )
                    .clip(RoundedCornerShape(15.dp)),
                painter = painterResource(R.drawable.fondo_negro),
                contentDescription = "Fondo negro",
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ){
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Column(
                        modifier = Modifier.weight(2f),
                        horizontalAlignment = Alignment.CenterHorizontally

                    ) {
                        Image(
                            modifier = Modifier.weight(1.5f),
                            painter = painterResource(id = R.drawable.logo_pokemon),
                            contentDescription = "logo pokemon arcano",
                            contentScale = ContentScale.Fit,
                            )

                        Image(
                            modifier = Modifier.weight(3.5f),
                            painter = painterResource(id = R.drawable.pokemon_arcano),
                            contentDescription = "titulo pokemon arcano",
                            contentScale = ContentScale.Inside
                        )
                    }
                    Column(
                        modifier = Modifier
                            .weight(2f),
                        verticalArrangement = Arrangement.SpaceEvenly,
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {

                        Text(
                            text = "¡Bienvenido, Entrenador!",
                            color = Color.Cyan,
                            fontSize = 25.sp
                        )

                        FieldTexto(value= text, onValueChange = {text = it})

                        FieldTexto(value= text2, onValueChange = {text = it})
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f),
                        verticalArrangement = Arrangement.SpaceAround,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween)
                        {
                            BotonTexto("Aceptar", color = Color.Blue)

                            BotonTexto("Limpiar", color = Color.Red)

                        }

                        Text(
                            color = Color.Cyan,
                            text = "¿No tienes cuenta? ¡Regístrate!",
                            fontSize = 25.sp
                        )
                    }
                }
            }
        }
    )
}


@Composable
fun BotonTexto(text: String, color: Color) {
    Button(
        onClick = {
            println("Se pulso el botón")
        },
        colors = buttonColors(
            containerColor = color,
            contentColor = Color.White,
            disabledContainerColor = color,
            disabledContentColor = color
        ),
        shape = RoundedCornerShape(50.dp)
    ) {
        Text(
            text = text,
            fontSize = 25.sp
        )
    }
}

@Composable
fun FieldTexto(value: String, onValueChange: (String) -> Unit) {

    BasicTextField(
        value,
        onValueChange,
        singleLine = true,
        decorationBox = { innerTextField ->
            Row(
                Modifier
                    .fillMaxWidth(0.5f)
                    .fillMaxHeight(0.10f)
                    .clip(RoundedCornerShape(15.dp))
                    .border(width = 4.dp, color = Color.Gray)
                    .background(Color.DarkGray)
                    .padding(10.dp, 0.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                innerTextField()  // Aquí va el contenido editable
            }
        }


    )
}
