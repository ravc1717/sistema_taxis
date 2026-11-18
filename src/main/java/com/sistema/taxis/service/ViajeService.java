
package com.sistema.taxis.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.repository.ViajeRepository;

@Service
public class ViajeService {

    private final ViajeRepository repository;

    public ViajeService(ViajeRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Viaje> listar() {
        return repository.findAll();
    }

    /*
     * Guardar un viaje nuevo o actualizar uno existente.
     */
    @Transactional
    public Viaje guardar(Viaje viaje) {

        if (viaje == null) {
            throw new IllegalArgumentException(
                "No se puede guardar un viaje nulo."
            );
        }

        System.out.println(
            "Preparando viaje para guardar. "
            + "Origen: " + viaje.getOrigen()
            + " | Coordenadas del origen: " + viaje.getOrigenLatLng()
            + " | Destino: " + viaje.getDestino()
            + " | Coordenadas del destino: " + viaje.getDestinoLatLng()
        );

        Viaje guardado = repository.save(viaje);

        System.out.println(
            "Viaje guardado en MySQL. ID: " + guardado.getId()
            + " | Origen: " + guardado.getOrigenLatLng()
            + " | Destino: " + guardado.getDestinoLatLng()
        );

        return guardado;
    }

    @Transactional(readOnly = true)
    public Viaje buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Transactional
    public void cambiarEstado(Long id, String estado) {

        Viaje viaje = buscarPorId(id);

        if (viaje != null) {
            viaje.setEstado(estado);
            repository.save(viaje);
        }
    }

    @Transactional
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
