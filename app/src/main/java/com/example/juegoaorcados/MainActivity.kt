package com.example.juegoaorcados

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.AdivinaNumero.Presenracion.Screens.AdivinaNumero
import com.example.juegoaorcados.juego.Presentacion.Screens.Juego
import com.example.juegoaorcados.ui.theme.JuegoAorcadosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JuegoAorcadosTheme {
                ///Juego();
                AdivinaNumero();

            }
        }
    }
}