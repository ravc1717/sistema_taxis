// ======================================================
// TAXI EXPRESS SV
// solicitar.js
// ======================================================

// ======================================================
// MAPA
// ======================================================

let map = L.map("map").setView(
    [13.6929, -89.2182],
    13
);

L.tileLayer(
    "https://tile.openstreetmap.org/{z}/{x}/{y}.png",
    {
        maxZoom: 19,
        attribution: "© OpenStreetMap"
    }
).addTo(map);


// ======================================================
// ICONOS
// ======================================================

const iconCliente = L.icon({
    iconUrl:
        "https://cdn-icons-png.flaticon.com/512/684/684908.png",

    iconSize: [42, 42],
    iconAnchor: [21, 42]
});


const iconDestino = L.icon({
    iconUrl:
        "https://cdn-icons-png.flaticon.com/512/854/854878.png",

    iconSize: [42, 42],
    iconAnchor: [21, 42]
});


const iconTaxi = L.icon({
    iconUrl:
        "https://cdn-icons-png.flaticon.com/512/3097/3097180.png",

    iconSize: [45, 45],
    iconAnchor: [22, 45]
});


// ======================================================
// VARIABLES
// ======================================================

let marcadorOrigen = null;
let marcadorDestino = null;
let marcadorTaxi = null;

let lineaRuta = null;

let origenSeleccionado = null;
let destinoSeleccionado = null;


// ======================================================
// ELEMENTOS HTML
// ======================================================

const origenInput =
    document.getElementById("origen");

const destinoInput =
    document.getElementById("destino");

const listaOrigen =
    document.getElementById("listaOrigen");

const listaDestino =
    document.getElementById("listaDestino");

const btnUbicacion =
    document.getElementById("btnUbicacion");

const btnRuta =
    document.getElementById("btnRuta");

const formSolicitud =
    document.getElementById("formSolicitud");


// ======================================================
// OBTENER UBICACIÓN GPS
// ======================================================

btnUbicacion.addEventListener(
    "click",
    obtenerGPS
);


function obtenerGPS() {

    if (!navigator.geolocation) {

        alert(
            "Tu navegador no permite obtener la ubicación."
        );

        return;
    }


    btnUbicacion.disabled = true;

    btnUbicacion.innerText =
        "📍 Obteniendo ubicación...";


    navigator.geolocation.getCurrentPosition(

        function (pos) {

            const lat =
                pos.coords.latitude;

            const lng =
                pos.coords.longitude;


            origenSeleccionado = [
                lat,
                lng
            ];


            document.getElementById(
                "clienteLat"
            ).value = lat;


            document.getElementById(
                "clienteLng"
            ).value = lng;


            origenInput.value =
                "Mi ubicación actual";


            // Eliminar marcador anterior

            if (marcadorOrigen) {

                map.removeLayer(
                    marcadorOrigen
                );
            }


            // Crear marcador

            marcadorOrigen =
                L.marker(
                    [lat, lng],
                    {
                        icon: iconCliente
                    }
                )
                .addTo(map)
                .bindPopup(
                    "📍 Ubicación del cliente"
                );


            marcadorOrigen.openPopup();


            map.setView(
                [lat, lng],
                16
            );


            btnUbicacion.disabled = false;

            btnUbicacion.innerText =
                "📍 Obtener ubicación";


        },

        function (error) {

            console.error(
                "Error GPS:",
                error
            );


            alert(
                "No se pudo obtener tu ubicación. " +
                "Verifica que el navegador tenga permisos de ubicación."
            );


            btnUbicacion.disabled = false;

            btnUbicacion.innerText =
                "📍 Obtener ubicación";
        },

        {
            enableHighAccuracy: true,
            timeout: 15000,
            maximumAge: 0
        }
    );
}


// ======================================================
// BUSCAR ORIGEN
// ======================================================

