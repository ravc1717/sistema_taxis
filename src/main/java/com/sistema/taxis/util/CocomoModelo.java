package com.sistema.taxis.util;

public class CocomoModelo {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println(" MODELO COCOMO - SISTEMA TAXIS SV ");
        System.out.println("====================================");


        // Tamaño estimado del proyecto
        double kloc = 8.0;


        // COCOMO Básico - Proyecto semi-acoplado
        double a = 3.0;
        double b = 1.12;
        double c = 2.5;
        double d = 0.35;


        // Cálculos COCOMO
        double esfuerzo = a * Math.pow(kloc, b);

        double tiempo = c * Math.pow(esfuerzo, d);

        double personal = esfuerzo / tiempo;


        // Costo mensual estimado de un desarrollador
        double salarioMensual = 800.00;


        // Costo total del proyecto
        double costoProyecto = esfuerzo * salarioMensual;


        System.out.println();

        System.out.println("Tamaño del proyecto:");
        System.out.println(kloc + " KLOC");


        System.out.println();

        System.out.println("Resultados COCOMO:");

        System.out.printf(
                "Esfuerzo estimado: %.2f persona-mes%n",
                esfuerzo
        );

        System.out.printf(
                "Tiempo estimado: %.2f meses%n",
                tiempo
        );

        System.out.printf(
                "Personal requerido: %.2f desarrolladores%n",
                personal
        );


        System.out.println();

        System.out.println("Estimación económica:");

        System.out.printf(
                "Costo mensual por desarrollador: $%.2f%n",
                salarioMensual
        );

        System.out.printf(
                "Costo total del proyecto: $%.2f%n",
                costoProyecto
        );


        System.out.println();

        System.out.println("====================================");
        System.out.println(" Cálculo finalizado correctamente ");
        System.out.println("====================================");
    }
}
