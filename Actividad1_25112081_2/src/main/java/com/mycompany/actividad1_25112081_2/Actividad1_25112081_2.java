package com.mycompany.actividad1_25112081_2;

import java.util.Scanner;

public class Actividad1_25112081_2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int P, Q;
        double e;
        System.out.print("Ingrese el valor de P: ");
        P = scanner.nextInt();
        System.out.print("Ingrese el valor de Q: ");
        Q = scanner.nextInt();
        e = Math.pow(P, 3) + Math.pow(Q, 4) - 2 + Math.pow(P, 2);
        if (e < 680) {
            System.out.println("Se cumple la condición: P^3 + Q^4 - 2 + P^2 < 680");
            System.out.println("El resultado es: " + e);
            System.out.println("Valor de P: " + P);
            System.out.println("Valor de Q: " + Q);
        } else {
            System.out.println("No se cumple la condicion: P^3 + Q^4 - 2 + P^2 < 680");
            System.out.println("Ya que el resultado es: " + e);
        }
    }
}
