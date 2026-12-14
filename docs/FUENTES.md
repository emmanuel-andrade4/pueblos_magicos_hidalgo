# Fuentes de los datos y lo que NO se pudo verificar

Fecha de la revisión: 14/12/2026.

Regla del proyecto: **nada inventado**. Cada dato del app está en `app/src/main/java/com/pueblosmagicoshidalgo/guia/data/DatosPueblos.kt`
y la URL de su fuente aparece en la sección «Fuentes» de cada pueblo dentro del app.

## Cómo se obtuvieron

| Tipo | Cómo se revisó |
|---|---|
| **Leído directamente** | El texto del artículo se descargó con la API de Wikipedia y se leyó completo. |
| **Solo vía buscador** | El dato venía en el resumen de un buscador web que cita esa URL; la página **no** se abrió directamente (el sitio no era accesible desde el entorno). Conviene que lo confirmes abriendo el enlace. |

## Por pueblo

| Pueblo | Dato | Fuente | Tipo |
|---|---|---|---|
| Huasca de Ocampo | Pueblo Mágico el 5/10/2001 (el primero de México); toponimia; fundación 1760–1780 con Pedro Romero de Terreros; haciendas Santa María Regla, San Miguel Regla y San Antonio Regla; parroquia de San Juan Bautista; fiesta del 24 de junio | https://es.wikipedia.org/wiki/Huasca_de_Ocampo | Leído directamente |
| Real del Monte | Minas de plata; huelga de 1766; mineros de Cornualles desde 1824; pastes y fútbol; Mina de Acosta, Panteón Inglés, Parroquia del Rosario, Museo del Paste, Festival del Paste | https://es.wikipedia.org/wiki/Mineral_del_Monte | Leído directamente |
| Real del Monte | Año 2004 como Pueblo Mágico (28/08/2004) | https://www.unotv.com/turismo/pueblo-magico-de-real-del-monte-hidalgo-pueblo-minero-con-toque-ingles-y-cuna-del-futbol/ | Solo vía buscador |
| Mineral del Chico | Pueblo Mágico en 2011; nace en 1565; cambios de nombre; municipio el 16/01/1869; parroquia, reloj (1888), fuente (1886) | https://es.wikipedia.org/wiki/Mineral_del_Chico | Leído directamente |
| Huichapan | Pueblo Mágico el 6/10/2012; Valle del Mezquital; 2109 m; Museo de Arqueología e Historia | https://es.wikipedia.org/wiki/Huichapan | Leído directamente |
| Huichapan | El Chapitel y el primer Grito conmemorado en 1812; Capilla del Calvario (barroca, s. XVIII) | https://www.unotv.com/turismo/huichapan-hidalgo-construcciones-virreinales-en-este-pueblo-magico/ y https://www.mexicodesconocido.com.mx/huichapan-hidalgo-pueblos-magicos-mexico.html | Solo vía buscador |
| Tecozautla | Pueblo Mágico el 26/09/2015; toponimia; fray Juan de Sanabria (~1535); templo de Santiago Apóstol (1690–1700); Reloj Monumental (1910); fiesta del 25 de julio | https://es.wikipedia.org/wiki/Tecozautla | Leído directamente |
| Zimapán | Pueblo Mágico el 11/10/2018; ubicación entre Eje Neovolcánico y Sierra Madre Oriental | https://es.wikipedia.org/wiki/Zimap%C3%A1n | Leído directamente |
| Zimapán | Real de minas; Parroquia de San Juan Bautista (cantera rosa, barroca); Presa Zimapán; P. N. Los Mármoles; feria del 24 de junio | https://www.unotv.com/turismo/zimapan-hidalgo-el-pueblo-magico-de-la-sierra-gorda-en-donde-los-deportes-extremos-reinan/ | Solo vía buscador |
| Zempoala | Pueblo Mágico el 1/12/2020; acueducto (1555–1572, ~48 km, Patrimonio de la Humanidad 2015); Convento de Todos los Santos; **maguey, pulque y haciendas en los Llanos de Apan (s. XVIII–XIX)** | https://es.wikipedia.org/wiki/Zempoala_(Hidalgo) | Leído directamente |
| Acaxochitlán | Toponimia; historia prehispánica; parroquia (1568); reloj art déco (1932); capilla de Guadalupe (1909); fiestas de mayo y agosto | https://es.wikipedia.org/wiki/Acaxochitl%C3%A1n | Leído directamente |
| Acaxochitlán y Metztitlán | Nombrados Pueblos Mágicos en 2023 | https://www.milenio.com/sociedad/acaxochitlan-y-metztitlan-nuevos-pueblos-magicos-de-hidalgo | Solo vía buscador |
| Metztitlán | Toponimia; Reserva de la Biósfera (27/11/2000); conventos agustinos; La Tercena | https://es.wikipedia.org/wiki/Metztitl%C3%A1n | Leído directamente |

## Lo que NO se pudo verificar (y por eso NO está en el app)

1. **Pulquerías concretas** (nombres, direcciones, horarios) en cualquiera de los 9 pueblos: no se encontró una fuente confiable. No se menciona ninguna.
2. **Tradición del pulque** en Huasca, Real del Monte, Mineral del Chico, Huichapan, Tecozautla, Zimapán, Acaxochitlán y Metztitlán: las fuentes leídas no lo mencionan. Solo Zempoala tiene esa sección con datos.
3. **Haciendas visitables hoy** y sus horarios/precios: no verificado. En Huasca solo se dice que los edificios de Santa María Regla y San Miguel Regla se convirtieron en hoteles a finales del siglo XX (según Wikipedia).
4. **Documento oficial de SECTUR** con la fecha de nombramiento de cada pueblo: no se consultó (el sitio oficial no se leyó). Los años salen de Wikipedia y de prensa.
5. Las páginas «Municipio de Huichapan» y «Municipio de Zimapán» de Wikipedia **no se pudieron descargar** (Wikipedia limitó las descargas, error 429). Por eso esos dos pueblos tienen menos texto.
6. **Fotos**: no se descargó ninguna imagen con licencia libre (Wikimedia Commons no era accesible desde el entorno). En su lugar, el app usa **ilustraciones propias** dibujadas en código y lo dice en pantalla.

## Licencia de los textos

Los resúmenes se basan en artículos de Wikipedia en español, publicados bajo
[CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/deed.es). Por eso el app da crédito a Wikipedia
y enlaza cada artículo. Si copias textos literales de Wikipedia, tu texto también debe quedar bajo CC BY-SA 4.0.

> O **código** do app está sob a licença MIT (arquivo `LICENSE`). A licença MIT **não** se aplica aos textos
> baseados na Wikipedia: esses continuam sob CC BY-SA 4.0, com crédito à Wikipedia.