origenInput.addEventListener(
    "input",
    function () {

        // Si el usuario modifica el texto,
        // dejamos de usar las coordenadas anteriores.

        origenSeleccionado = null;


        buscarLugar(
            this.value,
            "listaOrigen",
            "origen"
        );
    }
);


// ======================================================
// BUSCAR DESTINO
// ======================================================

destinoInput.addEventListener(
    "input",
    function () {

        destinoSeleccionado = null;


        buscarLugar(
            this.value,
            "listaDestino",
            "destino"
        );
    }
);


// ======================================================
// BUSCAR LUGAR CON NOMINATIM
// ======================================================

async function buscarLugar(
    texto,
    lista,
    campo
) {

    const contenedor =
        document.getElementById(lista);


    if (texto.trim().length < 3) {

        contenedor.innerHTML = "";

        contenedor.style.display =
            "none";

        return;
    }


    try {

        const url =
            "https://nominatim.openstreetmap.org/search" +
            "?format=jsonv2" +
            "&limit=5" +
            "&countrycodes=sv" +
            "&q=" +
            encodeURIComponent(
                texto + ", El Salvador"
            );


        const respuesta =
            await fetch(url);


        if (!respuesta.ok) {

            throw new Error(
                "Error consultando Nominatim"
            );
        }


        const datos =
            await respuesta.json();


        contenedor.innerHTML = "";


        if (datos.length === 0) {

            contenedor.innerHTML =
                "<div>No se encontraron lugares</div>";

            contenedor.style.display =
                "block";

            return;
        }


        datos.forEach(
            function (item) {

                const div =
                    document.createElement(
                        "div"
                    );


                div.textContent =
                    item.display_name;


                div.addEventListener(
                    "click",
                    function () {

                        const lat =
                            parseFloat(item.lat);

                        const lng =
                            parseFloat(item.lon);


                        document.getElementById(
                            campo
                        ).value =
                            item.display_name;


                        if (
                            campo === "origen"
                        ) {

                            origenSeleccionado = [
                                lat,
                                lng
                            ];

                            document.getElementById(
                                "clienteLat"
                            ).value = lat;

                            document.getElementById(
                                "clienteLng"
                            ).value = lng;


                        } else {

                            destinoSeleccionado = [
                                lat,
                                lng
                            ];

                            document.getElementById(
                                "destinoLat"
                            ).value = lat;

                            document.getElementById(
                                "destinoLng"
                            ).value = lng;
                        }


                        contenedor.style.display =
                            "none";
                    }
                );


                contenedor.appendChild(div);
            }
        );


        contenedor.style.display =
            "block";


    } catch (error) {

        console.error(
            "Error buscando lugar:",
            error
        );

        contenedor.innerHTML =
            "<div>Error buscando ubicación</div>";

        contenedor.style.display =
            "block";
    }
}


// ======================================================
// GEOCODIFICAR AUTOMÁTICAMENTE
// ======================================================

async function obtenerCoordenadas(texto) {

    const url =
        "https://nominatim.openstreetmap.org/search" +
        "?format=jsonv2" +
        "&limit=1" +
        "&countrycodes=sv" +
        "&q=" +
        encodeURIComponent(
            texto + ", El Salvador"
        );


    const respuesta =
        await fetch(url);


    if (!respuesta.ok) {

        throw new Error(
            "No se pudo consultar la ubicación."
        );
    }


    const datos =
        await respuesta.json();


    if (
        !datos ||
        datos.length === 0
    ) {

        return null;
    }


    return [
        parseFloat(datos[0].lat),
        parseFloat(datos[0].lon)
    ];
}


// ======================================================
// CALCULAR RUTA
// ======================================================

btnRuta.addEventListener(
    "click",
    calcularRuta
);


