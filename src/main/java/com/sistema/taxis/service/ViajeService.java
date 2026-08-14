package com.sistema.taxis.service;

import com.sistema.taxis.model.Viaje;
import com.sistema.taxis.repository.ViajeRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ViajeService {

    private final ViajeRepository repo;

    public ViajeService(ViajeRepository repo) {
        this.repo = repo;
    }

    // ==================================
    // LISTAR VIAJES
    // ==================================

    public List<Viaje> listar() {

        return repo.findAll();
    }

    // ==================================
    // GUARDAR
    // ==================================

    public Viaje guardar(Viaje v) {

        if (v.getEstado() == null ||
            v.getEstado().isBlank()) {

            v.setEstado("PENDIENTE");
        }

        return repo.save(v);
    }

    // ==================================
    // ELIMINAR
    // ==================================

    public void eliminar(Long id) {

        repo.deleteById(id);
    }

    // ==================================
    // CAMBIAR ESTADO
    // ==================================

    public void cambiarEstado(
            Long id,
            String estado
    ) {

        repo.findById(id).ifPresent(v -> {

            v.setEstado(estado);

            repo.save(v);
        });
    }
}