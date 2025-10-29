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
        int intentos = 0;

        while (pilallena()) {
            intentos++;
            if (intentos >= 3) {
                if (canvas != null) {
                    canvas.avisa("PILA LLENA");
                }
                throw new Exception(Thread.currentThread().getName() + " no pudo apilar después de 3 intentos");
            }

            System.out.println(Thread.currentThread().getName() + " espera para apilar (intento " + intentos + ")");
            wait();
        }

        datos[cima] = elemento;
        cima++;
        numelementos++;

        System.out.println(Thread.currentThread().getName() + " apiló: " + elemento);

        if (canvas != null) {
            canvas.representa(datos, cima, numelementos);
        }

        notifyAll(); 
    }

    public synchronized Object Desapila() throws Exception {
        int intentos = 0;

        while (pilavacia()) {
            intentos++;
            if (intentos >= 3) {
                if (canvas != null) {
                    canvas.avisa("PILA VACÍA");
                }
                throw new Exception(Thread.currentThread().getName() + " no pudo desapilar después de 3 intentos");
            }

            System.out.println(Thread.currentThread().getName() + " espera para desapilar (intento " + intentos + ")");
            wait();  
        }

        cima--;
        numelementos--;
        Object elemento = datos[cima];
        datos[cima] = null;

        System.out.println(Thread.currentThread().getName() + " desapiló: " + elemento);

        if (canvas != null) {
            canvas.representa(datos, cima, numelementos);
        }

        notifyAll(); 
        return elemento;
    }

    public Object Primero() throws Exception {
        if (pilavacia()) {
            if (canvas != null) {
                canvas.avisa("PILA VACÍA");
            }
            throw new Exception("La pila está vacía");
        }

        return datos[cima - 1];
    }
    
    public synchronized void finalizar() {
    notifyAll();
}
}
