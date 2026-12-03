package com.cuvalles.motohelp.datos.repositorio

import com.cuvalles.motohelp.datos.local.EntidadComentario
import com.cuvalles.motohelp.datos.local.EntidadMantenimiento
import com.cuvalles.motohelp.datos.local.EntidadMotocicleta
import com.cuvalles.motohelp.datos.local.EntidadPerfilUsuario
import com.cuvalles.motohelp.datos.local.EntidadPublicacion
import com.cuvalles.motohelp.modelo.ModeloRefaccion
import com.cuvalles.motohelp.modelo.ModeloRuta
import com.cuvalles.motohelp.modelo.ModeloTaller

object DatosIniciales {

    val perfilPorDefecto = EntidadPerfilUsuario(
        id = 1,
        nombre = "Miguel Berumen",
        correo = "miguel.rider@motohelp.mx",
        ciudad = "Ameca, Jalisco",
        telefonoPersonal = "3751002233",
        nombreContactoEmergencia = "Carlos Berumen (Tío)",
        telefonoContactoEmergencia = "3751084455",
        sesionIniciada = true
    )

    val motocicletaPorDefecto = EntidadMotocicleta(
        id = 1,
        marca = "Honda",
        modelo = "XR 190L",
        anio = 2023,
        cilindrada = 184,
        kilometrajeActual = 11450,
        kilometrajeProximoServicio = 12000,
        notas = "Uso diario urbano y terracería ligera. Presión recomendada 25/29 PSI."
    )

    val mantenimientosIniciales = listOf(
        EntidadMantenimiento(
            tipoServicio = "Cambio de aceite y filtro",
            descripcion = "Aceite semisintético 10W-30 Motul 5100 y limpieza de cedazo",
            fecha = "15/10/2026",
            kilometraje = 9000,
            costo = 480.0
        ),
        EntidadMantenimiento(
            tipoServicio = "Ajuste y lubricación de cadena",
            descripcion = "Tensión de kit de arrastre y limpieza con desengrasante",
            fecha = "04/11/2026",
            kilometraje = 10500,
            costo = 150.0
        )
    )

    val listaTalleres = listOf(
        ModeloTaller(
            id = "taller_1",
            nombre = "MotoServicio Los Valles",
            descripcion = "Taller especializado en mantenimiento preventivo, afinación mayor y reparación de motor para motos doble propósito y trabajo.",
            direccion = "Av. Patria 245, Col. Centro, Ameca, Jal.",
            telefono = "3757581020",
            horario = "Lun - Sáb: 9:00 AM - 7:00 PM",
            especialidad = "Mecánica General",
            servicios = listOf("Afinación", "Cambio de aceite", "Ajuste de válvulas", "Frenos", "Kit de arrastre"),
            calificacion = 4.9,
            latitud = 20.5469,
            longitud = -104.0451
        ),
        ModeloTaller(
            id = "taller_2",
            nombre = "ElectroMoto & Diagnóstico Pro",
            descripcion = "Especialistas en sistema eléctrico, estatores, reguladores, encendido electrónico y escaneo de inyección.",
            direccion = "Calle Juárez 118, Ameca, Jal.",
            telefono = "3757583344",
            horario = "Lun - Vie: 9:30 AM - 6:30 PM",
            especialidad = "Sistema Eléctrico",
            servicios = listOf("Diagnóstico eléctrico", "Baterías", "Iluminación LED", "Estatores", "Inyección"),
            calificacion = 4.7,
            latitud = 20.5482,
            longitud = -104.0428
        ),
        ModeloTaller(
            id = "taller_3",
            nombre = "Vulcanizadora y Llantas El Biker",
            descripcion = "Reparación rápida de ponchaduras, montaje y balanceo de llantas deportivas, urbanas y doble propósito.",
            direccion = "Carretera Guadalajara - Ameca Km 68",
            telefono = "3751029988",
            horario = "Lun - Dom: 8:00 AM - 9:00 PM",
            especialidad = "Llantas y Frenos",
            servicios = listOf("Parcheo urgente", "Cambio de cámara", "Balanceo", "Balatas", "Líquido de frenos"),
            calificacion = 4.8,
            latitud = 20.5510,
            longitud = -104.0315
        ),
        ModeloTaller(
            id = "taller_4",
            nombre = "Suspensiones y Rendimiento Off-Road",
            descripcion = "Mantenimiento de barras telescópicas, monoshock, retenes y preparación para rutas de montaña y terracería.",
            direccion = "Blvd. Francisco I. Madero 510, Ameca, Jal.",
            telefono = "3757587712",
            horario = "Mar - Sáb: 10:00 AM - 7:00 PM",
            especialidad = "Suspensiones",
            servicios = listOf("Cambio de retenes", "Aceite de barras", "Monoshock", "Enderezado de rines"),
            calificacion = 4.9,
            latitud = 20.5425,
            longitud = -104.0490
        )
    )

