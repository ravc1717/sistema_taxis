package com.sistema.taxis.repository;

import com.sistema.taxis.model.ReporteDiario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface ReporteDiarioRepository extends JpaRepository<ReporteDiario, Long> {

    Optional<ReporteDiario> findByFecha(LocalDate fecha);

}
