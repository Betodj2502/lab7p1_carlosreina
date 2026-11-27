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
        
        System.out.println("La racha ,as larga de aumentos es: " + RachaMasLarga(temperaturas));
        
        System.out.println("Diferencias entre horas: ");
        PrintArray(Diferencias(temperaturas));
    }
    public static int[] GenerarTemperaturas(int min, int max) {
        Random random = new Random();
        int [] temperaturas = new int[24];
        
        for (int i = 0; i < 24; i++) {
            temperaturas[i] = random.nextInt(max - min + 1) + min;
        }
        return temperaturas;
    }
    public static int ContarPicos(int[] temperaturas) {
        int picos = 0;
        for (int i = 1; i < 23; i++) {
            if (temperaturas[i] > temperaturas[i - 1] && temperaturas[i] > temperaturas[i +1]) {
                picos = picos +1;
                
            }
        }
        return picos;
    }
    public static int RachaMasLarga(int[] temperaturas){ 
        int racha = 0;
        int mayor = 0;
        for (int i =1; i < 24; i++) {
            if (temperaturas[i] > temperaturas[i - 1]) {
                racha = racha + 1;
                if (racha > mayor) {
                    mayor = racha;
                }
                else {
                    racha = 0;
                }
            }
            return mayor;
        }
    }
    public static int[] Diferencias(int[] temperaturas) {
            int[] diferencias = new int[23];
            
            for (int i = 0; i < 23; i++) {
                
                diferencias[i] = temperaturas[i +1] - temperaturas[i];   
            }
            return diferencias;
        }
        public static void Ejercicio2(Scanner leer) {
            
        }
        public static void Ejercicio3(Scanner leer) {
            
        }

    private static void PrintArray(int[] Diferencias) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
        
    }
 
