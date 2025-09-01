
package com.mycompany.primerospasosconjava;

public class PrimerosPasosConJava {

    public static void main(String[] args) {
        System.out.println("Hola mundo!");
        System.out.println("soy el desarrollador backend juanfer");
        System.out.println("y los saludo desde java");
               
    
         // manipulacion de variables
         
         //manipular los datos de un estudiante
         
         //creacion de variables
         String nombre;
         int documento;
         byte edad;
         String direccion;
         short anioDeNacimiento;
         char sexo;
         int telefono;
         String grado;
         double estatura;
         double peso;
         
         // ingresar datos en las variables 
         
         nombre = "pedro sanchez";
         documento = 1020569873;
         direccion = "cll 22 # 67 - 78";
         edad = 35;
         anioDeNacimiento = 1990;
         sexo = 'N';
         telefono = 25632389;
         grado = "11°2";
         estatura = 1.89;
         peso = 70;
         
         
         //mostrar los datos almacenados en las variables
         System.out.println(" el estudiante "+nombre+
         " \n esta identificado con cc; "+documento+
         " \n vive en la direccion "+direccion+
         " \n tiene "+ edad + " años "+
         " \n es modelo "+anioDeNacimiento+
         " \n lo puedes contactar al telefono "+telefono+
         " \n y tiene una estatura "+estatura+
         " \n su peso es: "+peso+
         " \n y su indice de masa corporal es: "+
                 (peso/(estatura * estatura)));
         
                 
                 
       
       
                
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    }
}
