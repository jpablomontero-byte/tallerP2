/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller.de.programacio.pkg2;

/**
 *
 * @author Christ-son
 */
public class punto_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       // *(Escribe un programa que almacene en variables datos del usuario como su nombre, edad y salario mensual.
       //  Luego, el programa debe calcular y mostrar:
        // 1. el salario anual del usuario.
       //2. El doble de su edad.
        //3. Un mensaje que incluya su nombre y los datos calculados.}
        
        
        String name = " Angel David ";
        byte edad = 32;
        int salario = 1400000;
        
        long salario_anual = salario * 12;
       byte doble_edad = (byte) (edad * 2);
        
        System.out.println("El nombre de el usuario es: "+ name);
        System.out.println("El doble de su edad es:" + doble_edad);
        System.out.println(" El salario anual es: "+ salario_anual); 
      
        
        
        
        
        
    }
    
}
