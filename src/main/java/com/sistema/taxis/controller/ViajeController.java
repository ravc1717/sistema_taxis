package com.sistema.taxis.controller;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import jakarta.servlet.http.HttpServletRequest;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.service.ViajeService;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Controller
@RequestMapping("/viaje")
public class ViajeController {

    private final ViajeService service;

    private final RestTemplate restTemplate = new RestTemplate();

    private final ObjectMapper objectMapper = new ObjectMapper();

    public ViajeController(ViajeService service) {
        this.service = service;
    }

    /*
     * Preparar varias formas de buscar una dirección.
     */
    private List<String> prepararConsultas(String lugar) {

        Set<String> consultas = new LinkedHashSet<>();

        if (lugar == null || lugar.isBlank()) {
            return new ArrayList<>();
        }

        String original = lugar.trim()
                .replaceAll("\\s+", " ");

        consultas.add(original);

        String sinCodigoPostal = original
                .replaceAll("\\b\\d{4,}\\b", "")
                .replaceAll("\\s*,\\s*,+", ",")
                .replaceAll(",\\s*$", "")
                .trim();

        if (!sinCodigoPostal.isBlank()) {
            consultas.add(sinCodigoPostal);
        }

        String[] partes = sinCodigoPostal.split("\\s*,\\s*");

        if (partes.length > 2) {

            for (int cantidad = partes.length - 1;
                    cantidad >= 2;
                    cantidad--) {

                StringBuilder reducida = new StringBuilder();

                for (int i = 0; i < cantidad; i++) {

                    if (partes[i].isBlank()) {
                        continue;
                    }

                    if (reducida.length() > 0) {
                        reducida.append(", ");
                    }

                    reducida.append(partes[i].trim());
                }

                if (reducida.length() > 0) {
                    consultas.add(reducida.toString());
                }
            }
        }

        List<String> resultado = new ArrayList<>();

        for (String consulta : consultas) {

            String direccion = consulta.trim();

            if (!direccion.toLowerCase()
                    .contains("el salvador")) {

                direccion += ", El Salvador";
            }

            resultado.add(direccion);
        }

        return resultado;
    }

    /*
     * Comprobar si unas coordenadas son inválidas.
     */
    private boolean coordenadasInvalidas(String coordenadas) {

        if (coordenadas == null || coordenadas.isBlank()) {
            return true;
        }

        try {

            String[] partes = coordenadas.split(",");

            if (partes.length != 2) {
                return true;
            }

            double lat = Double.parseDouble(partes[0].trim());
            double lon = Double.parseDouble(partes[1].trim());

            if (!Double.isFinite(lat) || !Double.isFinite(lon)) {
                return true;
            }

            if (lat == 0 && lon == 0) {
                return true;
            }

            return Math.abs(lat) > 90 || Math.abs(lon) > 180;

        } catch (NumberFormatException e) {

            return true;
        }
    }

    /*
     * Consultar OpenStreetMap y obtener latitud,longitud.
     */
    private String geocode(String lugar) {

        List<String> consultas = prepararConsultas(lugar);

        if (consultas.isEmpty()) {

            System.err.println(
                    "GEOCODIFICACIÓN: dirección vacía.");

            return null;
        }

        for (String direccion : consultas) {

            try {

                System.out.println(
                        "Buscando ubicación: " + direccion);

                URI uri = UriComponentsBuilder
                        .fromUriString(
                                "https://nominatim.openstreetmap.org/search")
                        .queryParam("format", "json")
                        .queryParam("limit", "1")
                        .queryParam("countrycodes", "sv")
                        .queryParam("q", direccion)
                        .build()
                        .encode(StandardCharsets.UTF_8)
                        .toUri();

                HttpHeaders headers = new HttpHeaders();

                /*
                 * IMPORTANTE:
                 * Sustituir por un correo de contacto válido.
                 */
                headers.set(
                        HttpHeaders.USER_AGENT,
                        "TaxiExpressSV/1.0 (contact: TU_CORREO_REAL)");

                HttpEntity<Void> peticion =
                        new HttpEntity<>(headers);

                ResponseEntity<String> respuesta =
                        restTemplate.exchange(
                                uri,
                                HttpMethod.GET,
                                peticion,
                                String.class);

                if (respuesta.getBody() == null
                        || respuesta.getBody().isBlank()) {

                    System.err.println(
                            "Respuesta vacía para: " + direccion);

                    esperarNominatim();
                    continue;
                }

                JsonNode resultados = objectMapper.readTree(
                        respuesta.getBody());

                if (!resultados.isArray()
                        || resultados.isEmpty()) {

                    System.out.println(
                            "Sin resultados para: " + direccion);

                    esperarNominatim();
                    continue;
                }

                JsonNode resultado = resultados.get(0);

                String latitud = resultado.path("lat").asText();
                String longitud = resultado.path("lon").asText();

                if (latitud.isBlank() || longitud.isBlank()) {

                    esperarNominatim();
                    continue;
                }

                String coordenadas = latitud + "," + longitud;

                if (coordenadasInvalidas(coordenadas)) {

                    esperarNominatim();
                    continue;
                }

                System.out.println(
                        "GEOCODIFICACIÓN CORRECTA: "
                        + direccion + " -> " + coordenadas);

                esperarNominatim();

                return coordenadas;

            } catch (Exception e) {

                System.err.println(
                        "Error buscando: " + direccion);

                System.err.println(
                        "Motivo: " + e.getMessage());

                esperarNominatim();
            }
        }

        System.err.println(
                "No se encontraron coordenadas para: " + lugar);

        return null;
    }

    /*
     * Esperar para respetar el límite de consultas de Nominatim.
     */
    private void esperarNominatim() {

        try {

            Thread.sleep(1100);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.err.println(
                    "Consulta de coordenadas interrumpida.");
        }
    }

