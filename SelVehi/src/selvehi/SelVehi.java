/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package selvehi;

import java.util.Scanner;

/**
 *
 * @author RoyRo
 */
public class SelVehi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
   Scanner entrada = new Scanner(System.in);
   int cantidadLitros=0;
   char respuestaTipo = '@';
   String respuestaCadena = "John Doe";
        System.out.println("Me dijeron que eres dueño de un vehículo \"Verde\"");
        System.out.println("Tienes que echarle biodiesel");
        System.out.println("Cuantos litros agarra>");
        cantidadLitros = entrada.nextInt();
        if(cantidadLitros>30){
            System.out.println("Es un vehiculo con");
            System.out.println("grandes capacidades");
            System.out.println("Seguro la factura es alta!!");
        }
        System.out.println("");
        entrada.nextLine();// <-- Limpiador de Buffer, se usa cuando habra una entrada de diferente tipo
        System.out.println("Tu vehiculo es Diesel? (x = si, y = no");
        respuestaTipo = entrada.nextLine().charAt(0);
        
        if(respuestaTipo == 'x'){
            System.out.println("Si es diesel verde!!");
            System.out.println("Diesel combinado con ethanol");
            System.out.println("Se saca del maiz");
    }
    else
    
        System.out.println("Uyy... eres anticlimatico");
        System.out.println("Calentamiento Global!!!");
        
        System.out.println("");
        
        System.out.println("Tu carro es energeticamente eficiente?");
        respuestaCadena = entrada.nextLine();
        if(respuestaCadena.equals("si") ){
            System.out.println("Excelente");
            System.out.println("Amigable con el ambiente");
        }
        else{
            System.out.println("Uyy buca que se puede hacer");
            }
        /*
        System.out.printf("Respuesta Ingresada: %s", respuestaCadena);
        
        System.out.println("Tu carro es energeticamente eficiente?");
        respuestaCadena = entrada.nextLine().toUpperCase();
        System.out.printf("Respuesta Ingresada: %s", respuestaCadena);
        
        System.out.println("Tu carro es energeticamente eficiente?");
        respuestaCadena = entrada.nextLine().toLowerCase();
        System.out.printf("Respuesta Ingresada: %s", respuestaCadena);
        */
    }//Fin de Main    
    
    }//Fin de Class
    

