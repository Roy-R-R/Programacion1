/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package defensacorporativa;

import java.util.Scanner;

/**
 *
 * @author RoyRo
 */
public class DefensaCorporativa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        final int SERVIDORES = 8;
        final int FILA = 4;
        final int COLU = 4;

        int[] cantidadIntentos = new int[SERVIDORES];
        int sumaAtaques = 0;
        int posicionServidor = 0;
        double promedio = 0;

        int[][] nivelAmenaza = new int[FILA][COLU];

        // Ingreso de cantidad de intentos por servidor
        for (int i = 0; i < SERVIDORES; i++) {

            System.out.print("Ingresa cantidad de intentos: ");
            cantidadIntentos[i] = ValidacionNumeroIngresado(scan);

        }//Fin Ciclo For

        // Procesamiento de los datos
        sumaAtaques = TotalAtaquesRepelidos(cantidadIntentos);
        posicionServidor = ServidorMasAtacado(cantidadIntentos);
        promedio = CalculoPromedio(sumaAtaques, SERVIDORES);

        // Impresión de resultados
        ImpresionResultados(sumaAtaques, posicionServidor, promedio);

        // Ingreso de niveles de amenaza
        nivelAmenaza = IngresoDatosAmenaza(scan, FILA, COLU);

        // Mostrar niveles de amenaza
        MostrarNivelesAmenaza(nivelAmenaza);

    }//Fin de Main


    public static int ValidacionNumeroIngresado(Scanner sc) {

        int datoTemporal = 0;

        do {

            System.out.println("Lectura de Dato");
            System.out.print("Lectura: ");

            datoTemporal = sc.nextInt();

            if (datoTemporal < 0) {

                System.out.println("Valor Ingresado");
                System.out.println("No puede ser negativo");
                System.out.println("Ingrese Nuevamente Dato");
                System.out.println("---------------");

            }

        } while (datoTemporal < 0);

        return datoTemporal;

    }//Fin de Funcion ValidacionNumeroIngresado


    public static int TotalAtaquesRepelidos(int[] arregloAtaques) {

        int acumulador = 0;

        for (int i = 0; i < arregloAtaques.length; i++) {

            acumulador += arregloAtaques[i];

        }//Fin Ciclo For

        return acumulador;

    }//Fin TotalAtaquesRepelidos


    public static int ServidorMasAtacado(int[] arregloAtaques) {

        int indice = 0;
        int mayorAtaque = 0;

        for (int i = 0; i < arregloAtaques.length; i++) {

            if (arregloAtaques[i] > mayorAtaque) {

                mayorAtaque = arregloAtaques[i];
                indice = i;

            }//Fin if

        }//Fin for

        return indice;

    }//Fin funcion ServidorMasAtacado


    public static double CalculoPromedio(
            int totalIntentos,
            int totalServidores) {

        double promedio = 0;

        promedio = (double) totalIntentos / totalServidores;

        return promedio;

    }//Fin CalculoPromedio


    public static void ImpresionResultados(
            int Total,
            int posicionServidor,
            double promedio) {

        System.out.println("La suma total de los ataques es: ");
        System.out.println(Total);

        System.out.println("La posicion del servidor es: ");
        System.out.println(posicionServidor);

        System.out.println("El promedio es: ");
        System.out.println(promedio);

    }//Fin ImpresionResultados


    public static int[][] IngresoDatosAmenaza(
            Scanner scan,
            int fil,
            int col) {

        int[][] arregloTemp = new int[fil][col];

        for (int i = 0; i < fil; i++) {

            for (int j = 0; j < col; j++) {

                System.out.print(
                        "Ingrese nivel de amenaza [" + i + "][" + j + "]: ");

                arregloTemp[i][j] = scan.nextInt();

            }//Fin COLUMNA

        }//Fin FILA

        return arregloTemp;

    }//Fin Funcion IngresoDatosAmenaza


    public static void MostrarNivelesAmenaza(int[][] arreglo) {

        for (int i = 0; i < arreglo.length; i++) {

            System.out.println("----------------------");

            for (int j = 0; j < arreglo[i].length; j++) {

                System.out.printf("|%d\t", arreglo[i][j]);

            }//Fin Columna

            System.out.print("|");
            System.out.println("\n----------------------");

        }//Fin Fila

    }//Fin Funcion MostrarNivelesAmenaza

}//Fin de Class