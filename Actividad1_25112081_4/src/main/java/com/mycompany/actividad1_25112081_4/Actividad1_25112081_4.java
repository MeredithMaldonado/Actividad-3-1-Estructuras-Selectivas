package com.mycompany.actividad1_25112081_4;

import java.util.Scanner;

public class Actividad1_25112081_4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int NUM;
        System.out.print("Ingrese el numero: ");
        NUM = scanner.nextInt();
        if (NUM > 1) {
            System.out.println("El numero es Positivo");
        } else {
            if (NUM < 0) {
                System.out.println("El numero es Negativo");
            } else {
                System.out.println("El numero es Nulo");
            }
        }
    }
}
