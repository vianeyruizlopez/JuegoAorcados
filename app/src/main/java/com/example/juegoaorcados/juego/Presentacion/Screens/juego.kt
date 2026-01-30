package com.example.juegoaorcados.juego.Presentacion.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.juegoaorcados.juego.Presentacion.viewmodels.JuegoViewModel


@Composable
fun Juego(viewModel: JuegoViewModel= viewModel()){

    val palabraSecreta by viewModel.palabraSecreta.collectAsState()
    val letrasUsadas by viewModel.letrasUsadas.collectAsState()
    val errores by viewModel.errores.collectAsState()
    val pista by viewModel.pista.collectAsState()
    val gano = viewModel.esGanador()
    val perdio = viewModel.esPerdedor()

    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color.Black)
        .padding(16.dp)
        ){

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .weight(2f)
                .background(color = Color.Gray)
                .fillMaxWidth()
        ) {
            val imagenId = when (errores) {
                0 -> com.example.juegoaorcados.R.drawable.imagen_1
                1 -> com.example.juegoaorcados.R.drawable.imagen_2
                2 -> com.example.juegoaorcados.R.drawable.imagen_3
                3 -> com.example.juegoaorcados.R.drawable.imagen_4
                4 -> com.example.juegoaorcados.R.drawable.imagen_5
                5 -> com.example.juegoaorcados.R.drawable.imagen_6
                else -> com.example.juegoaorcados.R.drawable.imagen_7
            }
            androidx.compose.foundation.Image(
                painter = androidx.compose.ui.res.painterResource(id = imagenId),
                contentDescription = "Imagen del ahorcado",
                modifier = Modifier.fillMaxSize()
            )
        }
        Text(
            text = "$pista",
            fontSize = 18.sp,
            color = Color.LightGray
        )
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
            .weight(2f)
            .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
            palabraSecreta.forEach { letra ->
            val letraMostrada = letrasUsadas.contains(letra, ignoreCase = true)
            Text(
                text= if (letraMostrada) "$letra" else "_",
                    fontSize = 32.sp,
                    color = Color.White)
            }
        }

        if(gano|| perdio){
            Column(modifier = Modifier.fillMaxWidth()
                .padding(vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (gano) "Ganaste" else "Perdiste: $palabraSecreta",
                    fontSize = 22.sp,
                    color =  Color.White)
                Button(
                    onClick = { viewModel.IniciarJuego() }
                ) {
                    Text(text = "Volver a jugar")
                }
            }
        }


        val filas = listOf("QWERTYUIOP", "ASDFGHJKLÑ", "ZXCVBNM")
        Column(modifier = Modifier
            .weight(3.5f)
            .padding(8.dp)) {
            filas.forEach { fila ->
                Row(modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)///espacio entre botones
                ) {
                    fila.forEach { letra ->
                        Button(
                            onClick = { viewModel.verificarLetraEnPalabra(letra) },
                            modifier = Modifier
                                .weight(1f)
                                .padding( vertical = 2.dp)
                                .fillMaxHeight(),
                            shape = RoundedCornerShape(4.dp),
                            contentPadding = PaddingValues(0.dp),
                            enabled = !letrasUsadas.contains(letra, ignoreCase = true) && !gano && !perdio
                        ) {
                            Text(
                                text = letra.toString(),
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun JuegoAhorcadosPreview(){
    Juego()
}
