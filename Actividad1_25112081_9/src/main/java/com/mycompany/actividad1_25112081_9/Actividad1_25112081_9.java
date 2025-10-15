package com.mycompany.actividad1_25112081_9;

import java.util.Scanner;

public class Actividad1_25112081_9 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Ingrese el valor de " + (char) ('A' + i) + ": ");
            numeros[i] = scanner.nextInt();
        }
        if (numeros[0] == numeros[1] && numeros[1] == numeros[2]) {
            System.out.println("Los numeros son iguales");
        } else {
            int mayor = numeros[0];
            if (numeros[1] >= mayor) {
                mayor = numeros[1];
            }
            if (numeros[2] >= mayor) {
                mayor = numeros[2];
            }
            System.out.println("El numero mayor es: " + mayor);
        }
    }
}
