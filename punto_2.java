package taller.de.programacio.pkg2;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Christ-son
 */
public class punto_2 {
    //Desarrolla un programa que defina una variable numérica entre 1 y 7, que represente un día de la semana (1
//para lunes, 7 para domingo).
//• Si el número es 6 o 7, el programa debe mostrar "Es fin de semana".
//• Si el número está entre 1 y 5, debe mostrar "Es un día laboral".
//• Si el número no está en el rango de 1 a 7, debe mostrar un mensaje de error.
    public static void main(String[] arg){
        byte dia = 6;
      
        if (dia >= 1 && dia <= 5 ) {
            System.out.println("Es un dia laboral");
            if ( dia == 1 ){
                System.out.println("Es lunes");
                
            }else if (dia == 2){
            System.out.println("Es marte");
            }else if (dia == 3){
                System.out.println("Es miercoles");
            }else if (dia == 4){
                System.out.println("Es jueves");
        }else if (dia == 5){
                System.out.println("viernes");
        }
        
        
    
    }else if (dia == 6 || dia == 7) {
        System.out.println("Es fin de semana");
        if(dia == 6 ){
        System.out.println("Es sabado");
        }else if(dia == 7){
        System.out.println("Es domingo ");
        }

        
    }else 
        System.out.println("No valido");
    }
    
}
