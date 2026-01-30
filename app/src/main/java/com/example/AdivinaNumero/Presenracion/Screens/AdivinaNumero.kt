package com.example.AdivinaNumero.Presenracion.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.runtime.Composable

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.AdivinaNumero.Presenracion.viewModel.AdivinaNumeroViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue


@Composable
fun AdivinaNumero(viewModel: AdivinaNumeroViewModel = viewModel()) {
    val numeroIngresado by viewModel.numeroIngresado.collectAsState()
    val intentos by viewModel.intentos.collectAsState()
    val EstadioJuego by viewModel.EstadoJuego.collectAsState()

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)

    ){
        Text(
            text = "Intentos: $intentos",
            fontSize = 20.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = EstadioJuego,
            fontSize = 22.sp,
            color = Color.Blue,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = numeroIngresado,
            onValueChange = { viewModel.onNumeroChange(it) },
            label = { Text("Introduce un número") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.verificarNumero() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Adivinar")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.ReiniciarJuego() },
            modifier = Modifier.fillMaxWidth()
        )
        {
            Text(text = "Reiniciar Juego")
        }
}
}
@Preview(showBackground = true)
@Composable
fun AdivinaNumeroPreview(){
    AdivinaNumero()
}
