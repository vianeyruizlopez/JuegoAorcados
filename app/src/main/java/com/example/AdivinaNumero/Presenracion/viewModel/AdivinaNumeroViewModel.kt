package com.example.AdivinaNumero.Presenracion.viewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class AdivinaNumeroViewModel : ViewModel() {
    private var numeroSecreto = (1..100).random()
    private var _numeroIngresado= MutableStateFlow("0")
    var numeroIngresado = _numeroIngresado.asStateFlow()
    private var _intentos = MutableStateFlow(0)
    var intentos = _intentos.asStateFlow()

    private var _EstadoJuego = MutableStateFlow("")
    var EstadoJuego = _EstadoJuego.asStateFlow()

    init {
        ReiniciarJuego()
    }

    fun onNumeroChange(nuevoNumero: String) {
        _numeroIngresado.value = nuevoNumero
    }

    fun ReiniciarJuego(){
        numeroSecreto = (1..100).random()
        _numeroIngresado.value = ""
        _intentos.value = 0
        _EstadoJuego.value = ""
    }
    fun verificarNumero() {
        if (_intentos.value >= 5) {
            _EstadoJuego.value = "¡Has agotado tus 2 intentos! Reinicia para jugar."
            return
        }

        val numero = _numeroIngresado.value.toIntOrNull()

        if (numero == null) {
            _EstadoJuego.value = "Ingresa un número válido."
            return
        }

        _intentos.value++

        when {
            numero == numeroSecreto -> {
                _EstadoJuego.value = "¡Felicidades Adivinaste! "
            }
            _intentos.value == 5 -> {
                _EstadoJuego.value = "Perdiste. El número era $numeroSecreto."
            }
            numero < numeroSecreto -> {
                _EstadoJuego.value = "Muy bajo."
            }
            numero > numeroSecreto -> {
                _EstadoJuego.value = "Alto."
            }
            numero > numeroSecreto + 20 -> {
                _EstadoJuego.value = "Muy alto "
            }

        }
    }
}