    val listaRutas = listOf(
        ModeloRuta(
            id = "ruta_1",
            nombre = "Ruta Mirador de la Sierra de Quila",
            descripcion = "Recorrido escénico con curvas técnicas, bosque de pino y miradores panorámicos ideales para rodar en grupo.",
            distanciaKm = "64 km",
            duracionEstimada = "1 h 25 min",
            dificultad = "Intermedia",
            puntoSalida = "Plaza Principal de Ameca",
            destino = "Mirador Sierra de Quila, Tecolotlán",
            puntosInteres = listOf("Curvas de La Laja", "Mirador El Cielo", "Zona de cabañas y café"),
            latitudDestino = 20.3052,
            longitudDestino = -104.0189
        ),
        ModeloRuta(
            id = "ruta_2",
            nombre = "Circuito Presa de la Vega - Teuchitlán",
            descripcion = "Ruta relajada bordeando la presa con excelente asfalto y paradas gastronómicas tradicionales.",
            distanciaKm = "38 km",
            duracionEstimada = "45 min",
            dificultad = "Fácil",
            puntoSalida = "Salida Norte Ameca",
            destino = "Malecón Presa de la Vega, Teuchitlán",
            puntosInteres = listOf("Malecón de la presa", "Zona arqueológica Guachimontones", "Restaurantes locales"),
            latitudDestino = 20.6854,
            longitudDestino = -103.8482
        ),
        ModeloRuta(
            id = "ruta_3",
            nombre = "Travesía Bosque La Primavera - Talpa",
            descripcion = "Ruta de largo aliento para motos doble propósito y touring con tramos de montaña y neblina matutina.",
            distanciaKm = "142 km",
            duracionEstimada = "2 h 50 min",
            dificultad = "Avanzada",
            puntoSalida = "Crucero Ameca - Mascota",
            destino = "Centro Histórico de Mascota, Jal.",
            puntosInteres = listOf("Mirador El Espinazo", "Laguna de Juanacatlán", "Mirador de la Cruz"),
            latitudDestino = 20.5256,
            longitudDestino = -104.7885
        ),
        ModeloRuta(
            id = "ruta_4",
            nombre = "Ruta Nocturna Urbano - CUValles",
            descripcion = "Trayecto corto y seguro ideal para probar iluminación, rodar entre semana y convivir con bikers locales.",
            distanciaKm = "22 km",
            duracionEstimada = "25 min",
            dificultad = "Fácil",
            puntoSalida = "Centro Universitario de los Valles",
            destino = "Parque Central de Ameca",
            puntosInteres = listOf("Recta CUValles", "Mirador entrada Ameca", "Zona de cafeterías"),
            latitudDestino = 20.5469,
            longitudDestino = -104.0451
        )
    )

