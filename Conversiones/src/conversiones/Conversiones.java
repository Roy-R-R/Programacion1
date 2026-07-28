/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conversiones;

import java.util.Scanner;

/**
 *
 * @author Roy
 */
public class Conversiones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner teclado = new Scanner(System.in);
        System.out.println("Conversiones");
    //Variables
    int pulgadas = 0;
    double resultadoCM = 0;
    double kilometros = 0;
    double millas = 0;
    double celsius = 0;
    double fahrenheit = 0;
            
    pulgadas = 10;// los datos van de derecha a izquierda
    resultadoCM = pulgadas * 2.54;
    System.out.printf("%d pulgadas es igual a %.2f cm ", pulgadas, resultadoCM);
    pulgadas = 32;
    resultadoCM = pulgadas * 2.54;
    System.out.printf("%.2f cm es igual a %d pulgadas", resultadoCM, pulgadas);
    System.out.println("Cuantos kilometros hay de TGU -SPS?");    
    kilometros = teclado.nextDouble();
    millas = kilometros / 1.6;
    System.out.printf("%.2f km es igual a %.2f millas ", kilometros,millas);
    System.out.println("Cuantos grados Fahrenheit quieres convertir a grados Celsius?");
    fahrenheit = teclado.nextDouble();
    celsius = (fahrenheit-32)*5/9;
    System.out.printf("%.2f Grados fahrenheit es igual a %2f Grados celsius", fahrenheit,celsius);
    
    }//Fin de Main
    
}//Fin de clase 
