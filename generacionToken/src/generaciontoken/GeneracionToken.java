/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package generaciontoken;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author RoyRo
 */
public class GeneracionToken {
   /* * Objetivos 
 * 1. Utilizar el ciclo de repeticion DO - WHILE
 * 2. Uso de Nuevas Librerias
 *      a. Random
 * 3. Uso de Otras Funciones de String
* Desarrollar un algoritmo que me permita registrar
     * un dispositivo y generar un token para su sesion
     * de validacion mientras se esta navegando con dicho dispositivo.
     * 
     * Contexto del problema:
       Un sistema de gestión de red necesita registrar 
      nuevos enrutadores (routers) y asignarles una clave 
        de sesión única generada aleatoriamente. 
        
       Sin embargo, el canal de comunicación tiene "ruido",
       por lo que la generación de la clave no siempre 
       es constante.
     */
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        

        Scanner sc = new Scanner(System.in);
        Random RD = new Random();
        //Aqui abajo van las variables
        String nombreEquipo;
        boolean longitudCorrecta;
        boolean prefijoCorrecto;
        boolean validacionCorrecta;
        int tipoCarater = 0;
        int numeroToken = 0;
        char letraToken = 'a';
        do {
            System.out.println("Ingrese el nombre de su equipo:");
            nombreEquipo = sc.nextLine().toUpperCase();

            System.out.printf("\nNombre del equipo: %s\n", nombreEquipo);

            longitudCorrecta = nombreEquipo.length() == 8;

            prefijoCorrecto = nombreEquipo.startsWith("RT")
                    || nombreEquipo.startsWith("SW");

            validacionCorrecta = longitudCorrecta && prefijoCorrecto;

        } while (!validacionCorrecta);

        System.out.println("Registro Correcto");
        Object[] token;
        while(token.length()<12){
            tipoCaracter = RD.nextInt(2);
            
            if (tipocaracter == 0){
                numerotoken = RD.nextInt(10);
                token = token + numeroToken; 
        }
            letraToken = (char) (rd.nextInt(26)+65);//casting conversion temporal de entero a double
        }//end else
        System.out.printf("token es: %s", token);
    }//Fin de Main
    
}//Fin de Class
