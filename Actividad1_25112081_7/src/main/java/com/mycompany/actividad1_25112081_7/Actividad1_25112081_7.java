package com.mycompany.actividad1_25112081_7;

import java.util.Scanner;

public class Actividad1_25112081_7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double Compra, descuento = 0, total;
        System.out.print("Ingresa el monto de la compra: ");
        Compra = scanner.nextDouble();
        if (Compra < 500) {
            System.out.println("No hay descuento en las compras menores de 500");
        } else {
            if (Compra <= 1000) {
                descuento = Compra * 0.05;
            } else {
                if (Compra <= 7000) {
                    descuento = Compra * 0.11;
                } else {
                    if (Compra <= 15000) {
                        descuento = Compra * 0.18;
                    } else {
                        if (Compra > 15000) {
                            descuento = Compra * 0.25;
                        }
                    }
                }
            }
        }
        total = Compra - descuento;
        System.out.println("Su total con descuento de " + descuento + " es de: " + total);
    }
}
