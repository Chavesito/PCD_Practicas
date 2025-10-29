/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usapila;

/**
 *
 * @author Leonardo Chavez
 */
public class PilaLenta implements IPila {

    private int cima;
    private int capacidad;
    private int numelementos;
    private Object[] datos;
    private CanvasPila canvas;

    public PilaLenta(int capacidad) {
        this.capacidad = capacidad;
        this.cima = 0;
        this.numelementos = 0;
        this.datos = new Object[capacidad];
    }

    public void setCanvas(CanvasPila canvas) {
        this.canvas = canvas;
    }

    public boolean pilavacia() {
        return numelementos == 0;
    }

    public boolean pilallena() {
        return numelementos == capacidad;
    }

    public int GetNum() {
        return numelementos;
    }

    public synchronized void Apila(Object elemento) throws Exception {
        if (pilallena()) {
            Thread.sleep(100);
            if (canvas != null) canvas.avisa("PILA LLENA");
            throw new Exception("La pila está llena");
        }

        Thread.sleep(100);
        datos[cima] = elemento;

        Thread.sleep(100);
        cima++;

        Thread.sleep(100);
        numelementos++;

        if (canvas != null) {
            canvas.representa(datos, cima, numelementos);
        }
    }

    public synchronized Object Desapila() throws Exception {
        if (pilavacia()) {
            Thread.sleep(100);
            if (canvas != null) canvas.avisa("PILA VACÍA");
            throw new Exception("La pila esta vacia");
        }

        Thread.sleep(100);
        cima--;

        Thread.sleep(100);
        numelementos--;

        Thread.sleep(100);
        Object elemento = datos[cima];
        datos[cima] = null;

        if (canvas != null) canvas.representa(datos, cima, numelementos);
        
        return elemento;
    }

    public Object Primero() throws Exception {
        if (pilavacia()) {
            if (canvas != null) canvas.avisa("PILA VACÍA");
            throw new Exception("La pila está vacía");
        }

        return datos[cima - 1];
    }
}
