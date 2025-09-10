/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicioresuelto4;
import java.util.Scanner;

public class EjercicioResuelto4 {

    public static void main(String[] args) {
        
    Scanner Leer = new Scanner(System.in);
    System.out.println("Ingrese la edad de Juan: ");
    double edjuan = Leer.nextDouble();
    double edalber = Calculos.calcular_edalber(edjuan);
    double edana = Calculos.calcular_edana(edjuan);
    double edmama = Calculos.calcular_edmama(edjuan, edalber, edana);
    System.out.println("La edad de Juan es: " + edjuan);
    System.out.println("La edad de Alber es: " + edalber);
    System.out.println("La edad de Ana es: " + edana);
    System.out.println("La edad de la mama es: " + edmama);
    
    }
}