async function calcularRuta() {

    const textoOrigen =
        origenInput.value.trim();

    const textoDestino =
        destinoInput.value.trim();


    if (!textoOrigen) {

        alert(
            "Escriba el lugar de origen."
        );

        origenInput.focus();

        return;
    }


    if (!textoDestino) {

        alert(
            "Escriba el lugar de destino."
        );

        destinoInput.focus();

        return;
    }


    // ==================================================
    // OBTENER COORDENADAS DEL ORIGEN
    // ==================================================

    btnRuta.disabled = true;

    btnRuta.innerText =
        "🗺️ Calculando...";


    try {

        if (!origenSeleccionado) {

            origenSeleccionado =
                await obtenerCoordenadas(
                    textoOrigen
                );


            if (!origenSeleccionado) {

                alert(
                    "No se encontró el origen: " +
                    textoOrigen
                );

                return;
            }
        }


        // ==================================================
        // OBTENER COORDENADAS DEL DESTINO
        // ==================================================

        if (!destinoSeleccionado) {

            destinoSeleccionado =
                await obtenerCoordenadas(
                    textoDestino
                );


            if (!destinoSeleccionado) {

                alert(
                    "No se encontró el destino: " +
                    textoDestino
                );

                return;
            }
        }


        // ==================================================
        // GUARDAR COORDENADAS
        // ==================================================

        document.getElementById(
            "clienteLat"
        ).value =
            origenSeleccionado[0];


        document.getElementById(
            "clienteLng"
        ).value =
            origenSeleccionado[1];


        document.getElementById(
            "destinoLat"
        ).value =
            destinoSeleccionado[0];


        document.getElementById(
            "destinoLng"
        ).value =
            destinoSeleccionado[1];


        // ==================================================
        // SOLICITAR RUTA A OSRM
        // ==================================================

        const latOrigen =
            origenSeleccionado[0];

        const lngOrigen =
            origenSeleccionado[1];


        const latDestino =
            destinoSeleccionado[0];

        const lngDestino =
            destinoSeleccionado[1];


        const urlRuta =
            "https://router.project-osrm.org/route/v1/driving/" +
            lngOrigen +
            "," +
            latOrigen +
            ";" +
            lngDestino +
            "," +
            latDestino +
            "?overview=full&geometries=geojson";


        const respuestaRuta =
            await fetch(urlRuta);


        if (!respuestaRuta.ok) {

            throw new Error(
                "No se pudo obtener la ruta."
            );
        }


        const datosRuta =
            await respuestaRuta.json();


        if (
            datosRuta.code !== "Ok" ||
            !datosRuta.routes ||
            datosRuta.routes.length === 0
        ) {

            throw new Error(
                "No existe una ruta disponible."
            );
        }


        const ruta =
            datosRuta.routes[0];


        // ==================================================
        // DISTANCIA
        // ==================================================

        const distanciaKm =
            ruta.distance / 1000;


        document.getElementById(
            "distancia"
        ).innerText =
            distanciaKm.toFixed(2) +
            " km";


        // ==================================================
        // TIEMPO
        // ==================================================

        const minutos =
            Math.round(
                ruta.duration / 60
            );


        document.getElementById(
            "tiempo"
        ).innerText =
            minutos +
            " min";


        // ==================================================
        // DIBUJAR RUTA
        // ==================================================

        if (lineaRuta) {

            map.removeLayer(
                lineaRuta
            );
        }


        const coordenadasRuta =
            ruta.geometry.coordinates.map(
                function (coordenada) {

                    return [
                        coordenada[1],
                        coordenada[0]
                    ];
                }
            );


        lineaRuta =
            L.polyline(
                coordenadasRuta,
                {
                    weight: 6
                }
            ).addTo(map);


        // ==================================================
        // MARCADORES
        // ==================================================

        crearMarcadores();


        // ==================================================
        // AJUSTAR MAPA
        // ==================================================

        map.fitBounds(
            lineaRuta.getBounds(),
            {
                padding: [30, 30]
            }
        );


        // ==================================================
        // ESTADO
        // ==================================================

        document.getElementById(
            "estado"
        ).innerText =
            "🚕 Ruta calculada";


        // ==================================================
        // SIMULAR MOVIMIENTO DEL TAXI
        // ==================================================

        moverTaxi(
            coordenadasRuta
        );


    } catch (error) {

        console.error(
            "ERROR CALCULANDO RUTA:",
            error
        );


        alert(
            "No se pudo calcular la ruta.\n\n" +
            "Verifique las direcciones e inténtelo nuevamente."
        );


    } finally {

        btnRuta.disabled = false;

        btnRuta.innerText =
            "🗺️ Calcular ruta";
    }
}


