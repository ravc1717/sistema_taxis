document.addEventListener("DOMContentLoaded", function () {

    console.log("🚖 solicitarTaxi.js FUNCIONANDO");

    // =====================================================
    // ELEMENTOS
    // =====================================================

    const origen = document.getElementById("origen");
    const destino = document.getElementById("destino");

    const distancia = document.getElementById("distancia");
    const tiempo = document.getElementById("tiempo");
    const estado = document.getElementById("estado");

    const btnRuta = document.getElementById("btnRuta");
    const btnUbicacion = document.getElementById("btnUbicacion");

    const clienteLat = document.getElementById("clienteLat");
    const clienteLng = document.getElementById("clienteLng");

    const destinoLat = document.getElementById("destinoLat");
    const destinoLng = document.getElementById("destinoLng");


    // =====================================================
    // MAPA
    // =====================================================

    const mapa = L.map("map").setView(
        [13.6929, -89.2182],
        13
    );


    L.tileLayer(
        "https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png",
        {
            maxZoom: 19,
            attribution: "© OpenStreetMap"
        }
    ).addTo(mapa);


    // =====================================================
    // VARIABLES
    // =====================================================

    let coordenadasOrigen = null;
    let coordenadasDestino = null;

    let marcadorOrigen = null;
    let marcadorDestino = null;
    let ruta = null;

    let temporizador = null;


    // =====================================================
    // ESTADO
    // =====================================================

    function mostrarEstado(texto) {

        estado.innerText = texto;

        console.log("🚕 ESTADO:", texto);
    }


    // =====================================================
    // DISTANCIA EN LÍNEA RECTA
    // =====================================================

    function calcularDistancia(lat1, lon1, lat2, lon2) {

        const R = 6371;

        const dLat =
            (lat2 - lat1) * Math.PI / 180;

        const dLon =
            (lon2 - lon1) * Math.PI / 180;


        const a =
            Math.sin(dLat / 2) *
            Math.sin(dLat / 2)
            +
            Math.cos(lat1 * Math.PI / 180) *
            Math.cos(lat2 * Math.PI / 180) *
            Math.sin(dLon / 2) *
            Math.sin(dLon / 2);


        const c =
            2 *
            Math.atan2(
                Math.sqrt(a),
                Math.sqrt(1 - a)
            );


        return R * c;
    }


    // =====================================================
    // BUSCAR UBICACIÓN
    // =====================================================

    async function buscarUbicacion(texto) {

        console.log(
            "🔎 Buscando:",
            texto
        );


        const url =
            "https://nominatim.openstreetmap.org/search" +
            "?format=json" +
            "&limit=1" +
            "&countrycodes=sv" +
            "&q=" +
            encodeURIComponent(texto);


        const respuesta =
            await fetch(url);


        if (!respuesta.ok) {

            throw new Error(
                "Nominatim respondió con error"
            );

        }


        const resultados =
            await respuesta.json();


        console.log(
            "📍 Resultado:",
            resultados
        );


        if (
            !resultados ||
            resultados.length === 0
        ) {

            return null;

        }


        return {

            lat:
                parseFloat(
                    resultados[0].lat
                ),

            lng:
                parseFloat(
                    resultados[0].lon
                )

        };
    }


    // =====================================================
    // CALCULAR RUTA
    // =====================================================

    async function calcularRuta() {

        const textoOrigen =
            origen.value.trim();

        const textoDestino =
            destino.value.trim();


        if (
            textoOrigen.length < 3 ||
            textoDestino.length < 3
        ) {

            mostrarEstado(
                "✏️ Escribe origen y destino"
            );

            return;

        }


        try {

            mostrarEstado(
                "🔎 Buscando ubicaciones..."
            );


            // ---------------------------------------------
            // ORIGEN
            // ---------------------------------------------

            const origenEncontrado =
                await buscarUbicacion(
                    textoOrigen
                );


            if (!origenEncontrado) {

                mostrarEstado(
                    "❌ No se encontró el origen"
                );

                distancia.innerText =
                    "No encontrado";

                tiempo.innerText =
                    "No disponible";

                return;
            }


            coordenadasOrigen = [

                origenEncontrado.lat,

                origenEncontrado.lng

            ];


            // ---------------------------------------------
            // DESTINO
            // ---------------------------------------------

            const destinoEncontrado =
                await buscarUbicacion(
                    textoDestino
                );


            if (!destinoEncontrado) {

                mostrarEstado(
                    "❌ No se encontró el destino"
                );

                distancia.innerText =
                    "No encontrado";

                tiempo.innerText =
                    "No disponible";

                return;
            }


            coordenadasDestino = [

                destinoEncontrado.lat,

                destinoEncontrado.lng

            ];


            // ---------------------------------------------
            // GUARDAR COORDENADAS
            // ---------------------------------------------

            clienteLat.value =
                coordenadasOrigen[0];

            clienteLng.value =
                coordenadasOrigen[1];

            destinoLat.value =
                coordenadasDestino[0];

            destinoLng.value =
                coordenadasDestino[1];


            // ---------------------------------------------
            // MOSTRAR DISTANCIA INMEDIATAMENTE
            // ---------------------------------------------

            const distanciaDirecta =
                calcularDistancia(

                    coordenadasOrigen[0],
                    coordenadasOrigen[1],

                    coordenadasDestino[0],
                    coordenadasDestino[1]

                );


            distancia.innerText =
                distanciaDirecta.toFixed(2) +
                " km";


            tiempo.innerText =
                "Calculando...";


            mostrarEstado(
                "🗺️ Calculando ruta..."
            );


            // ---------------------------------------------
            // MARCADOR ORIGEN
            // ---------------------------------------------

            if (marcadorOrigen) {

                mapa.removeLayer(
                    marcadorOrigen
                );

            }


            marcadorOrigen =
                L.marker(
                    coordenadasOrigen
                )
                .addTo(mapa)
                .bindPopup(
                    "📍 Origen"
                );


            // ---------------------------------------------
            // MARCADOR DESTINO
            // ---------------------------------------------

            if (marcadorDestino) {

                mapa.removeLayer(
                    marcadorDestino
                );

            }


            marcadorDestino =
                L.marker(
                    coordenadasDestino
                )
                .addTo(mapa)
                .bindPopup(
                    "🏁 Destino"
                );


            // ---------------------------------------------
            // OSRM
            // ---------------------------------------------

            const urlRuta =
                "https://router.project-osrm.org/route/v1/driving/"
                +
                coordenadasOrigen[1]
                +
                ","
                +
                coordenadasOrigen[0]
                +
                ";"
                +
                coordenadasDestino[1]
                +
                ","
                +
                coordenadasDestino[0]
                +
                "?overview=full&geometries=geojson";


            const respuestaRuta =
                await fetch(urlRuta);


            if (!respuestaRuta.ok) {

                throw new Error(
                    "No se pudo consultar OSRM"
                );

            }


            const datosRuta =
                await respuestaRuta.json();


            if (
                datosRuta.code !== "Ok"
            ) {

                throw new Error(
                    "OSRM no encontró una ruta"
                );

            }


            const datos =
                datosRuta.routes[0];


            // ---------------------------------------------
            // DISTANCIA REAL DE CARRETERA
            // ---------------------------------------------

            const km =
                datos.distance / 1000;


            distancia.innerText =
                km.toFixed(2) +
                " km";


            // ---------------------------------------------
            // TIEMPO REAL ESTIMADO
            // ---------------------------------------------

            const minutos =
                Math.round(
                    datos.duration / 60
                );


            tiempo.innerText =
                minutos +
                " min";


            // ---------------------------------------------
            // DIBUJAR RUTA
            // ---------------------------------------------

            const puntos =
                datos.geometry.coordinates.map(
                    function (punto) {

                        return [
                            punto[1],
                            punto[0]
                        ];

                    }
                );


            if (ruta) {

                mapa.removeLayer(
                    ruta
                );

            }


            ruta =
                L.polyline(
                    puntos,
                    {
                        weight: 6
                    }
                )
                .addTo(mapa);


            mapa.fitBounds(
                ruta.getBounds(),
                {
                    padding: [30, 30]
                }
            );


            // ---------------------------------------------
            // ESTADO FINAL
            // ---------------------------------------------

            mostrarEstado(
                "✅ Ruta calculada"
            );


        } catch (error) {

            console.error(
                "❌ ERROR:",
                error
            );


            mostrarEstado(
                "❌ Error al calcular la ruta"
            );


            tiempo.innerText =
                "No disponible";

        }

    }


    // =====================================================
    // ESCRIBIR ORIGEN
    // =====================================================

    origen.addEventListener(
        "input",
        function () {

            clearTimeout(
                temporizador
            );


            mostrarEstado(
                "✏️ Escribiendo origen..."
            );


            distancia.innerText =
                "Esperando...";


            tiempo.innerText =
                "Esperando...";


            temporizador =
                setTimeout(
                    function () {

                        if (
                            origen.value.trim().length >= 3 &&
                            destino.value.trim().length >= 3
                        ) {

                            calcularRuta();

                        }

                    },
                    800
                );

        }
    );


    // =====================================================
    // ESCRIBIR DESTINO
    // =====================================================

    destino.addEventListener(
        "input",
        function () {

            clearTimeout(
                temporizador
            );


            mostrarEstado(
                "✏️ Escribiendo destino..."
            );


            distancia.innerText =
                "Esperando...";


            tiempo.innerText =
                "Esperando...";


            temporizador =
                setTimeout(
                    function () {

                        if (
                            origen.value.trim().length >= 3 &&
                            destino.value.trim().length >= 3
                        ) {

                            calcularRuta();

                        }

                    },
                    800
                );

        }
    );


    // =====================================================
    // BOTÓN CALCULAR RUTA
    // =====================================================

    btnRuta.addEventListener(
        "click",
        function () {

            calcularRuta();

        }
    );


    // =====================================================
    // GPS
    // =====================================================

    btnUbicacion.addEventListener(
        "click",
        function () {

            if (
                !navigator.geolocation
            ) {

                alert(
                    "El navegador no permite GPS."
                );

                return;

            }


            mostrarEstado(
                "📍 Obteniendo ubicación..."
            );


            navigator.geolocation.getCurrentPosition(

                function (position) {

                    const lat =
                        position.coords.latitude;

                    const lng =
                        position.coords.longitude;


                    coordenadasOrigen = [
                        lat,
                        lng
                    ];


                    clienteLat.value =
                        lat;

                    clienteLng.value =
                        lng;


                    origen.value =
                        "Mi ubicación actual";


                    if (marcadorOrigen) {

                        mapa.removeLayer(
                            marcadorOrigen
                        );

                    }


                    marcadorOrigen =
                        L.marker(
                            [lat, lng]
                        )
                        .addTo(mapa)
                        .bindPopup(
                            "📍 Mi ubicación"
                        )
                        .openPopup();


                    mapa.setView(
                        [lat, lng],
                        16
                    );


                    mostrarEstado(
                        "📍 Ubicación obtenida"
                    );


                    if (
                        destino.value.trim().length >= 3
                    ) {

                        calcularRuta();

                    }

                },

                function () {

                    mostrarEstado(
                        "❌ No se pudo obtener GPS"
                    );

                    alert(
                        "No se pudo obtener tu ubicación."
                    );

                },

                {
                    enableHighAccuracy: true,
                    timeout: 15000,
                    maximumAge: 0
                }

            );

        }
    );


    // =====================================================
    // FORMULARIO
    // =====================================================

    document
        .getElementById("formSolicitud")
        .addEventListener(
            "submit",
            function (event) {

                if (
                    !coordenadasOrigen ||
                    !coordenadasDestino
                ) {

                    event.preventDefault();

                    alert(
                        "Espera a que se calculen origen y destino."
                    );

                    return;
                }


                clienteLat.value =
                    coordenadasOrigen[0];

                clienteLng.value =
                    coordenadasOrigen[1];

                destinoLat.value =
                    coordenadasDestino[0];

                destinoLng.value =
                    coordenadasDestino[1];

            }
        );


    // =====================================================
    // FINAL
    // =====================================================

    mostrarEstado(
        "Esperando solicitud..."
    );

    console.log(
        "✅ Taxi Express listo"
    );

});