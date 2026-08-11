/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aprobacionmateria;

import java.util.Scanner;

/**
 *
 * @author Roy
 */
public class AprobacionMateria {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
Scanner sc = new Scanner(System.in); 
//Declaracion de variables
        String nombreEstudiante = "a";
        double primerParcial = 0;
        double segundoParcial = 0;
        double promedio = 0;
        
        System.out.print("Ingrese el nombre del estudiante: ");
        nombreEstudiante= sc.nextLine();
        
        System.out.println("Ingrese la nota del primer parcial: ");
        primerParcial=sc.nextDouble();
        
        System.out.println("Ingrese la nota del segundo parcial: ");
        segundoParcial=sc.nextDouble();
        
        promedio = (primerParcial + segundoParcial) /2;
        if(promedio>=65) {
            System.out.println("APROBADO!");
                    }
        else{
                System.out.println("REPROBADO");
                }
        System.out.println("El estudiante: "+ nombreEstudiante);
        System.out.printf(" La nota final es: %.2f%n", promedio);
        
    }//Fin de main
    
}//Fin de Class
