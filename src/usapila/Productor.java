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
public class Productor extends Thread {

    private PilaLenta pila;
    private Random random = new Random();

    public Productor(PilaLenta pila) {
        this.pila = pila;
    }

    @Override
    public void run() {
        for (int i = 0; i < 15; i++) {
            int num = random.nextInt(100);  

            try {
                pila.Apila(num);
                System.out.println(getName() + " apiló: " + num);
            } catch (Exception e) {
                System.out.println(getName() + " error: " + e.getMessage());
                break; 
            }

            try {
                Thread.sleep((1 + random.nextInt(3)) * 1000);
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrumpido.");
            }
        }
    }
}
