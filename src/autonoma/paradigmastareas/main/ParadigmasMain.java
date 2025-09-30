/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package autonoma.paradigmastareas.main;

import autonoma.paradigmastareas.models.MiPila;
import java.util.Scanner;

/**
 *
 * @author Juan Sebastian Lopez G
 */
public class ParadigmasMain {
    public static void main(String[] args) {
        Scanner scaner = new Scanner(System.in);
        System.out.print("Ingresa la expresion: ");//Se ingresa la expresion ej: (2*2)
        String datoUsuario = scaner.nextLine();
        MiPila<Character> pila = new MiPila<>();
        boolean balanceada = true;//empieza siendo true, a menos de que cumpla las condiciones de abajo (no este balanciada)
        for (int i = 0; i < datoUsuario.length(); i++) {//Como un string es una cadena de caracteres, almaceno el primer caracter en una variable
            char caracter = datoUsuario.charAt(i);
            if (caracter == '(') {//esa cariable la analizo, si es un parentesis abierto, se crea un nodo y se almacena en la pila
                pila.push(caracter);
            } else if (caracter == ')') {//si es un parentesis cerrado, primero veo si la pila esta vacia, porque en caso de que si, la expresion estaria desvalanciada desde el inicio
                if (pila.isEmpty()) {
                    balanceada = false;
                    break;
                }
                pila.pop();//Si no esta vacia, esta elimina un nodo el cual contiene un parentesis abierto
            }
        }//no se tienen en cuenta los numeros, solo los parentesis, lo cual es el objetivo del ejercicio puesto en clase        
        if (!pila.isEmpty()) {
            balanceada = false;
        }        
        System.out.println("Expresion balanceada: " + balanceada);//Se muestra si la expresion balanciada o no con un true o false
    }
}
