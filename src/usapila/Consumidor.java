/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usapila;

/**
 *
 * @author Leonardo Chavez
 */
public class Consumidor implements Runnable {

    private PilaLenta pila;

    public Consumidor(PilaLenta pila) {
        this.pila = pila;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            try {
                Object dato = pila.Desapila();
                System.out.println(Thread.currentThread().getName() + " desapila: " + dato);
            } catch (Exception e) {
                System.out.println(Thread.currentThread().getName() + " error al desapilar: " + e.getMessage());
            }
        }
    }
}
