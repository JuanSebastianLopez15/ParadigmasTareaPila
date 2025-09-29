/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package autonoma.paradigmastareas.models;

/**
 *
 * @author Asus
 */
public class MiPila <T>{
    private Nodo<T> tope;

    public MiPila() {
        this.tope = null;
    }

    public void push(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        nuevo.siguiente = tope;
        tope = nuevo;
    }

    public T pop() {
        if (isEmpty()) {
            return null;
        }
        T dato = tope.dato;
        tope = tope.siguiente;
        return dato;
    }

    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return tope.dato;
    }

    public boolean isEmpty() {
        return tope == null;
    }
}
