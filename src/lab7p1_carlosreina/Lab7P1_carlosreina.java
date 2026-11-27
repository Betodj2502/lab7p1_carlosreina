/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab7p1_carlosreina;

import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author betob
 */
public class Lab7P1_carlosreina {

    /**
     * @param args
     */
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int opc = -1;
        while (opc != 0) {
            System.out.println("--Menu de Principal--");
            System.out.println("0. Salir");
            System.out.println("1.Estacion Meteorologica");
            System.out.println("2.Combitriz");
            System.out.println("3.Treasure Hunt");
            System.out.println("Ingrese su opcion: ");
            opc = leer.nextInt();

            switch (opc) {
                case 0:
                    System.out.println("Saliendo del Programa");
                    break;
                case 1:
                    Ejercicio1(leer);
                    break;
                case 2:
                    Ejercicio2(leer);
                    break;
                case 3:
                    Ejercicio3(leer);
                    break;

                default:
                    System.out.println("Opcion invalida.");
                    break;

            }
            System.out.println("");
        }

    }

    public static void Ejercicio1(Scanner leer) {

        int min, max;

        System.out.println("Ejercicio 1 - Estacion Meteorologica");

        System.out.println("Ingrese temperatura minima (0 a 45): ");
        min = leer.nextInt();

        System.out.println("Ingrese temperatura maxima (0 a 45): ");
        max = leer.nextInt();

        while (min < 0 || min > 45 || max < 0 || max > 45 || min >= max) {
            System.out.println("Temperaturas Invalidas.");

            System.out.println("Ingrese temperatura minima (0 a 45): ");
            min = leer.nextInt();

            System.out.println("Ingrese temperatura maxima (0 a 45): ");
            max = leer.nextInt();
        }
        int[] temperaturas = GenerarTemperaturas(min, max);
        System.out.println("Temperaturas registradas (hora 0 a 23): ");
        PrintArray(temperaturas);

        System.out.println("La Cantidad de picos es: " + ContarPicos(temperaturas));
        
        System.out.println("La racha ,as larga de aumentos es: " + RachasMasLarga (temperaturas));
        
        System.out.println("Diferencias entre horas: ");
        PrintArray(Diferencias(temperaturas));
        
        
        
        

    }

    private static int[] GenerarTemperaturas(int min, int max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void PrintArray(int[] temperaturas) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static String ContarPicos(int[] temperaturas) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static String RachasMasLarga(int[] temperaturas) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static int[] Diferencias(int[] temperaturas) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
