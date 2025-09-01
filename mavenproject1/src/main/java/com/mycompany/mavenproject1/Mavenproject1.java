/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

import java.util.Scanner;

/**
 *
 * @author desarrollo
 */
public class Mavenproject1 {

    public static void main(String[] args) {
        
            String product1, product2, product3, product4, product5;
int precioProd1, precioProd2, precioProd3, precioProd4,
        total, precioProd5;
int cantidad = 0; //variable contadora 

double promedio;
Scanner ingreso = new Scanner(System.in);

// ingresar datos en las variables 
            System.out.println("\t bienvenido al sistema de la tienda de don pepe");
            // ingreso de la informacion del primer producto
            System.out.println("favor ingresar el nombre del primer producto");
            product1 = ingreso.nextLine();
            System.out.println("favor ingresar el precio de " +product1);
            precioProd1 = ingreso.nextInt();
            // cantidad = cantidad + 1; // funcionalidad de la variable contadora
            cantidad += 1;
           // ingreso de la informacion del segundo producto 
            ingreso.nextLine();
            System.out.println("favor ingresar el nombre del segundo producto");
            product2 = ingreso.nextLine();
            System.out.println("favor ingresar el precio de " +product2);
            precioProd2 = ingreso.nextInt();
            // cantidad = cantidad + 1; // funcionalidad de la variable contadora
            cantidad += 1;
            // ingreso de la informacion del tercer producto 
            ingreso.nextLine();
            System.out.println("favor ingresar el nombre del tercer producto");
            product3 = ingreso.nextLine();
            System.out.println("favor ingresar el precio de " +product3);
            precioProd3 = ingreso.nextInt();
            // cantidad = cantidad + 1; // funcionalidad de la variable contadora
            cantidad += 1;
            // ingreso de la informacion del cuarto producto 
            ingreso.nextLine();
            System.out.println("favor ingresar el nombre del cuarto producto");
            product4 = ingreso.nextLine();
            System.out.println("favor ingresar el precio de " +product4);
            precioProd4 = ingreso.nextInt();
            // cantidad = cantidad + 1; // funcionalidad de la variable contadora
            cantidad += 1;
            // ingreso de la informacion del quinto producto 
            ingreso.nextLine();
            System.out.println("favor ingresar el nombre del quinto producto");
            product5 = ingreso.nextLine();
            System.out.println("favor ingresar el precio de " +product5);
            precioProd5 = ingreso.nextInt();
            
            // cantidad = cantidad + 1; // funcionalidad de la variable contadora
            cantidad += 1;
                        
            // calcular total
            total = precioProd1 + precioProd2 + precioProd3 + precioProd4 + precioProd5;
            promedio = total / cantidad;
            
            // mostrar resultados 
            
           System.out.println("\n Nombre producto   |   precio  $");
           System.out.println("________________________________");
           System.out.println(product1+ " | " +precioProd1);
           System.out.println(product2+ " | " +precioProd2);
           System.out.println(product3+ " | " +precioProd3);
           System.out.println(product4+ " | " +precioProd4);
           System.out.println(product5+ " | " +precioProd5);
           System.out.println("________________________________");
           System.out.println("total:        "+total);
           System.out.println("promedio:     "+promedio);

            
           
           
           
           
           
           
           
           
           
           
           
           
           
           
    }
}
