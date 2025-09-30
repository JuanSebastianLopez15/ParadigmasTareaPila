/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package autonoma.paradigmastareas.models;

/**
 *
 * @author Juan Sebastian Lopez G
 */
public class MiPila <T>{
    private Nodo<T> nodoActualPila;

    public MiPila() {
        this.nodoActualPila = null;
    }

    public void push(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        nuevo.siguiente = nodoActualPila;
        nodoActualPila = nuevo;
    }

    public T pop() {
        if (isEmpty()) {
            return null;
        }
        T dato = nodoActualPila.dato;
        nodoActualPila = nodoActualPila.siguiente;
        return dato;
    }

    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return nodoActualPila.dato;
    }

    public boolean isEmpty() {
        return nodoActualPila == null;
    }
}
