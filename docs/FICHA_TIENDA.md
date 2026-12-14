# Ficha para las tiendas (copiar y pegar)

Usa **exactamente lo mismo** en Uptodown, APKPure y GitHub Releases.

| Campo | Valor |
|---|---|
| Nombre | Pueblos Mágicos de Hidalgo |
| Paquete | `com.pueblosmagicoshidalgo.guia` |
| Versión | 1.0.0 (versionCode 1) |
| Categoría | Viajes y guías (Travel & Local) |
| Precio | Gratis, sin anuncios, sin compras dentro de la app |
| Idioma | Español (México) |
| Política de privacidad | https://emmanuel-andrade4.github.io/pueblos_magicos_hidalgo/privacidad.html |
| Clasificación de edad | Declara con honestidad: **contiene referencias al alcohol (pulque)**, sin venta de alcohol, sin violencia, sin datos personales. Deja que el cuestionario de cada tienda calcule la edad. |
| Correo de contacto | El tuyo (el mismo en todos los canales) |

## Descripción corta (máx. 80 caracteres)

```
Guía sin conexión de los 9 Pueblos Mágicos de Hidalgo: historia y atractivos.
```

## Descripción larga

```
Descubre los 9 Pueblos Mágicos de Hidalgo, México, en una guía sencilla, gratuita y que funciona sin internet.

• Huasca de Ocampo, Real del Monte, Mineral del Chico, Huichapan, Tecozautla, Zimapán, Zempoala, Acaxochitlán y Metztitlán.
• Busca cualquier pueblo por su nombre, aunque lo escribas sin acentos.
• Lee su historia, qué conocer y, cuando existe una fuente confiable, datos sobre haciendas y la tradición del pulque.
• Cada pueblo muestra sus fuentes para que puedas comprobar la información.
• Guarda tus pueblos favoritos.
• Tema claro, oscuro o automático.
• Se adapta a teléfonos y tabletas.

Sin anuncios, sin cuenta y sin recopilar datos personales.

Aviso: el pulque es una bebida alcohólica. Su consumo es solo para mayores de 18 años. Consume con moderación.

Proyecto escolar independiente; no es una app oficial del gobierno. Textos basados en Wikipedia (CC BY-SA 4.0) y otras fuentes citadas dentro del app. Verifica horarios y precios antes de viajar.
```

## Novedades de esta versión (1.0.0)

```
Primera versión: los 9 Pueblos Mágicos de Hidalgo, búsqueda, favoritos y tema oscuro.
```

## Imágenes (en `docs/tiendas/`)

| Archivo | Uso |
|---|---|
| `icono_512.png` | Ícono 512×512 (APKPure) |
| `icono_200.png` | Ícono 200×200 (Uptodown) |
| `capturas/01_lista.png` | Captura 1: lista de pueblos |
| `capturas/05_busqueda.png` | Captura 2: búsqueda |
| `capturas/02_detalle.png` | Captura 3: detalle (Zempoala) |
| `capturas/03_lista_oscuro.png` | Captura 4: tema oscuro |
| `capturas/04_acerca.png` | Captura 5: Acerca de y consumo responsable |

Las capturas miden 1233×2673 px (vertical).
Para **APKPure** (proporción máxima 2:1 y PNG sin transparencia) usa `tiendas/capturas_apkpure/`: 1080×2160 px, RGB, la misma pantalla completa con bordes laterales del color de fondo. Se generan con `./gradlew testDebugUnitTest -Pcapturas`.
Uptodown pide además una **imagen destacada de 1024×500**: es `tiendas/destacada_1024x500.png` (hecha con el ícono, los colores y capturas reales del app; sin fotos de terceros).