    val listaRefacciones = listOf(
        ModeloRefaccion(
            id = "ref_1",
            nombre = "Casco Integral Certificado DOT / ECE",
            descripcion = "Casco aerodinámico con visor antirrayaduras, ventilación frontal superior y acolchado desmontable lavable.",
            precio = 2450.0,
            categoria = "Cascos",
            marca = "LS2 Rapid",
            vendedor = "MotoEquipamiento Jalisco",
            telefonoVendedor = "3751011122",
            disponible = true
        ),
        ModeloRefaccion(
            id = "ref_2",
            nombre = "Aceite Motul 5100 10W-30 4T (1 Litro)",
            descripcion = "Lubricante Technosynthese reforzado con ésteres para protección óptima de motor y caja de velocidades.",
            precio = 295.0,
            categoria = "Aceites",
            marca = "Motul",
            vendedor = "Refaccionaria El Pistón",
            telefonoVendedor = "3751023344",
            disponible = true
        ),
        ModeloRefaccion(
            id = "ref_3",
            nombre = "Llanta Doble Propósito 110/90-17",
            descripcion = "Excelente agarre en asfalto seco, mojado y caminos de terracería con alta durabilidad.",
            precio = 1380.0,
            categoria = "Llantas",
            marca = "Pirelli MT60",
            vendedor = "Llantas y Rines Biker",
            telefonoVendedor = "3751035566",
            disponible = true
        ),
        ModeloRefaccion(
            id = "ref_4",
            nombre = "Batería Gel Libre de Mantenimiento 12V 7Ah",
            descripcion = "Arranque en frío de alto rendimiento, sellada de fábrica y resistente a vibraciones.",
            precio = 690.0,
            categoria = "Baterías",
            marca = "Yuasa",
            vendedor = "ElectroMoto Pro",
            telefonoVendedor = "3751047788",
            disponible = true
        ),
        ModeloRefaccion(
            id = "ref_5",
            nombre = "Juego de Balatas Delanteras Sinterizadas",
            descripcion = "Frenado firme y progresivo con menor desgaste de disco en condiciones exigentes.",
            precio = 340.0,
            categoria = "Frenos",
            marca = "EBC Brakes",
            vendedor = "Refaccionaria El Pistón",
            telefonoVendedor = "3751023344",
            disponible = true
        ),
        ModeloRefaccion(
            id = "ref_6",
            nombre = "Exploradoras LED Auxiliares Dual Color",
            descripcion = "Luz blanca alta y ámbar para neblina con carcasa de aluminio impermeable IP67 y soporte universal.",
            precio = 850.0,
            categoria = "Accesorios",
            marca = "AuxBeam",
            vendedor = "MotoEquipamiento Jalisco",
            telefonoVendedor = "3751011122",
            disponible = true
        ),
        ModeloRefaccion(
            id = "ref_7",
            nombre = "Kit de Arrastre Reforzado Cadena O-Ring",
            descripcion = "Incluye piñón delantero, corona trasera de acero templado y cadena sellada paso 428.",
            precio = 980.0,
            categoria = "Refacciones de motor",
            marca = "DID",
            vendedor = "MotoServicio Los Valles",
            telefonoVendedor = "3757581020",
            disponible = true
        )
    )

    val publicacionesIniciales = listOf(
        EntidadPublicacion(
            autor = "Carlos Mendoza",
            motocicletaAutor = "Yamaha FZ 25",
            categoria = "Rutas y Salidas",
            contenido = "Excelente clima hoy subiendo hacia la Sierra de Quila. Tengan precaución en las primeras curvas porque hay algo de gravilla suelta después de la lluvia.",
            fecha = "Hace 2 horas",
            meGusta = 18,
            dioMeGusta = false
        ),
        EntidadPublicacion(
            autor = "Fernanda Ríos",
            motocicletaAutor = "Honda CB190R",
            categoria = "Consejos Mecánicos",
            contenido = "Tip rápido: revisen la tensión de su cadena cada 500 km si ruedan en terracería o con lluvia, alarga muchísimo la vida del kit de arrastre.",
            fecha = "Ayer",
            meGusta = 27,
            dioMeGusta = true
        ),
        EntidadPublicacion(
            autor = "Jorge Ortega",
            motocicletaAutor = "Italika DM 250",
            categoria = "Talleres Recomendados",
            contenido = "Me tocó ponchadura cerca de la carretera a Guadalajara y en Vulcanizadora El Biker me atendieron en 15 minutos y súper bien.",
            fecha = "Hace 2 días",
            meGusta = 14,
            dioMeGusta = false
        )
    )

    val comentariosIniciales = listOf(
        EntidadComentario(
            idPublicacion = 1,
            autor = "Miguel Berumen",
            texto = "Gracias por el aviso bro, justo pensábamos subir este domingo temprano.",
            fecha = "Hace 1 hora"
        ),
        EntidadComentario(
            idPublicacion = 2,
            autor = "Luis Navarro",
            texto = "Totalmente cierto, lubricar en caliente después de rodar funciona mucho mejor.",
            fecha = "Ayer"
        )
    )
}