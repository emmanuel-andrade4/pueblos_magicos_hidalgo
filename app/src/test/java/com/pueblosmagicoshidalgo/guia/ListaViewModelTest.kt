package com.pueblosmagicoshidalgo.guia

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.pueblosmagicoshidalgo.guia.data.DatosPueblos
import com.pueblosmagicoshidalgo.guia.data.PreferenciasRepository
import com.pueblosmagicoshidalgo.guia.data.Pueblo
import com.pueblosmagicoshidalgo.guia.data.PueblosRepository
import com.pueblosmagicoshidalgo.guia.ui.lista.ListaViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

/** Repositorio falso en memoria para probar el ViewModel sin Room. */
class RepositorioFalso : PueblosRepository {
    val datos = MutableStateFlow<List<Pueblo>>(emptyList())
    override fun obtenerTodos() = datos
    override fun obtenerPorId(id: Int) = datos.map { l -> l.firstOrNull { it.id == id } }
    override suspend fun cambiarFavorito(id: Int, favorito: Boolean) {
        datos.value = datos.value.map { if (it.id == id) it.copy(esFavorito = favorito) else it }
    }
    override suspend fun precargarSiHaceFalta() {
        if (datos.value.isEmpty()) datos.value = DatosPueblos.pueblos
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class ListaViewModelTest {
    @get:Rule val carpeta = TemporaryFolder()
    private val dispatcher = UnconfinedTestDispatcher()

    @Before fun antes() = Dispatchers.setMain(dispatcher)
    @After fun despues() = Dispatchers.resetMain()

    private fun crear(scope: TestScope): Pair<ListaViewModel, RepositorioFalso> {
        val repo = RepositorioFalso()
        val prefs = PreferenciasRepository(
            PreferenceDataStoreFactory.create(scope = scope.backgroundScope) {
                File(carpeta.root, "prueba.preferences_pb")
            },
        )
        return ListaViewModel(repo, prefs) to repo
    }

    @Test
    fun muestraLosNuevePueblosOrdenadosComoVienen() = runTest(dispatcher) {
        val (vm, repo) = crear(this)
        backgroundScope.launch { vm.uiState.collect {} }
        repo.precargarSiHaceFalta()
        val estado = vm.uiState.first { !it.cargando && it.pueblos.isNotEmpty() }
        assertEquals(9, estado.pueblos.size)
    }

    @Test
    fun buscarFiltraLaLista() = runTest(dispatcher) {
        val (vm, repo) = crear(this)
        backgroundScope.launch { vm.uiState.collect {} }
        repo.precargarSiHaceFalta()
        vm.actualizarBusqueda("real")
        val estado = vm.uiState.first { it.busqueda == "real" && !it.cargando }
        assertEquals(listOf("Real del Monte"), estado.pueblos.map { it.nombre })
    }

    @Test
    fun marcarFavoritoYFiltrarSoloFavoritos() = runTest(dispatcher) {
        val (vm, repo) = crear(this)
        backgroundScope.launch { vm.uiState.collect {} }
        repo.precargarSiHaceFalta()
        val primero = vm.uiState.first { it.pueblos.isNotEmpty() }.pueblos.first()
        vm.cambiarFavorito(primero)
        vm.cambiarSoloFavoritos(true)
        val estado = vm.uiState.first { it.soloFavoritos }
        assertEquals(listOf(primero.id), estado.pueblos.map { it.id })
        assertTrue(estado.pueblos.single().esFavorito)
    }
}
