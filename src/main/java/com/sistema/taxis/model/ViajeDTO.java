package com.sistema.taxis.model;

public class ViajeDTO {

    private Viaje viaje;
    private Double acumulado;

    public ViajeDTO(Viaje viaje, Double acumulado) {
        this.viaje = viaje;
        this.acumulado = acumulado;
    }

    public Viaje getViaje() {
        return viaje;
    }

    public void setViaje(Viaje viaje) {
        this.viaje = viaje;
    }

    public Double getAcumulado() {
        return acumulado;
    }

    public void setAcumulado(Double acumulado) {
        this.acumulado = acumulado;
    }
}