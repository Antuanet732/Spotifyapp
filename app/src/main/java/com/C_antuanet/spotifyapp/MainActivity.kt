package com.C_antuanet.spotifyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.C_antuanet.spotifyapp.presentation.navigation.AppNavGraph
import com.C_antuanet.spotifyapp.ui.theme.SpotifyappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpotifyappTheme {
                AppNavGraph()
            }
        }
    }
}