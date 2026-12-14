package com.pueblosmagicoshidalgo.guia

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.pueblosmagicoshidalgo.guia.data.DatosPueblos
import com.pueblosmagicoshidalgo.guia.ui.acerca.AcercaScreen
import com.pueblosmagicoshidalgo.guia.ui.detalle.DetalleContenido
import com.pueblosmagicoshidalgo.guia.ui.lista.ListaContenido
import com.pueblosmagicoshidalgo.guia.ui.lista.ListaUiState
import com.pueblosmagicoshidalgo.guia.ui.lista.filtrarPueblos
import com.pueblosmagicoshidalgo.guia.ui.theme.PueblosTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** Pruebas de interfaz con Compose (corren en la JVM con Robolectric, sin emulador). */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [35])
class PantallasUiTest {
    @get:Rule val compose = createComposeRule()

    @Test
    fun buscarMuestraSoloElPuebloBuscado() {
        compose.setContent {
            var texto by mutableStateOf("")
            PueblosTheme {
                ListaContenido(
                    uiState = ListaUiState(
                        pueblos = filtrarPueblos(DatosPueblos.pueblos, texto, false),
                        busqueda = texto,
                        cargando = false,
                    ),
                    windowWidthSizeClass = WindowWidthSizeClass.Compact,
                    onBusquedaCambia = { texto = it },
                    onSoloFavoritosCambia = {},
                    onPuebloClick = {},
                    onFavoritoClick = {},
                )
            }
        }
        compose.onNodeWithTag("campo_busqueda").performTextInput("metztitlan")
        compose.onNodeWithText("Metztitlán").assertIsDisplayed()
        compose.onNodeWithText("Huichapan").assertDoesNotExist()
    }

    @Test
    fun detalleMuestraSeccionesYAvisoDeAlcohol() {
        val pueblo = DatosPueblos.pueblos.first()
        compose.setContent { PueblosTheme { DetalleContenido(pueblo = pueblo, onFavoritoClick = {}) } }
        compose.onNodeWithText(pueblo.nombre).assertIsDisplayed()
        compose.onNodeWithText("Historia").assertExists()
        compose.onNodeWithText("Haciendas y pulque").performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("Fuentes").performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("solo para mayores de 18 años", substring = true).assertExists()
    }

    @Test
    fun acercaMuestraConsumoResponsable() {
        compose.setContent { PueblosTheme { AcercaScreen() } }
        compose.onNodeWithText("Consumo responsable").performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("mayores de 18 años", substring = true).assertExists()
    }
}
