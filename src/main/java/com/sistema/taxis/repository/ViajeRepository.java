package com.sistema.taxis.repository;

import com.sistema.taxis.model.Viaje;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ViajeRepository extends JpaRepository<Viaje, Long> {

}