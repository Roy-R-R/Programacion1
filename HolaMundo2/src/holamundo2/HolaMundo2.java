/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package holamundo2;

/**
 *
 * @author Roy
 */
public class HolaMundo2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    System.out.println("Hola");
    System.out.println("Este es mi primer programa en JAVA!!");
    System.out.println("Vamos a que ver que tal");
    System.out.print("Vamos camino a");
    System.out.print("la clase de progra!");
    System.out.printf("Tu apellido es %S","Rodriguez");
    System.out.println("");
    System.out.printf("%s Tu apellido es", "Rodriguez");
    System.out.println("");
    System.out.printf("%s Tu apellido es",  "Rodriguez");
    System.out.println("hola \n este es \n nuevo \n dia");
    System.out.println("hola \t este es \t nuevo \t dia");
    //Variables
    int edad; //Tipo entero
    double peso; //Tipo decimal
    char inicial; //Tipo character
    String nombre; //Tipo cadena
    boolean estado; //Tipo estado
    
    
    edad = 21;
    peso = 72;
    inicial = 'R'; //alt + 39 ->'
    nombre = "Roy";
    
System.out.printf("Tengo %d años%n", edad);
System.out.printf("Peso %.1f kilos%n", peso);
System.out.printf("Dime %c por mi inicial%n", inicial);
System.out.printf("%s es mi nombre%n", nombre);
    }//Fin de Main
}//Fin de Class