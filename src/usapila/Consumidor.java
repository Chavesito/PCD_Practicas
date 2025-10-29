/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usapila;
import java.util.Random;

/**
 *
 * @author Leonardo Chavez
 */
public class Consumidor implements Runnable {

    private PilaLenta pila;
    private Random random = new Random();

    public Consumidor(PilaLenta pila) {
        this.pila = pila;
    }

    @Override
    public void run() {
        for (int i = 0; i < 15; i++) {
            try {
                Object dato = pila.Desapila();
                System.out.println(Thread.currentThread().getName() + " desapiló: " + dato);
            } catch (Exception e) {
                System.out.println(Thread.currentThread().getName() + " error: " + e.getMessage());
                break; // termina si no puede desapilar
            }

            try {
                Thread.sleep((1 + random.nextInt(3)) * 1000);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " interrumpido.");
            }
        }

        pila.finalizar();
        System.out.println(Thread.currentThread().getName() + " ha terminado y avisó a todos.");
    }
}
