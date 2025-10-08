/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usapila;

/**
 *
 * @author Leonardo Chavez
 */
public class Pila implements IPila {
    private int cima;
    private int capacidad;
    private int numelementos;
    private Object[] datos;
    
    public Pila(int capacidad) {
        this.capacidad = capacidad;
        this.cima = 0;
        this.numelementos = 0;
        this.datos = new Object[capacidad];  
    }
    
    public int GetNum() {
        return numelementos;
    }
    public boolean pilavacia() {
        return numelementos == 0;
    }

    public boolean pilallena() {
        return numelementos == capacidad;
    }
    
    public void Apila(Object elemento) throws Exception {
        if (pilallena()) {
            throw new Exception("La pila está llena");
        } else {
            datos[cima] = elemento;
            cima++;
            numelementos++;
        }
    }
    
    public Object Desapila() throws Exception {
        if (pilavacia()) {
            throw new Exception("La pila está vacía");
        } else {
            Object elemento = datos[cima - 1];
            datos[cima - 1] = null; 
            cima--;
            numelementos--;
            return elemento;
        }
    }
    
    public Object Primero() throws Exception {
        if (pilavacia()) {
            throw new Exception("La pila está vacía");
        } else {
            return datos[cima - 1]; 
        }
    }

}
