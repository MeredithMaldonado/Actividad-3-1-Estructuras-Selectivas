package com.mycompany.actividad1_25112081_5;

import java.util.Scanner;

public class Actividad1_25112081_5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int NUM;
        System.out.print("Ingrese el Numero: ");
        NUM = scanner.nextInt();
        if (NUM == 0) {
            System.out.println("El Numero es Nulo");
        } else {
            if (NUM % 2 == 0) {
                System.out.println("El Numero es Par");
            } else {
                System.out.println("El Numero es Impar");
            }
        }
    }
}
