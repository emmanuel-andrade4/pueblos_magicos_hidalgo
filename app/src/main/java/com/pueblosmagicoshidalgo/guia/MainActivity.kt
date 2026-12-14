package com.pueblosmagicoshidalgo.guia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import com.pueblosmagicoshidalgo.guia.ui.PueblosApp

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Layout adaptable (Unidad 4): el tamaño de la ventana decide si se muestra
            // la lista sola o la lista junto al detalle.
            val windowSize = calculateWindowSizeClass(this)
            PueblosApp(windowWidthSizeClass = windowSize.widthSizeClass)
        }
    }
}
