/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller.de.programacio.pkg2;

/**
 *
 * @author Christ-son
 */
public class punto_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Crea un programa que muestre los primeros 5 múltiplos de un número almacenado en una variable usando un
        //ciclo while.
        
        byte numero = 5;
        byte i  = 1; 
        while(i<6) {
            int multiplos = numero * i;
            i++;
            System.out.println("los multiplos del numero son: " + multiplos);
        }
       
    }
    
}
