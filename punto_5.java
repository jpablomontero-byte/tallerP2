/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller.de.programacio.pkg2;

/**
 *
 * @author Christ-son
 */
public class punto_5 {

    /**
     */
        // Escribe un programa que tenga una función llamada calcular_area_rectangulo (base, altura), que reciba la base y la altura de
        //un rectángulo y retorne su área.
    public static int area_rectangulo(int base , int altura ) {
    int area = base * altura ;
    return area;

        
    }
    
    public static void main(String[] args){
    int base = 15;
    int altura = 20;
    
    int area = area_rectangulo(base, altura);
    System.out.println("el area del rectangulo es: " + area);
    }
    
}
