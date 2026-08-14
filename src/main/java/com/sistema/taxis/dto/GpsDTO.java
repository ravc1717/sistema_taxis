package com.sistema.taxis.dto;

public class GpsDTO {

    private Long viajeId;

    private Double latitud;

    private Double longitud;

    private String estado;

    public GpsDTO() {
    }

    public GpsDTO(Long viajeId,
                  Double latitud,
                  Double longitud,
                  String estado) {

        this.viajeId = viajeId;
        this.latitud = latitud;
        this.longitud = longitud;
        this.estado = estado;

    }

    public Long getViajeId() {
        return viajeId;
    }

    public void setViajeId(Long viajeId) {
        this.viajeId = viajeId;
    }

    public Double getLatitud() {
        return latitud;
    }

    public void setLatitud(Double latitud) {
        this.latitud = latitud;
    }

    public Double getLongitud() {
        return longitud;
    }

    public void setLongitud(Double longitud) {
        this.longitud = longitud;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

}