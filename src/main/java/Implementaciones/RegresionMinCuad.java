/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;



/**
 *
 * @author josem
 */
public class RegresionMinCuad {

    private GaussJordan solver = new GaussJordan();

    //  DESPLEGAR PUNTOS 
    public String despliegaPuntos(double[][] puntos) {
        StringBuilder sb = new StringBuilder();
        sb.append("Puntos:\n");
        sb.append(String.format("%10s %10s\n", "x", "y"));
        for (double[] p : puntos) {
            sb.append(String.format("%10.6f %10.6f\n", p[0], p[1]));
        }
        sb.append("\n");
        return sb.toString();
    }

    //  REGRESIÓN POLINOMIAL 
    public double[] regresionPolinomial(double[][] puntos, int n) {
        int m = puntos.length;
        double[] sx = new double[2 * n + 1];
        double[] sxy = new double[n + 1];

        // Calcular sumatorias
        for (int i = 0; i < m; i++) {
            double x = puntos[i][0];
            double y = puntos[i][1];
            for (int k = 0; k <= 2 * n; k++) {
                sx[k] += Math.pow(x, k);
            }
            for (int k = 0; k <= n; k++) {
                sxy[k] += y * Math.pow(x, k);
            }
        }

        // Crear matriz aumentada
        double[][] matriz = new double[n + 1][n + 2];
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= n; j++) {
                matriz[i][j] = sx[i + j];
            }
            matriz[i][n + 1] = sxy[i];
        }

        // Resolver con Gauss-Jordan
        return solver.gaussJordan(matriz);
    }

    //  DESPLEGAR POLINOMIO 
    public String despliegaPolinomio(double[] a) {
        StringBuilder sb = new StringBuilder();
        sb.append("Ecuación ajustada:\n");
        sb.append("y = ");
        for (int i = 0; i < a.length; i++) {
            sb.append(String.format("%+.6fx^%d ", a[i], i));
        }
        sb.append("\n\n");
        return sb.toString();
    }

    //  REGRESIÓN LINEAL MÚLTIPLE 
    public double[] regresionLinealMultiple(double[][] puntos) {
        int m = puntos.length;
        int n = puntos[0].length - 1; // número de variables independientes

        double[][] matriz = new double[n + 1][n + 2];

        // Rellenar matriz de sumatorias
        for (int i = 0; i < m; i++) {
            double[] fila = puntos[i];
            double[] x = new double[n + 1];
            x[0] = 1; // término independiente
            for (int j = 1; j <= n; j++) {
                x[j] = fila[j - 1];
            }
            double y = fila[n];

            for (int j = 0; j <= n; j++) {
                for (int k = 0; k <= n; k++) {
                    matriz[j][k] += x[j] * x[k];
                }
                matriz[j][n + 1] += x[j] * y;
            }
        }

        // Resolver con Gauss-Jordan
        return solver.gaussJordan(matriz);
    }

    // DESPLEGAR FUNCIÓN LINEAL 
    public String despliegaFuncionLineal(double[] a) {
        StringBuilder sb = new StringBuilder();
        sb.append("Función ajustada:\n");
        sb.append(String.format("y = %.6f ", a[0]));
        for (int i = 1; i < a.length; i++) {
            sb.append(String.format("%+.6fx%d ", a[i], i));
        }
        sb.append("\n\n");
        return sb.toString();
    }
}
