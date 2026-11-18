let map;
let marcadorOrigen = null;
let marcadorDestino = null;
let marcadorTaxi = null;
let lineaRuta = null;
let animacion = null;

/* ==========================================
   INICIAR MAPA
========================================== */
document.addEventListener("DOMContentLoaded", function () {
    map = L.map("map").setView([13.6929, -89.2182], 13);

    L.tileLayer("https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png", {
        maxZoom: 19,
        attribution: "&copy; OpenStreetMap"
    }).addTo(map);
});

/* ==========================================
   MOSTRAR RECORRIDO
========================================== */
async function mostrarRecorrido(boton) {
    const cliente = boton.dataset.cliente || "-";
    const conductor = boton.dataset.conductor || "-";
    const origen = boton.dataset.origen || "-";
    const destino = boton.dataset.destino || "-";
    const estado = boton.dataset.estado || "-";

    document.getElementById("datoCliente").textContent = cliente;
    document.getElementById("datoConductor").textContent = conductor;
    document.getElementById("datoEstado").textContent = estado;
    document.getElementById("mensaje").textContent = "Origen: " + origen + " → Destino: " + destino;

    limpiarMapa();

    let origenCoords, destinoCoords;

    // Si origen/destino contienen coma, asumimos que son coordenadas
    if (origen.includes(",") && destino.includes(",")) {
        origenCoords = origen.split(",").map(Number);   // [lat, lon]
        destinoCoords = destino.split(",").map(Number); // [lat, lon]
    } else {
        origenCoords = await geocodificar(origen);
        destinoCoords = await geocodificar(destino);
    }

    if (!origenCoords || !destinoCoords) {
        document.getElementById("mensaje").textContent = "No se pudieron localizar el origen o destino.";
        return;
    }

    marcadorOrigen = L.marker(origenCoords).addTo(map).bindPopup("📍 Origen<br>" + origen);
    marcadorDestino = L.marker(destinoCoords).addTo(map).bindPopup("🏁 Destino<br>" + destino);

    await calcularRuta(origenCoords, destinoCoords);
}

/* ==========================================
   LIMPIAR MAPA
========================================== */
function limpiarMapa() {
    if (marcadorOrigen) { map.removeLayer(marcadorOrigen); marcadorOrigen = null; }
    if (marcadorDestino) { map.removeLayer(marcadorDestino); marcadorDestino = null; }
    if (marcadorTaxi) { map.removeLayer(marcadorTaxi); marcadorTaxi = null; }
    if (lineaRuta) { map.removeLayer(lineaRuta); lineaRuta = null; }
    if (animacion) { clearInterval(animacion); animacion = null; }
}

/* ==========================================
   GEOCODIFICAR (solo si son nombres)
========================================== */
async function geocodificar(texto) {
    const url = "https://nominatim.openstreetmap.org/search?format=json&limit=1&q=" +
        encodeURIComponent(texto + ", El Salvador");

    const respuesta = await fetch(url, { headers: { "Accept-Language": "es" } });
    const datos = await respuesta.json();

    if (!datos.length) return null;

    return [parseFloat(datos[0].lat), parseFloat(datos[0].lon)];
}

/* ==========================================
   CALCULAR RUTA + ANIMACIÓN
========================================== */
async function calcularRuta(origen, destino) {
    // origen = [lat, lon], destino = [lat, lon]
    const url = "https://router.project-osrm.org/route/v1/driving/" +
        origen[1] + "," + origen[0] + ";" + destino[1] + "," + destino[0] +
        "?overview=full&geometries=geojson";

    const respuesta = await fetch(url);
    const datos = await respuesta.json();

    if (!datos.routes || !datos.routes.length) {
        document.getElementById("mensaje").textContent = "No se pudo calcular la ruta.";
        return;
    }

    const ruta = datos.routes[0];
    lineaRuta = L.geoJSON(ruta.geometry).addTo(map);

    const distanciaKm = (ruta.distance / 1000).toFixed(2);
    const minutos = Math.round(ruta.duration / 60);

    document.getElementById("datoDistancia").textContent = distanciaKm + " km";
    document.getElementById("datoTiempo").textContent = minutos + " min";

    map.fitBounds(lineaRuta.getBounds(), { padding: [30, 30] });
    document.getElementById("mensaje").textContent = "Recorrido calculado correctamente.";

    // Animación del taxi 🚕
    animarTaxi(ruta.geometry.coordinates);
}

/* ==========================================
   ANIMAR TAXI SOBRE LA RUTA
========================================== */
function animarTaxi(coordenadas) {
    if (!coordenadas || !coordenadas.length) return;

    let index = 0;
    marcadorTaxi = L.marker([coordenadas[0][1], coordenadas[0][0]], {
        icon: L.divIcon({
            className: "taxi-icon",
            html: "🚕",
            iconSize: [30, 30]
        })
    }).addTo(map);

    animacion = setInterval(() => {
        index++;
        if (index >= coordenadas.length) {
            clearInterval(animacion);
            return;
        }
        const punto = coordenadas[index];
        marcadorTaxi.setLatLng([punto[1], punto[0]]);
    }, 500); // mueve cada 0.5 segundos
}
