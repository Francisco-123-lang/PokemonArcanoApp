package com.example.pokemonarcano

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pokemonarcano.screens.PantallaLogin
import com.example.pokemonarcano.screens.PantallaRegister
import com.example.pokemonarcano.ui.theme.PokemonArcano


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokemonArcano {
                AppContent()
            }
        }
    }
}

@Composable
fun AppContent() {
    Navegation()
}

@Composable
fun Navegation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "homeLogin",
    ) {
        composable ("homeLogin") {
            PantallaLogin(navController)
        }

        composable ("register"){
            PantallaRegister()
        }
    }

}

@Preview(showBackground = true)
@Composable
fun AppContentPreview() {
    PokemonArcano {
        AppContent()
    }
}

