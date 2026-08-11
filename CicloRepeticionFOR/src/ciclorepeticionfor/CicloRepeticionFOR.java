/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ciclorepeticionfor;

import java.util.Scanner;

/**
 *
 * @author RoyRo

 */
   
public class CicloRepeticionFOR {

    /**
     * @param args the command line arguments
     */ /* /1. Implementar ciclo de repeticion FOR
            2. Uso de CONSTANTES
            3.
        */  //Se quiere contabilizar la cantidad de minutas que se entregan a los ninios y ninias en una fiesta.
            //Con ello sacar el porcentaje de cuantos fueron ninios y ninias.
    public static void main(String[] args) {
        // TODO code application logic here

        // Declaración de variables
        Scanner sc = new Scanner(System.in);

        final int TOTAL = 20;
        int numVarones = 0;
        int numMujeres = 0;
        char seleccion = 'a';
        double porcentaje = 0;

        // Primer ciclo FOR
        for (int i = 0; i < TOTAL; i++) {

            System.out.println("Quien viene por minuta?");
            System.out.println("V: Varon / M: Mujer");
            System.out.print("Respuesta: ");

            seleccion = sc.next().toUpperCase().charAt(0);

            switch (seleccion) {

                case 'V':
                    System.out.println("Varon comiendo minuta");
                    numVarones++;
                    break;

                case 'M':
                    System.out.println("Mujer comiendo minuta");
                    numMujeres++;
                    break;

                default:
                    System.out.println("Seleccion no valida");
                    break;
            }
        }

        // Segundo ciclo FOR
        for (int i = 2; i < 22; i += 2) {
            System.out.printf("Valor: %d%n", i);
        }

        // Mostrar resultados
        System.out.println("\n--- Resultados ---");

        System.out.println("Cantidad de varones: " + numVarones);
        System.out.println("Cantidad de mujeres: " + numMujeres);

        // Porcentaje de varones
        System.out.println("\nPorcentaje de varones");
        porcentaje = (double) numVarones / TOTAL * 100;
        System.out.printf("Porcentaje: %.2f%%%n", porcentaje);

        // Porcentaje de mujeres
        System.out.println("\nPorcentaje de mujeres");
        porcentaje = (double) numMujeres / TOTAL * 100;
        System.out.printf("Porcentaje: %.2f%%%n", porcentaje);

        
    }
}

      
  
    

