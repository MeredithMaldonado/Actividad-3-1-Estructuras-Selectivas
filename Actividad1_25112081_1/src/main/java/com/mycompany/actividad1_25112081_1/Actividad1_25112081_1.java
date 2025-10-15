package com.mycompany.actividad1_25112081_1;

import java.util.Scanner;

public class Actividad1_25112081_1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el numero de sonidos emitidos por un grillo en un minuto:");
        int num = scanner.nextInt();
        int t = num / 4 + 40;
        System.out.println("El nivel de la temperatura estimado es de: " + t + " F°");
    }
}