    /*
     * Página principal.
     */
    @GetMapping("/")
    public String index(
            HttpServletRequest request,
            Model model) {

        String host = request.getServerName();

        if (!host.equalsIgnoreCase("localhost")
                && !host.equals("127.0.0.1")) {

            return "redirect:/viaje/solicitud/formulario";
        }

        return cargarInicio(model);
    }

    private String cargarInicio(Model model) {

        model.addAttribute("viajes", service.listar());
        model.addAttribute("viaje", new Viaje());

        return "inicio";
    }

    /*
     * Mostrar recorridos.
     */
    @GetMapping("/recorridos")
    public String recorridos(Model model) {

        List<Viaje> listaViajes = service.listar();

        model.addAttribute("viajes", listaViajes);
        model.addAttribute("listaViajes", listaViajes);

        return "recorridos";
    }

    /*
     * Mostrar formulario de solicitud.
     */
    @GetMapping("/solicitud/formulario")
    public String formulario(Model model) {

        model.addAttribute("viaje", new Viaje());

        return "formulario";
    }

    /*
     * Volver al formulario conservando los datos.
     */
    private String mostrarFormularioConError(
            Model model,
            Viaje viaje,
            String mensaje) {

        model.addAttribute("viaje", viaje);
        model.addAttribute("error", mensaje);

        return "formulario";
    }

    /*
     * Registrar un viaje.
     */
    @PostMapping("/guardar")
    public String guardar(
            @ModelAttribute("viaje") Viaje viaje,
            Model model) {

        if (viaje.getCliente() == null
                || viaje.getCliente().isBlank()) {

            return mostrarFormularioConError(
                    model,
                    viaje,
                    "Debes escribir el nombre del cliente.");
        }

        if (viaje.getOrigen() == null
                || viaje.getOrigen().isBlank()) {

            return mostrarFormularioConError(
                    model,
                    viaje,
                    "Debes escribir la dirección de origen.");
        }

        if (viaje.getDestino() == null
                || viaje.getDestino().isBlank()) {

            return mostrarFormularioConError(
                    model,
                    viaje,
                    "Debes escribir la dirección de destino.");
        }

        System.out.println("========================================");
        System.out.println("SOLICITUD RECIBIDA DESDE FORMULARIO");

        System.out.println("Cliente: " + viaje.getCliente());
        System.out.println("Origen: " + viaje.getOrigen());
        System.out.println("Destino: " + viaje.getDestino());

        /*
         * Obtener coordenadas reales del origen.
         */
        String origenCoordenadas = geocode(viaje.getOrigen());

        String destinoCoordenadas = geocode(viaje.getDestino());

        if (origenCoordenadas == null
                || destinoCoordenadas == null) {

            return mostrarFormularioConError(
                    model,
                    viaje,
                    "No fue posible obtener las coordenadas del recorrido."
            );
        }

        viaje.setOrigenLatLng(origenCoordenadas);
        viaje.setDestinoLatLng(destinoCoordenadas);

        /*
         * Guardar el viaje en la base de datos.
         */
        Viaje guardado = service.guardar(viaje);

        System.out.println("VIAJE GUARDADO CORRECTAMENTE");

        System.out.println("ID: " + guardado.getId());

        System.out.println(
                "Origen: " + guardado.getOrigenLatLng());

        System.out.println(
                "Destino: " + guardado.getDestinoLatLng());

        System.out.println("========================================");

        return "redirect:/viaje/panel";
    }

    /*
     * Recuperar coordenadas de viajes antiguos.
     */
    @PostMapping("/recuperar-coordenadas")
    public String recuperarCoordenadas(Model model) {

        List<Viaje> viajes = service.listar();

        int actualizados = 0;
        int sinResolver = 0;

        for (Viaje viaje : viajes) {

            boolean faltaOrigen =
                    coordenadasInvalidas(viaje.getOrigenLatLng());

            boolean faltaDestino =
                    coordenadasInvalidas(viaje.getDestinoLatLng());

            if (!faltaOrigen && !faltaDestino) {
                continue;
            }

            if (faltaOrigen) {

                viaje.setOrigenLatLng(
                        geocode(viaje.getOrigen()));
            }

            if (faltaDestino) {

                viaje.setDestinoLatLng(
                        geocode(viaje.getDestino()));
            }

            boolean tieneOrigen =
                    !coordenadasInvalidas(viaje.getOrigenLatLng());

            boolean tieneDestino =
                    !coordenadasInvalidas(viaje.getDestinoLatLng());

            /*
             * Guardar también si solamente se recuperó
             * una de las dos coordenadas.
             */
            if (tieneOrigen || tieneDestino) {

                service.guardar(viaje);
            }

            if (tieneOrigen && tieneDestino) {

                actualizados++;

            } else {

                sinResolver++;
            }
        }

        model.addAttribute("viajes", service.listar());
        model.addAttribute("listaViajes", service.listar());
        model.addAttribute("actualizados", actualizados);
        model.addAttribute("sinResolver", sinResolver);

        return "recorridos";
    }

    /*
     * Cambiar estado de un viaje.
     */
    @PostMapping("/estado/{id}")
    public String cambiarEstado(
            @PathVariable Long id,
            @RequestParam String estado) {

        service.cambiarEstado(id, estado);

        return "redirect:/viaje/panel";
    }

    /*
     * Eliminar un viaje.
     */
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {

        service.eliminar(id);

        return "redirect:/viaje/panel";
    }

    /*
     * Mostrar panel.
     */
    @GetMapping("/panel")
    public String panel(Model model) {

        model.addAttribute("viajes", service.listar());

        return "panel";
    }

}