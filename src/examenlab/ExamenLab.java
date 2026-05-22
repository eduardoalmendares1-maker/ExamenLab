/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenlab;

import java.util.Scanner;

/**
 *
 * @author LENOVO
 */
public class ExamenLab {
    public static boolean Resultado2(String cadena1,String cadena2){
        for(int i = 0;i <= cadena1.length()- cadena2.length();i++){
            String sub=cadena1.substring(i,i + cadena2.length());
            if(sub.equals(cadena2)){
                return true;
            }
        }
        return false;
    }
    public static String Resultado3(String texto,String palabra, String rem){
        String res3="";
        for(int i =0;i<texto.length();i++){
            boolean k=true;
            for(int j=0;j<palabra.length();j++){
                if(texto.charAt(i+j) != palabra.charAt(j)){
                    k=false;
                    break;
                }
            }
                if(k){
                    res3+=rem;
                    i+=palabra.length()-1;
                }else{
                    res3+=texto.charAt(i);
            
        }
                
    }
        return res3;
    }
    public static void main(String[] args) {
        Scanner e = new Scanner(System.in);
        System.out.println("||||||Menu:|||||");
        System.out.println("1. Conversion de Binario a Decimal");
        System.out.println("2. Contains Manual");
        System.out.println("3. Reemplazo de Plabras");
        System.out.println("4. END ");
        System.out.println("Seleccione una opcion:");
        int menu = e.nextInt();
    
         switch(menu){
             case 1:
                 System.out.println("1. Conversion de Binario a Decimal");
                 break;
                 
             case 2:
                 System.out.println("2. Contains Manual");
                 e.nextLine();
                 System.out.println("Ingrese caadena 1:");
                 String cadena1=e.nextLine();
                 System.out.println("Ingrese cadena 2:");
                 String cadena2=e.nextLine();
                 boolean buscar =Resultado2(cadena1,cadena2);
                 if(buscar){
                     System.out.println("La cadena principal si con tiene la subcadena.");
                     
                 }else{
                     System.out.println("La cadena principal no contiene la subcadena.");
                     
                 
                 }
                 break;
                 
             case 3:
                 System.out.println("3. Reemplazo de Plabras");
                 e.nextLine();
                 System.out.println("Ingrese el texto:");
                 String texto = e.nextLine();
                 System.out.println("Ingrese la palabraa buscar:");
                 String palabra = e.nextLine();
                 System.out.println("Ingrese la palabra de reemplazo:");
                 String rem = e.nextLine();
                 String res3=Resultado3(texto,palabra,rem);
                 System.out.println("Resultado:"+res3);
                 break;
                 
             case 4:
                 System.out.println("4. END ");
                 break;
            
             default:
                 System.out.println("Invalido");
                 break;
                 
         }
               
    }
}