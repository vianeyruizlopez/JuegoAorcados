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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.juegoaorcados.juego.Presentacion.viewmodels.JuegoViewModel


@Composable
fun Juego(viewModel: JuegoViewModel= viewModel()){

    var palabraSecreta by remember { mutableStateOf("KOkLIN") }
    var letrasUsadas by remember { mutableStateOf(setOf<Char>()) }
    var errores by remember { mutableStateOf(0) }
    var pista by remember { mutableStateOf("Un lengueje de codigo usado para desarrollar apps moviles nativas") }


    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color.Black)
        ){
        Text(
            text = "$pista",
            fontSize = 20.sp,
            color = Color.White,
            modifier = Modifier.padding(top = 20.dp)
        )

        Box(
            contentAlignment = Alignment.BottomEnd,
            modifier = Modifier
                .weight(3f)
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

        Row(modifier = Modifier
            .weight(2f)
            .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
            palabraSecreta.forEach { letra ->
            val textoVisuals = if (letrasUsadas.contains(letra)) letra.toString() else "_"
                Text(text = "$textoVisuals",
                    fontSize = 35.sp,
                    color = Color.White)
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
                            onClick = {
                                if (!letrasUsadas.contains(letra)) {
                                    letrasUsadas =letrasUsadas + letra
                                    if (!palabraSecreta.contains(letra)) {
                                        errores++
                                    }
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .padding(2.dp)
                                .fillMaxHeight(),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(0.dp),
                            enabled = !letrasUsadas.contains(letra)
                        ) {
                            Text(
                                text = letra.toString(),
                                fontSize = 16.sp,
                                color = Color.White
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
