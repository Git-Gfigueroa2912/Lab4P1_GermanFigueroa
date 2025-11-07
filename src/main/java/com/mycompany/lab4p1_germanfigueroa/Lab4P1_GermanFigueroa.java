/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.lab4p1_germanfigueroa;

import java.util.Scanner;

/**
 *
 * @author gafm2
 */
public class Lab4P1_GermanFigueroa {

    public static void main(String[] args) {
        int opcion = 0;
        do {
            Scanner entrada = new Scanner(System.in);
            System.out.println("BIENVENIDO AL MENU");
            System.out.println("1. Sumatoria de Binarios");
            System.out.println("2. Contenedor de Conectores");
            System.out.println("3. Valor de un String");
            System.out.println("0. Salir");
            System.out.println("Ingrese una opcion: ");
            opcion = entrada.nextInt();
            
            if(opcion == 1);
               System.out.println("Sumatoria de Binarios");
               
               System.out.println("Ingrese el primer numero: ");
               int num1 = entrada.nextInt();
               System.out.println("Ingrese el segundo numero: ");
               int num2 = entrada.nextInt();
               String valor = "";
               if(num1 == num2){
                   for(int i = 0; i <= num1; i++){
                       int valor1 = num1;
                       int valor2 = num2;
                       int codigo1 = (int) valor1;
                       int codigo2 = (int) valor2;
                       String acumulador = "";
                       if(codigo1 == 49 || codigo1 == 48 || codigo2 == 48 || codigo2 == 49){
                           if(codigo1 == 48 || codigo2 == 48){
                               valor = "0";
                               acumulador = valor1+acumulador;
                               System.out.println("acumulador");
                               
                           }else if((codigo1 == 48 && codigo2 == 49) || (codigo2 == 49 && codigo2 == 48)){
                               valor = "1";
                           }else if(codigo1 == 49 && codigo2 == 49){
                               valor = "0";
                       }
                       acumulador = valor + acumulador;
                       System.out.println("La sumatoria es: " +acumulador);
                   }else{
                      System.out.println("El numero tiene caracteres invalidos");  
                   }
               }
               
           } 
    }while (opcion != 0);
  }
}    
