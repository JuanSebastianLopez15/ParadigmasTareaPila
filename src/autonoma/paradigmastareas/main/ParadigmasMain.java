/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package autonoma.paradigmastareas.main;

import autonoma.paradigmastareas.models.MiPila;
import java.util.Scanner;

/**
 *
 * @author Asus
 */
public class ParadigmasMain {
    public static void main(String[] args) {
        Scanner scaner = new Scanner(System.in);
        System.out.print("Ingresa la expresion: ");
        String expresion = scaner.nextLine();
        MiPila<Character> pila = new MiPila<>();
        boolean balanceada = true;
        
        for (int i = 0; i < expresion.length(); i++) {
            char caracter = expresion.charAt(i);
            
            if (caracter == '(') {
                pila.push(caracter);
            } else if (caracter == ')') {
                if (pila.isEmpty()) {
                    balanceada = false;
                    break;
                }
                pila.pop();
            }
        }
        
        if (!pila.isEmpty()) {
            balanceada = false;
        }
        
        System.out.println("Expresion balanceada: " + balanceada);
    }
}
