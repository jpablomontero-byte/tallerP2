/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller.de.programacio.pkg2;

/**
 *
 * @author Christ-son
 */
public class punto_3 {
    public static void main(String[] arg){
    //Crea un programa que muestre todos los divisores de un numero definido en variable, además imprima cuantos
    //son
    byte numero = 60;
     int cont= 0;
    for (int i = 1; i < numero+1 ; i++){
    if (numero % i == 0){
        System.out.println("El numero es divisible por:" + i);
       cont++;
    }
    }
    System.out.println("El numero es divisible:"+ cont);
    }
    
}
