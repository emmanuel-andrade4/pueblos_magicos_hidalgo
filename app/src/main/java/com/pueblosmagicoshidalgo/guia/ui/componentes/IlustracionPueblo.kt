package com.pueblosmagicoshidalgo.guia.ui.componentes

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics

/**
 * Ilustración propia y simple (cielo, cerros, templo y magueyes) dibujada con Canvas.
 * No es una foto: así el app no depende de imágenes con licencia ni de internet.
 */
private val paletas = listOf(
    listOf(Color(0xFFFFC778), Color(0xFFF28C6B), Color(0xFF5B7F5E), Color(0xFF3E5C43)),
    listOf(Color(0xFFB8D8F0), Color(0xFF7FA7D9), Color(0xFF6B7F99), Color(0xFF4A5A70)),
    listOf(Color(0xFFCFE8C8), Color(0xFF9FCB98), Color(0xFF3F6A4A), Color(0xFF274533)),
    listOf(Color(0xFFFFE0A3), Color(0xFFE7B36A), Color(0xFFB07A44), Color(0xFF7C5230)),
    listOf(Color(0xFFFFD1DC), Color(0xFFE88AA8), Color(0xFF8C5A7A), Color(0xFF5E3A55)),
    listOf(Color(0xFFD7CCF5), Color(0xFFA796E0), Color(0xFF6B6A8F), Color(0xFF45445F)),
    listOf(Color(0xFFFFF0B3), Color(0xFFF5C84C), Color(0xFF8A8F4A), Color(0xFF5C6130)),
    listOf(Color(0xFFBFEFEA), Color(0xFF7DCFC5), Color(0xFF3F7F7A), Color(0xFF2A5753)),
    listOf(Color(0xFFFFD6B8), Color(0xFFF4A27A), Color(0xFF9B6A55), Color(0xFF6A4537)),
)

@Composable
fun IlustracionPueblo(
    indicePaleta: Int,
    descripcion: String,
    modifier: Modifier = Modifier,
) {
    val p = paletas[Math.floorMod(indicePaleta, paletas.size)]
    Canvas(modifier = modifier.semantics { contentDescription = descripcion }) {
        val w = size.width
        val h = size.height
        // Cielo
        drawRect(Brush.verticalGradient(listOf(p[0], p[1])))
        // Sol
        drawCircle(Color(0xFFFFF6E0).copy(alpha = 0.9f), radius = h * 0.12f, center = Offset(w * 0.78f, h * 0.28f))
        // Cerro lejano
        drawPath(
            Path().apply {
                moveTo(0f, h * 0.70f)
                cubicTo(w * 0.20f, h * 0.35f, w * 0.40f, h * 0.45f, w * 0.55f, h * 0.60f)
                cubicTo(w * 0.70f, h * 0.40f, w * 0.88f, h * 0.42f, w, h * 0.62f)
                lineTo(w, h); lineTo(0f, h); close()
            },
            color = p[2],
        )
        // Templo (nave, torre y cúpula)
        val base = h * 0.78f
        val x = w * 0.30f
        drawRect(Color(0xFFF7EDE2), topLeft = Offset(x, base - h * 0.20f), size = Size(w * 0.16f, h * 0.20f))
        drawRect(Color(0xFFF7EDE2), topLeft = Offset(x + w * 0.16f, base - h * 0.34f), size = Size(w * 0.06f, h * 0.34f))
        drawCircle(Color(0xFFF7EDE2), radius = w * 0.03f, center = Offset(x + w * 0.19f, base - h * 0.34f))
        drawArc(
            color = Color(0xFF6B4A3A), startAngle = 180f, sweepAngle = 180f, useCenter = true,
            topLeft = Offset(x + w * 0.06f, base - h * 0.10f), size = Size(w * 0.04f, h * 0.06f),
        )
        drawRect(Color(0xFF6B4A3A), topLeft = Offset(x + w * 0.06f, base - h * 0.07f), size = Size(w * 0.04f, h * 0.07f))
        // Cerro cercano
        drawPath(
            Path().apply {
                moveTo(0f, h * 0.85f)
                cubicTo(w * 0.30f, h * 0.72f, w * 0.65f, h * 0.95f, w, h * 0.78f)
                lineTo(w, h); lineTo(0f, h); close()
            },
            color = p[3],
        )
        // Magueyes
        listOf(0.10f, 0.72f, 0.88f).forEach { mx -> dibujarMaguey(Offset(w * mx, h * 0.93f), h * 0.16f) }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.dibujarMaguey(base: Offset, alto: Float) {
    val verde = Color(0xFF8FBF8A)
    val angulos = listOf(-60f, -35f, -12f, 12f, 35f, 60f)
    angulos.forEach { a ->
        val rad = Math.toRadians((a - 90).toDouble())
        val largo = alto * (1f - kotlin.math.abs(a) / 150f)
        val punta = Offset(base.x + (largo * kotlin.math.cos(rad)).toFloat(), base.y + (largo * kotlin.math.sin(rad)).toFloat())
        val ancho = alto * 0.09f
        drawPath(
            Path().apply {
                moveTo(base.x - ancho, base.y)
                quadraticTo((base.x + punta.x) / 2 - ancho, (base.y + punta.y) / 2, punta.x, punta.y)
                quadraticTo((base.x + punta.x) / 2 + ancho, (base.y + punta.y) / 2, base.x + ancho, base.y)
                close()
            },
            color = verde,
        )
    }
}
