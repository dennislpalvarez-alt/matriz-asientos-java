/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ape.semana12;

/**
 *
 * @author user
 */
import java.util.Scanner;
public class APESemana12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int [][] asientos  = new int[3][4];
      
       System.out.print("Ingrese fila de 0 a 2: ");
       int f = sc.nextInt();
       
         System.out.print("Ingrese columna de 0 a 3: ");
       int c = sc.nextInt();
        asientos[f][c] = 1;
         System.out.println("Estado de la sala:");
         for (int i = 0; i <= 2; i++){
         for (int j = 0; j <= 3; j++){
          System.out.print(asientos[i][j]);
         }
         System.out.println();
         }
    }
    
}
