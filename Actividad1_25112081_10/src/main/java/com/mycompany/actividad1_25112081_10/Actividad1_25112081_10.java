package com.mycompany.actividad1_25112081_10;

import java.util.Scanner;

public class Actividad1_25112081_10 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double NUMIN, precio = 0, costo;
        int CLAVE;
        System.out.print("Ingrese el numero de minutos hablados: ");
        NUMIN = scanner.nextDouble();
        System.out.println("Ingrese la CLAVE del pais destino");
        System.out.println("12 - America del Norte");
        System.out.println("15 - America Central");
        System.out.println("18 - America del Sur");
        System.out.println("19 - Europa");
        System.out.println("23 - Asia");
        System.out.println("25 - Africa");
        System.out.println("29 - Oceania");
        CLAVE = scanner.nextInt();
        switch (CLAVE) {
            case 12 ->
                precio = 2;
            case 15 ->
                precio = 2.2;
            case 18 ->
                precio = 4.5;
            case 19 ->
                precio = 3.5;
            case 23 ->
                precio = 6;
            case 25 ->
                precio = 6;
            case 29 ->
                precio = 5;
            default -> {
                System.out.println("Clave no valida");
                return;
            }
        }
        costo = precio * NUMIN;
        System.out.println("El costo de su llamada es de: " + costo);
    }
}
