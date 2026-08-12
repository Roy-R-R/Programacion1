/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoraprogra1;

import java.util.Scanner;

/**
 *
 * @author Roy
 */
public class CalculadoraProgra1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        //Variables
        char operador = '%';
        int numeroPrimero = 0;
        int numeroSegundo = 0;
        double resultado =0;
        
        System.out.print("Ingrese el primer numero: ");
            numeroPrimero = sc.nextInt();
            
        System.out.print("Ingrese el segundo numero: ");
            numeroSegundo = sc.nextInt();
            
        System.out.print("Ingrese la operación (+, -, /, *, %): ");
            operador = sc.next().charAt(0);
        
        switch (operador) {

        case '+':
                resultado = numeroPrimero + numeroSegundo;
                System.out.printf("Resultado: %.2f%n", resultado);
                break;

        case '-':
                resultado = numeroPrimero - numeroSegundo;
                System.out.printf("Resultado: %.2f%n", resultado);
                break;

        case '*':
                resultado = numeroPrimero * numeroSegundo;
                System.out.printf("Resultado: %.2f%n", resultado);
                break;
                
        case '/':
                if (numeroSegundo == 0) {
                    System.out.println("No se puede dividir entre cero");
                } else {
                    resultado = (double) numeroPrimero / numeroSegundo;
                    System.out.printf("Resultado: %.2f%n", resultado);
                }
                break;

            case '%':
                if (numeroSegundo == 0) {
                    System.out.println("No se puede calcular el módulo entre cero");
                } else {
                    resultado = numeroPrimero % numeroSegundo;
                    System.out.printf("Resultado: %.2f%n", resultado);
                }
                break;

        default:
        System.out.println("Operador no reconocido. Use los mencionados anteriormente.");
    }//Fin de Switch
        

    }//Fin de Main
    
}//Fin de class
