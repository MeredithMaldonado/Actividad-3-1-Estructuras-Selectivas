package com.mycompany.actividad1_25112081_3;

import java.util.Scanner;

public class Actividad1_25112081_3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String MAT;
        double[] calificaciones = new double[5];
        double suma = 0, promedio;
        System.out.print("Ingrese la Matricula del Alumno: ");
        MAT = scanner.nextLine();
        for (int i = 0; i < 5; i++) {
            System.out.print("Ingrese la calificacion " + (i + 1) + ": ");
            calificaciones[i] = scanner.nextDouble();
            suma += calificaciones[i];
        }
        promedio = suma / 5;
        System.out.println();
        if (promedio >= 6) {
            System.out.println("APROBADO");
        } else {
            System.out.println("NO APROBADO");
        }
        System.out.println("Matricula: " + MAT);
        System.out.println("Promedio: " + promedio);
    }
}
