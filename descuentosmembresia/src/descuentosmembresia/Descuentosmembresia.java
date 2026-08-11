/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package descuentosmembresia;

import java.util.Scanner;

/**
 *
 * @author Roy
 */
public class Descuentosmembresia {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner sc = new Scanner(System.in); 
    
   //Aqui van las variables
   char membresia = 's';
   int edad = 0;
   double descuento = 0;
   double precio = 0;
   
   System.out.print("Ingrese el precio del software: ");
   precio = sc.nextDouble();
    
   System.out.print("Ingrese su edad: ");
   edad = sc.nextInt();
   
   System.out.print("Tiene membresia premium? S=Si N=No: ");
   membresia = sc.next().toUpperCase().charAt(0);
//if de descuento INICIO
   if (edad < 18) {
            descuento = 10;

   } else if (edad >= 18 && edad < 60 && membresia == 'S') {
            descuento = 20;

   } else if (edad >= 18 && edad < 60 && membresia == 'N') {
            descuento = 5;

   } else if (edad >= 60 && membresia == 'S') {
            descuento = 25;

   } else {
            descuento = 15;
        }//fin de IF
    //if de descuento FINAL
    double montoDescuento = precio * descuento / 100;
    double total = precio - montoDescuento;

    System.out.printf("Precio original: $%.2f%n", precio);
    System.out.printf("Descuento aplicado: %.2f%%%n", descuento);
    System.out.printf("Monto descontado: $%.2f%n", montoDescuento);
    System.out.printf("Total a pagar: $%.2f%n", total);

    }//fin de main
    
}//fin de class
