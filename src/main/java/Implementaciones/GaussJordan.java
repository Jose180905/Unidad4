/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

import java.util.Scanner;

/**
 * Clase que implementa el método de Gauss-Jordan para resolver sistemas de ecuaciones lineales.
 * Permite ingresar los valores desde el teclado o recibir una matriz aumentada.
 * 
 * @author josem
 */
public class GaussJordan {

    /**
     * Resuelve un sistema de ecuaciones lineales mediante el método de Gauss-Jordan.
     * 
     * @param matrizAumentada Matriz aumentada del sistema (n x (n+1))
     * @return Un arreglo con las soluciones del sistema.
     */
    public double[] gaussJordan(double[][] matrizAumentada) {
        int n = matrizAumentada.length;

        for (int i = 0; i < n; i++) {
            // Buscar un pivote válido (si es 0, intercambiar filas)
            if (matrizAumentada[i][i] == 0) {
                for (int k = i + 1; k < n; k++) {
                    if (matrizAumentada[k][i] != 0) {
                        double[] temp = matrizAumentada[i];
                        matrizAumentada[i] = matrizAumentada[k];
                        matrizAumentada[k] = temp;
                        break;
                    }
                }
            }

            double pivote = matrizAumentada[i][i];
            if (pivote == 0) {
                System.out.println("️Error: pivote cero encontrado, el sistema puede no tener solución única.");
                return null;
            }

            // Normalizar la fila (hacer pivote = 1)
            for (int j = 0; j <= n; j++) {
                matrizAumentada[i][j] /= pivote;
            }

            // Eliminar los demás valores de la columna
            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = matrizAumentada[k][i];
                    for (int j = 0; j <= n; j++) {
                        matrizAumentada[k][j] -= factor * matrizAumentada[i][j];
                    }
                }
            }
        }

        // Extraer soluciones
        double[] soluciones = new double[n];
        for (int i = 0; i < n; i++) {
            soluciones[i] = matrizAumentada[i][n];
        }

        return soluciones;
    }

    /**
     * Permite al usuario ingresar los valores de la matriz aumentada desde teclado.
     * 
     * @return Una matriz aumentada (n x (n+1)) con los datos del sistema.
     */
    public double[][] leerMatrizDesdeConsola() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de ecuaciones (n): ");
        int n = sc.nextInt();

        double[][] matriz = new double[n][n + 1];

        System.out.println("\nIngrese los coeficientes de cada ecuación:");
        for (int i = 0; i < n; i++) {
            System.out.println("Ecuación " + (i + 1) + ":");
            for (int j = 0; j <= n; j++) {
                if (j == n)
                    System.out.print("Término independiente b" + (i + 1) + ": ");
                else
                    System.out.print("a" + (i + 1) + (j + 1) + ": ");
                matriz[i][j] = sc.nextDouble();
            }
        }

        return matriz;
    }

    /**
     * Imprime la matriz en consola.
     */
    public void imprimirMatriz(double[][] matriz) {
        for (double[] fila : matriz) {
            for (double valor : fila) {
                System.out.printf("%10.6f ", valor);
            }
            System.out.println();
        }
    }

    /**
     * Ejemplo de uso con entrada por consola.
     */
    public static void main(String[] args) {
        GaussJordan gj = new GaussJordan();
        double[][] matriz = gj.leerMatrizDesdeConsola();

        System.out.println("\nMatriz aumentada inicial:");
        gj.imprimirMatriz(matriz);

        double[] resultado = gj.gaussJordan(matriz);

        if (resultado != null) {
            System.out.println("\nSoluciones:");
            for (int i = 0; i < resultado.length; i++) {
                System.out.printf("x%d = %.6f%n", (i + 1), resultado[i]);
            }
        }
    }
}