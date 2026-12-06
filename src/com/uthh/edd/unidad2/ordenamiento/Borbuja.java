/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.ordenamiento;

/**
 *
 * @author cesar 4C
 */
public class Borbuja {
    public static void main(String[] args) {
        int[] arreglo ={52,35,67,25,10,98};
        
        System.out.println("\nordenamiento burbuja\n" );
        MostrarEnConsola(arreglo);
        ordenamientoBurbuja(arreglo);
        MostrarEnConsola(arreglo);
        System.out.println("\nordenamiento burbuja mejorado\n" );
        arreglo =new int[]{52,35,67,25,10,98};
        MostrarEnConsola(arreglo);
        ordenamientoBurbujaMejorado(arreglo);
        MostrarEnConsola(arreglo);
    }
        public static void ordenamientoBurbuja(int[] arreglo){
        for (int i = 0; i < arreglo.length - 1; i++) {
            for (int j = 0; j < arreglo.length - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }
    }
    
    public static void ordenamientoBurbujaMejorado(int[] arreglo){
        for (int i = 0; i < arreglo.length - 1; i++){
            boolean bandera = false;
            for (int j = 0; j < arreglo.length - 1 - i; j++){
                if (arreglo[j] > arreglo[j + 1]) {
                    bandera = true;
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
            if (!bandera){
                break; 
            }
        }
    }
    public static void MostrarEnConsola(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++){
            System.out.print(arreglo[i] +" ");    
        }
        System.out.println();
    }
}
