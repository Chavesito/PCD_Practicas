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

    public Productor(PilaLenta pila) {
        this.pila = pila;
    }

    @Override
    public void run() {
        Random random = new Random();
        System.out.println("Inicia el hilo: " + getName());
        for (int i = 0; i < 10; i++) {
            int numero =random.nextInt(100);  
            try {
                pila.Apila(numero);
                System.out.println(getName() + " apila: " + numero);
            } catch (Exception e) {
                System.out.println(getName() + " error al apilar: " + e.getMessage());
            }
        }
    }
}