// ======================================================
// CREAR MARCADORES
// ======================================================

function crearMarcadores() {

    // ORIGEN

    if (marcadorOrigen) {

        map.removeLayer(
            marcadorOrigen
        );
    }


    marcadorOrigen =
        L.marker(
            origenSeleccionado,
            {
                icon: iconCliente
            }
        )
        .addTo(map)
        .bindPopup(
            "📍 Origen / Cliente"
        );


    // DESTINO

    if (marcadorDestino) {

        map.removeLayer(
            marcadorDestino
        );
    }


    marcadorDestino =
        L.marker(
            destinoSeleccionado,
            {
                icon: iconDestino
            }
        )
        .addTo(map)
        .bindPopup(
            "🏁 Destino"
        );


    // TAXI

    if (marcadorTaxi) {

        map.removeLayer(
            marcadorTaxi
        );
    }


    marcadorTaxi =
        L.marker(
            origenSeleccionado,
            {
                icon: iconTaxi
            }
        )
        .addTo(map)
        .bindPopup(
            "🚕 Taxi"
        );
}


// ======================================================
// MOVIMIENTO DEL TAXI
// ======================================================

function moverTaxi(
    coordenadas
) {

    if (!marcadorTaxi) {

        return;
    }


    let i = 0;


    document.getElementById(
        "estado"
    ).innerText =
        "🚕 Taxi en camino";


    // Cancelar cualquier movimiento anterior

    if (
        window.movimientoTaxi
    ) {

        clearInterval(
            window.movimientoTaxi
        );
    }


    window.movimientoTaxi =
        setInterval(
            function () {

                if (
                    i >= coordenadas.length
                ) {

                    clearInterval(
                        window.movimientoTaxi
                    );


                    document.getElementById(
                        "estado"
                    ).innerText =
                        "🏁 Ruta completada";


                    return;
                }


                marcadorTaxi.setLatLng(
                    coordenadas[i]
                );


                i++;

            },
            300
        );
}


// ======================================================
// ENVIAR FORMULARIO
// ======================================================

formSolicitud.addEventListener(
    "submit",
    function (event) {

        // Si todavía no hay coordenadas,
        // no permitimos enviar.

        if (
            !origenSeleccionado ||
            !destinoSeleccionado
        ) {

            event.preventDefault();


            alert(
                "Primero debe calcular la ruta."
            );


            return;
        }


        // Guardar origen

        document.getElementById(
            "clienteLat"
        ).value =
            origenSeleccionado[0];


        document.getElementById(
            "clienteLng"
        ).value =
            origenSeleccionado[1];


        // Guardar destino

        document.getElementById(
            "destinoLat"
        ).value =
            destinoSeleccionado[0];


        document.getElementById(
            "destinoLng"
        ).value =
            destinoSeleccionado[1];
    }
);


// ======================================================
// CERRAR SUGERENCIAS AL HACER CLICK AFUERA
// ======================================================

document.addEventListener(
    "click",
    function (event) {

        if (
            !origenInput.contains(event.target) &&
            !listaOrigen.contains(event.target)
        ) {

            listaOrigen.style.display =
                "none";
        }


        if (
            !destinoInput.contains(event.target) &&
            !listaDestino.contains(event.target)
        ) {

            listaDestino.style.display =
                "none";
        }
    }
);