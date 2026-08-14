package com.sistema.taxis.service;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class TaxiMovimientoService {


    private final SimpMessagingTemplate template;


    public TaxiMovimientoService(SimpMessagingTemplate template){

        this.template = template;

    }



    public void enviarMovimiento(double lat,double lng){


        MovimientoTaxi datos = new MovimientoTaxi(lat,lng);


        template.convertAndSend(
                "/topic/taxi",
                datos
        );


    }



    public record MovimientoTaxi(
            double lat,
            double lng
    ){}



}
