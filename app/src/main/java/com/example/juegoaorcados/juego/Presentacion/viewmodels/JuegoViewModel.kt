package com.example.juegoaorcados.juego.Presentacion.viewmodels
import androidx.lifecycle.ViewModel
import com.example.juegoaorcados.juego.Domain.Palabra
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class JuegoViewModel : ViewModel() {///clase base de android que es eso?
    private var _letrasUsadas = MutableStateFlow("")
    val letrasUsadas =_letrasUsadas.asStateFlow()

    private var _estado = MutableStateFlow("")
    val estado =_estado.asStateFlow()

    private var _palbraSecreta = MutableStateFlow("")
    val palabraSecreta =_palbraSecreta.asStateFlow()

    private var _pista = MutableStateFlow("")
    val pista =_pista.asStateFlow()
    val _errores = MutableStateFlow(0)
    val errores =_errores.asStateFlow()

    private val palabras = listOf(
        Palabra("KOTLIN", "Un lengueje de codigo usado para desarrollar"),
        Palabra("Java", "Mejor lenguaje para aprender POO"),
        Palabra("Perro", "Animal de 4 patas y cola"),
        Palabra("Gato", "Animal de 4 patas y pelaje"),
        Palabra("Python", "Lenguaje de programación de alto nivel"),
        Palabra("JavaScript", "Lenguaje de programación de uso general"),
        Palabra("C++", "Lenguaje de programación Estructurada y Orientada a Objetos"),
        Palabra("C#", "Lenguaje de programación Orientado a Objetos"),
        Palabra("PHP", "Lenguaje de programación de uso general"),
        Palabra("Tacos", "Comida de la casa"),
        Palabra("Pizza", "Comida Italiana"),
        Palabra("Tamales", "Comida mexicana"),
        Palabra("pozole", "Comida Tex-Mex")
    )
init {
    IniciarJuego()
}
    fun IniciarJuego(){
        val palabraAleatoria = palabras.random()
        _palbraSecreta.value = palabraAleatoria.palabra
        _pista.value = palabraAleatoria.pista
        _errores.value = 0
        _letrasUsadas.value = ""
    }
    fun esGanador(): Boolean = _palbraSecreta.value.isNotEmpty() &&
            _palbraSecreta.value.all { _letrasUsadas.value.contains(it, ignoreCase = true) }

    fun esPerdedor(): Boolean = _errores.value >= 6
    fun verificarLetraEnPalabra(letra: Char) {
        val letraMayus = letra.uppercaseChar()

        if (_letrasUsadas.value.contains(letraMayus) ||  esGanador() ||esPerdedor()) return

        _letrasUsadas.value += letraMayus

        if (!_palbraSecreta.value.contains(letraMayus)) {
            _errores.value += 1
        }
    }
}