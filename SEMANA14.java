/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana14;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class SEMANA14 {
 public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("--- CALCULADORA DE PROMEDIOS ---");
        System.out.print("Ingrese la nota 1: ");
        double n1 = teclado.nextDouble();
        System.out.print("Ingrese la nota 2: ");
        double n2 = teclado.nextDouble();
        System.out.print("Ingrese la nota 3: ");
        double n3 = teclado.nextDouble();
        double resultadoFinal = calcularPromedio(n1, n2, n3);
        System.out.println("\nEl promedio final es: " + resultadoFinal);
        if (resultadoFinal >= 7) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Reprobado");
        }
    }
    private static double calcularPromedio(double n1, double n2, double n3) {
        double promedio;
        promedio = (n1+n2+n3)/3;
        return promedio;
    }
}

