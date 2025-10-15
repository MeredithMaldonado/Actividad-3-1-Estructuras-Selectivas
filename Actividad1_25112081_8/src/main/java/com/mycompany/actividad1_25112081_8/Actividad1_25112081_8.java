package com.mycompany.actividad1_25112081_8;

import java.util.Scanner;

public class Actividad1_25112081_8 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double PREBAS, impuesto = 0, total;
        System.out.print("Ingrese el precio basico del producto: ");
        PREBAS = scanner.nextDouble();
        if (PREBAS > 20) {
            if (PREBAS > 40) {
                impuesto += 20 * 0.30;
                if (PREBAS > 500) {
                    impuesto += (PREBAS - 40) * 0.50;
                } else {
                    impuesto += (PREBAS - 40) * 0.40;
                }
            } else {
                impuesto = (PREBAS - 20) * 0.30;
            }
        }
        total = PREBAS + impuesto;
        System.out.println("El precio total con impuesto es: " + total);
    }
}
