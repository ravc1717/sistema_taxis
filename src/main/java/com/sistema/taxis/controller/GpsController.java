package com.sistema.taxis.controller;


import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;


@Controller
public class GpsController {



    @MessageMapping("/gps")
    @SendTo("/topic/taxi")
    public Posicion recibirGPS(Posicion posicion){

        System.out.println(
            "Taxi recibido: "
            + posicion.getLat()
            + " , "
            + posicion.getLng()
        );


        return posicion;

    }




    public static class Posicion{


        private double lat;

        private double lng;



        public double getLat(){

            return lat;

        }



        public void setLat(double lat){

            this.lat = lat;

        }



        public double getLng(){

            return lng;

        }



        public void setLng(double lng){

            this.lng = lng;

        }


    }



}