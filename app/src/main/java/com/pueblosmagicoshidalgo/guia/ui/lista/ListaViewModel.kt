package com.pueblosmagicoshidalgo.guia.ui.lista

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pueblosmagicoshidalgo.guia.data.PreferenciasRepository
import com.pueblosmagicoshidalgo.guia.data.Pueblo
import com.pueblosmagicoshidalgo.guia.data.PueblosRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.Normalizer

/** Todo lo que la pantalla de lista necesita para dibujarse (patrón UiState, Unidad 4). */
data class ListaUiState(
    val pueblos: List<Pueblo> = emptyList(),
    val busqueda: String = "",
    val soloFavoritos: Boolean = false,
    val seleccionado: Pueblo? = null,
    val cargando: Boolean = true,
)

class ListaViewModel(
    private val pueblosRepository: PueblosRepository,
    private val preferenciasRepository: PreferenciasRepository,
) : ViewModel() {

    private val busqueda = MutableStateFlow("")
    private val seleccionadoId = MutableStateFlow<Int?>(null)

    val uiState: StateFlow<ListaUiState> = combine(
        pueblosRepository.obtenerTodos(),
        busqueda,
        preferenciasRepository.soloFavoritos,
        seleccionadoId,
    ) { todos, texto, soloFav, idSel ->
        val filtrados = filtrarPueblos(todos, texto, soloFav)
        ListaUiState(
            pueblos = filtrados,
            busqueda = texto,
            soloFavoritos = soloFav,
            // En pantallas grandes se muestra el primero si no hay uno elegido.
            seleccionado = todos.firstOrNull { it.id == idSel } ?: filtrados.firstOrNull(),
            cargando = false,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ListaUiState())

    fun actualizarBusqueda(texto: String) {
        busqueda.value = texto
    }

    fun seleccionar(id: Int) {
        seleccionadoId.value = id
    }

    fun cambiarSoloFavoritos(valor: Boolean) {
        viewModelScope.launch { preferenciasRepository.guardarSoloFavoritos(valor) }
    }

    fun cambiarFavorito(pueblo: Pueblo) {
        viewModelScope.launch { pueblosRepository.cambiarFavorito(pueblo.id, !pueblo.esFavorito) }
    }
}

/** Filtra por nombre ignorando mayúsculas y acentos ("zimapan" encuentra "Zimapán"). */
fun filtrarPueblos(pueblos: List<Pueblo>, texto: String, soloFavoritos: Boolean): List<Pueblo> {
    val consulta = texto.sinAcentos()
    return pueblos.filter { p ->
        (!soloFavoritos || p.esFavorito) && (consulta.isBlank() || p.nombre.sinAcentos().contains(consulta))
    }
}

fun String.sinAcentos(): String =
    Normalizer.normalize(trim().lowercase(), Normalizer.Form.NFD).replace(Regex("\\p{M}+"), "")
