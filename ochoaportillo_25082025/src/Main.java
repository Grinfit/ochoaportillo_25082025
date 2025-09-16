/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author HP
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] edades = new int[10];
        int suma = 0;
        int pares = 0;
        int impares = 0;

        System.out.println("Ingrese las edades de 10 estudiantes:");

        // Codigo para obtener los datos
        for (int i = 0; i < edades.length; i++) {
            System.out.print("Edad " + (i + 1) + ": ");
            edades[i] = sc.nextInt();
            suma += edades[i];

            if (edades[i] % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        // Mostrar resultados
        mostrarResultados(edades, suma, pares, impares);
    }

    // Método con el cual procesaremos y mostraremos resulatados
    public static void mostrarResultados(int[] edades, int suma, int pares, int impares) {
        int total = edades.length;
        double promedio = (double) suma / total;

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Número de registros ingresados: " + total);
        System.out.println("Promedio de edades: " + promedio);
        System.out.println("Cantidad de edades pares: " + pares);
        System.out.println("Cantidad de edades impares: " + impares);
    }
}

