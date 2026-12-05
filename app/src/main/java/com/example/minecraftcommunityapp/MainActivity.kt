package com.example.minecraftcommunityapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.minecraftcommunityapp.screens.PantallaLogin
import com.example.minecraftcommunityapp.ui.theme.MinecraftCommunityAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MinecraftCommunityAppTheme {
                AppContent()
            }
        }
    }
}

@Composable
fun AppContent() {
    PantallaLogin()
}

@Preview(showBackground = true)
@Composable
fun AppContentPreview() {
    MinecraftCommunityAppTheme {
        AppContent()
    }
}