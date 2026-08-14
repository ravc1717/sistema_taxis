package com.sistema.taxis.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;


@Entity
@Table(name = "reporte_diario")
public class ReporteDiario {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private LocalDate fecha;


    private Integer totalViajes;


    private Double totalIngresos;



    @OneToMany(mappedBy = "reporte")
    private List<DetalleHistorico> detalles;



    public ReporteDiario() {

    }



    public Long getId() {
        return id;
    }



    public LocalDate getFecha() {
        return fecha;
    }


    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }



    public Integer getTotalViajes() {
        return totalViajes;
    }


    public void setTotalViajes(Integer totalViajes) {
        this.totalViajes = totalViajes;
    }



    public Double getTotalIngresos() {
        return totalIngresos;
    }


    public void setTotalIngresos(Double totalIngresos) {
        this.totalIngresos = totalIngresos;
    }



    public List<DetalleHistorico> getDetalles() {
        return detalles;
    }


    public void setDetalles(List<DetalleHistorico> detalles) {
        this.detalles = detalles;
    }

}