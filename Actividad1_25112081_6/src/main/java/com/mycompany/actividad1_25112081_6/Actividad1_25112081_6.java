package com.mycompany.actividad1_25112081_6;

import java.util.Scanner;

public class Actividad1_25112081_6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[3];
        System.out.println("Los numeros deben ser diferentes entre si");
        for (int i = 0; i < 3; i++) {
            System.out.print("Ingrese el valor del numero " + (char) ('A' + i) + ": ");
            numeros[i] = scanner.nextInt();
        }
        if (numeros[0] < numeros[1] && numeros[1] < numeros[2]) {
            System.out.println("Los numeros estan en orden creciente");
        } else {
            System.out.println("Los numeros no estan en orden creciente");
        }
    }
}
