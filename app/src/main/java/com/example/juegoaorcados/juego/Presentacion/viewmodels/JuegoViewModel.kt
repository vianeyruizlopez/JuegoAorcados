package com.example.juegoaorcados.juego.Presentacion.viewmodels
import androidx.lifecycle.ViewModel
import com.example.juegoaorcados.juego.Domain.Palabra
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class JuegoViewModel : ViewModel() {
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
        Palabra("KOKLIN", "Un lengueje de codigo usado para desarrollar"),
        Palabra("JAVA", "Mejor lenguaje para aprender POO"),
        Palabra("PERRO", "Animal de 4 patas y cola"),
        Palabra("GATO", "Animal de 4 patas y pelaje"),
        Palabra("PYTHON", "Lenguaje de programación de alto nivel"),
        Palabra("JAVASCRIPT", "Lenguaje de programación de uso general"),
        Palabra("PHP", "Lenguaje de programación de uso general"),
        Palabra("TACOS", "Comida de la casa y en taqueria"),
        Palabra("PIZZAS", "Comida Italiana"),
        Palabra("TAMALES", "Comida mexicana en una hoja"),
        Palabra("POZOLE", "Comida mexicana con maiz"),
        Palabra("MANZANA", "Fruta y logo de computadoras y celulares"),
        Palabra("PERA", "Fruta verde y jugosa"),
        Palabra("MELON", "Fruta de pelon"),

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