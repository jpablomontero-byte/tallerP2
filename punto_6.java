/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller.de.programacio.pkg2;

/**
 *
 * @author Christ-son
 */
public class punto_6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /**Desarrolla un programa que permita registrar las calificaciones de 3 estudiantes en 3 asignaturas. Luego, debe
mostrar:
* 1. La calificación promedio de cada estudiante.
2. La calificación promedio de cada asignatura.*/
        
        int[][] matriz;
        matriz = new int [3][3];
        matriz [0][0] = (int) 30;
         matriz [0][1] = (int) 40;
          matriz [0][2] = (int) 20;
         matriz [1][0] = (int) 20; 
          matriz [1][1] = (int) 30;
           matriz [1][2] = (int) 20;
         matriz [2][0] = (int) 30;
          matriz [2][1] = (int) 40;
           matriz [2][2] = (int) 10;
        int calificacion_1 = (int) ((int) matriz[0][0] + matriz[0][1] + matriz [0][2])/3 ; 
        int calificacion_2 =  (int) ((int) matriz [1][0]+ matriz[1][1]+ matriz [1][2])/3;
        int calificacion_3 =  (int) ((int) matriz [2][0]+ matriz[2][1]+ matriz [2][2])/3;
        int promedio_1 =  (int) ((int) matriz [0][0]+ matriz[1][0]+ matriz [2][0])/3;
        int promedio_2 =  (int) ((int) matriz [0][1]+ matriz[1][1]+ matriz [2][1])/3;
        int promedio_3 =  (int) ((int) matriz [0][2]+ matriz[1][2]+ matriz [2][2])/3;
           System.out.println("La calificacion del estudiante 1:  " + calificacion_1+ " /100");
         System.out.println("La calificacion del estudiante 2:  " + calificacion_2+ "/100");
          System.out.println("La calificacion del estudiante 3:  " + calificacion_3+"/100");
      System.out.println("El promedio de la asignatura Naturales es:  " + promedio_1);
        System.out.println("El promedio de la asignatura Socailes es:  " + promedio_2);
          System.out.println("El promedio de la asignatura Matematica es:  " + promedio_3);
        
        }
        }
        
        
    
    

