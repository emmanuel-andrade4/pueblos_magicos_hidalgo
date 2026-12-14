package com.pueblosmagicoshidalgo.guia.data

/**
 * Datos pre-cargados en la base de datos local (Room) la primera vez que se abre el app.
 *
 * REGLAS DE ESTOS DATOS (ver docs/FUENTES.md):
 *  - Solo hechos que aparecen en las fuentes listadas en cada pueblo. Nada inventado.
 *  - Sin horarios, precios, teléfonos ni direcciones: cambian seguido y no se verificaron.
 *  - "haciendasPulque" es null cuando no se encontró una fuente confiable.
 *  - Los textos de Wikipedia se resumieron con palabras propias (licencia CC BY-SA 4.0).
 */
object DatosPueblos {

    private const val WIKI = "https://es.wikipedia.org/wiki/"

    val pueblos: List<Pueblo> = listOf(
        Pueblo(
            id = 1,
            nombre = "Huasca de Ocampo",
            anioNombramiento = "2001",
            historia = "Su nombre original, Huascazaloya, viene del náhuatl y se traduce como \"lugar de regocijo o alegría\"; " +
                "\"de Ocampo\" honra a Melchor Ocampo. El pueblo se formó entre 1760 y 1780 junto con la actividad minera " +
                "impulsada por Pedro Romero de Terreros, primer conde de Regla. El 5 de octubre de 2001 fue el primer pueblo " +
                "de México en entrar al programa federal Pueblos Mágicos.",
            atracciones = """
                Parroquia de San Juan Bautista, fundada en el siglo XVI por agustinos de Atotonilco el Grande
                Antiguas haciendas de Santa María Regla y San Miguel Regla
                Fiesta de San Juan Bautista cada 24 de junio
            """.trimIndent(),
            haciendasPulque = "Pedro Romero de Terreros fundó cuatro haciendas mineras; las más grandes fueron San Miguel Regla " +
                "y Santa María Regla. A finales del siglo XX sus edificios principales se convirtieron en hoteles. " +
                "La Hacienda San Antonio Regla quedó casi bajo el agua por una presa. " +
                "No encontramos una fuente confiable sobre pulquerías en Huasca, así que no las mencionamos.",
            fuentes = "${WIKI}Huasca_de_Ocampo",
            colorIlustracion = 0,
        ),
        Pueblo(
            id = 2,
            nombre = "Real del Monte",
            anioNombramiento = "2004",
            historia = "Su nombre oficial es Mineral del Monte. Es famoso por sus minas de plata, trabajadas en el siglo XVIII por " +
                "Pedro Romero de Terreros. En 1766 sus mineros hicieron una huelga que se considera el primer antecedente " +
                "de huelga en México. Desde 1824 llegaron mineros de Cornualles (Inglaterra), que trajeron máquinas de vapor, " +
                "el fútbol y los pastes; por eso le dicen \"el pequeño Cornualles\".",
            atracciones = """
                Museo de Sitio Mina de Acosta (recorrido por un socavón)
                Panteón Inglés (1851), con tumbas orientadas hacia Inglaterra
                Parroquia de Nuestra Señora del Rosario
                Museo del Paste
                Festival del Paste, en octubre
            """.trimIndent(),
            haciendasPulque = null,
            fuentes = """
                ${WIKI}Mineral_del_Monte
                https://www.unotv.com/turismo/pueblo-magico-de-real-del-monte-hidalgo-pueblo-minero-con-toque-ingles-y-cuna-del-futbol/
            """.trimIndent(),
            colorIlustracion = 1,
        ),
        Pueblo(
            id = 3,
            nombre = "Mineral del Chico",
            anioNombramiento = "2011",
            historia = "El pueblo nació en 1565, trece años después del primer hallazgo de minerales en la zona. Primero se llamó " +
                "Atotonilco el Chico y luego Real del Chico; en 1824 tomó el nombre de Mineral del Chico. Fue elevado a " +
                "municipio el 16 de enero de 1869, un día después de que se creara el estado de Hidalgo. Está en la Sierra " +
                "de Pachuca, a 2358 metros sobre el nivel del mar.",
            atracciones = """
                Parroquia de la Purísima Concepción (fiesta patronal el 8 de diciembre)
                Reloj público de 1888 junto a la parroquia
                Fuente del pueblo, de 1886
                Parque Nacional El Chico, en la Sierra de Pachuca
            """.trimIndent(),
            haciendasPulque = null,
            fuentes = "${WIKI}Mineral_del_Chico",
            colorIlustracion = 2,
        ),
        Pueblo(
            id = 4,
            nombre = "Huichapan",
            anioNombramiento = "2012",
            historia = "Huichapan está en el Valle del Mezquital, a 2109 metros sobre el nivel del mar, y fue nombrado Pueblo " +
                "Mágico el 6 de octubre de 2012. Las guías turísticas lo relacionan con la primera conmemoración del Grito de " +
                "Independencia, celebrada en 1812 desde el balcón de la casa conocida como El Chapitel.",
            atracciones = """
                El Chapitel, casa con balcón en la plaza principal
                Capilla del Calvario, templo barroco del siglo XVIII
                Museo de Arqueología e Historia de Huichapan
            """.trimIndent(),
            haciendasPulque = null,
            fuentes = """
                ${WIKI}Huichapan
                https://www.unotv.com/turismo/huichapan-hidalgo-construcciones-virreinales-en-este-pueblo-magico/
                https://www.mexicodesconocido.com.mx/huichapan-hidalgo-pueblos-magicos-mexico.html
            """.trimIndent(),
            colorIlustracion = 3,
        ),
        Pueblo(
            id = 5,
            nombre = "Tecozautla",
            anioNombramiento = "2015",
            historia = "Su nombre viene del náhuatl y significa \"lugar donde abunda la tierra amarilla\". Hacia 1535 llegó el " +
                "misionero franciscano fray Juan de Sanabria, que fundó el primer convento. Fue nombrado Pueblo Mágico el " +
                "26 de septiembre de 2015. Está en el Valle del Mezquital, con clima semiseco.",
            atracciones = """
                Templo y ex convento de Santiago Apóstol (construido entre 1690 y 1700)
                Reloj Monumental, inaugurado el 15 de septiembre de 1910
                Feria de la Fruta, el 25 de julio, en honor a Santiago Apóstol
            """.trimIndent(),
            haciendasPulque = null,
            fuentes = "${WIKI}Tecozautla",
            colorIlustracion = 4,
        ),
        Pueblo(
            id = 6,
            nombre = "Zimapán",
            anioNombramiento = "2018",
            historia = "Zimapán fue declarado Pueblo Mágico el 11 de octubre de 2018. Está entre el Eje Neovolcánico y la Sierra " +
                "Madre Oriental, en la región de la Sierra Gorda, y antiguamente fue un real de minas.",
            atracciones = """
                Parroquia de San Juan Bautista, de cantera rosa y estilo barroco
                Presa Zimapán
                Parque Nacional Los Mármoles
                Feria de San Juan Bautista, el 24 de junio
            """.trimIndent(),
            haciendasPulque = null,
            fuentes = """
                ${WIKI}Zimap%C3%A1n
                https://www.unotv.com/turismo/zimapan-hidalgo-el-pueblo-magico-de-la-sierra-gorda-en-donde-los-deportes-extremos-reinan/
            """.trimIndent(),
            colorIlustracion = 5,
        ),
        Pueblo(
            id = 7,
            nombre = "Zempoala",
            anioNombramiento = "2020",
            historia = "La región estuvo habitada desde el periodo Preclásico. En el siglo XVI la evangelizaron primero los " +
                "agustinos y después los franciscanos. Entre 1555 y 1572 se construyó el Acueducto del Padre Tembleque, de " +
                "unos 48 km, que llevaba agua del cerro del Tecajete a Zempoala y Otumba; en 2015 fue declarado Patrimonio " +
                "de la Humanidad. Fue declarado Pueblo Mágico el 1 de diciembre de 2020.",
            atracciones = """
                Sistema hidráulico del Acueducto del Padre Tembleque (Patrimonio de la Humanidad)
                Convento de Todos los Santos (iglesia y convento construidos entre 1570 y 1585)
            """.trimIndent(),
            haciendasPulque = "Zempoala está en los Llanos de Apan. En el siglo XVIII la región se especializó en el cultivo de " +
                "maguey y la producción de pulque, y a finales de ese siglo ya tenía haciendas y ranchos dedicados a ello. " +
                "En el siglo XIX el ferrocarril ayudó a llevar el pulque a otros mercados y las haciendas crecieron.",
            fuentes = "${WIKI}Zempoala_(Hidalgo)",
            colorIlustracion = 6,
        ),
        Pueblo(
            id = 8,
            nombre = "Acaxochitlán",
            anioNombramiento = "2023",
            historia = "Su nombre viene del náhuatl y se traduce como \"lugar donde abunda la flor de caña\". La zona formó parte " +
                "del estado de Tula y después fue dominada por Jaltocan, Tenochtitlán y Texcoco. En 1568 se fundó la parroquia " +
                "dedicada a Santa María de la Asunción. Está en la sierra de Tenango, a 69 km de Pachuca.",
            atracciones = """
                Reloj Monumental de estilo art déco (1932)
                Parroquia de Santa María de la Asunción
                Capilla de Nuestra Señora de Guadalupe (1909), de estilo neogótico
                Fiesta del Señor del Colateral, en mayo
                Feria de la Manzana y la Flor, en agosto
            """.trimIndent(),
            haciendasPulque = null,
            fuentes = """
                ${WIKI}Acaxochitl%C3%A1n
                https://www.milenio.com/sociedad/acaxochitlan-y-metztitlan-nuevos-pueblos-magicos-de-hidalgo
            """.trimIndent(),
            colorIlustracion = 7,
        ),
        Pueblo(
            id = 9,
            nombre = "Metztitlán",
            anioNombramiento = "2023",
            historia = "Su nombre viene del náhuatl y significa \"lugar de luna\". Se encuentra dentro de la Barranca de " +
                "Metztitlán, decretada Reserva de la Biósfera el 27 de noviembre de 2000. Su antiguo convento La Comunidad, " +
                "iniciado según la tradición en 1537, es una de las primeras construcciones de la orden agustina en Hidalgo.",
            atracciones = """
                Convento de los Santos Reyes, del siglo XVI, de estilo plateresco
                Antiguo convento La Comunidad
                La Tercena, ejemplo de arquitectura civil del siglo XVI con murales
                Reserva de la Biósfera Barranca de Metztitlán
            """.trimIndent(),
            haciendasPulque = null,
            fuentes = """
                ${WIKI}Metztitl%C3%A1n
                https://www.milenio.com/sociedad/acaxochitlan-y-metztitlan-nuevos-pueblos-magicos-de-hidalgo
            """.trimIndent(),
            colorIlustracion = 8,
        ),
    )
}
