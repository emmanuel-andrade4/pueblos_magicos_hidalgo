package com.pueblosmagicoshidalgo.guia

import android.graphics.Bitmap
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import java.io.File

/**
 * Genera las capturas de pantalla para las fichas de las tiendas.
 * Solo corre con: ./gradlew testDebugUnitTest -Pcapturas
 */
@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w411dp-h891dp-xxhdpi")
class CapturasTiendaTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    private val carpeta: File? = System.getProperty("capturas.dir")?.let { File(it).apply { mkdirs() } }

    private fun avanzar() {
        compose.mainClock.autoAdvance = false
        repeat(60) { compose.mainClock.advanceTimeBy(100); Thread.sleep(50) }
    }

    private fun guardar(nombre: String) {
        avanzar()
        // captureToImage() espera a que Compose esté "inactivo"; dibujamos la ventana directamente.
        val vista = compose.activity.window.decorView
        val bmp = Bitmap.createBitmap(vista.width, vista.height, Bitmap.Config.ARGB_8888)
        compose.runOnUiThread { vista.draw(android.graphics.Canvas(bmp)) }
        File(carpeta, "$nombre.png").outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    private fun esperarLista() = esperarTexto("Huasca de Ocampo")

    private fun esperarTexto(texto: String) {
        var intentos = 0
        while (compose.onAllNodesWithText(texto).fetchSemanticsNodes().isEmpty()) {
            check(intentos++ < 20) { "No apareció: $texto" }
            avanzar()
        }
    }

    @Test
    fun capturasTemaClaro() {
        assumeTrue(carpeta != null)
        esperarLista()
        guardar("01_lista")
        compose.onNodeWithTag("campo_busqueda").performTextInput("zempo")
        guardar("05_busqueda")
        compose.onNodeWithText("Zempoala").performClick()
        esperarTexto("Historia")
        guardar("02_detalle")
        compose.onNodeWithContentDescription("Acerca de").performClick()
        guardar("04_acerca")
    }

    @Test
    @Config(qualifiers = "+night")
    fun capturaTemaOscuro() {
        assumeTrue(carpeta != null)
        esperarLista()
        guardar("03_lista_oscuro")
    }

    @Test
    fun iconoParaTiendas() {
        assumeTrue(carpeta != null)
        listOf(512, 200).forEach { lado ->
            val icono = androidx.core.content.ContextCompat.getDrawable(compose.activity, R.mipmap.ic_launcher)!!
            val bmp = Bitmap.createBitmap(lado, lado, Bitmap.Config.ARGB_8888)
            icono.setBounds(0, 0, lado, lado)
            icono.draw(android.graphics.Canvas(bmp))
            File(carpeta, "icono_$lado.png").outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
        }
    }
}
