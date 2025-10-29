/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package usapila;
import java.util.Random;
/**
 *
 * @author Leonardo Chavez
 */
public class UsaPila {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /**
        
        Pila pila = new Pila(5);
        Random random = new Random();

        for (int i = 0; i < 10; i++) {
            int numero = random.nextInt(100);
            System.out.println("Número generado: " + numero);

            try {
                if (numero % 2 == 0) {
                    pila.Apila(numero);
                    System.out.println("Apilado: " + numero);
                } else {
                    Object desapilado = pila.Desapila();
                    System.out.println("Desapilado: " + desapilado);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        try {
            System.out.println("\nElementos restantes en la pila:");
            while (!pila.pilavacia()) {
                System.out.println(pila.Desapila());
            }
        } catch (Exception e) {
            System.out.println("Error final: " + e.getMessage());
        }
    }
    */
        PilaLenta pila = new PilaLenta(20); 

        
        Productor prod1 = new Productor(pila);
        prod1.setName("Productor-1");

        Productor prod2 = new Productor(pila);
        prod2.setName("Productor-2");

        
        Consumidor cons1 = new Consumidor(pila);
        Thread tCons1 = new Thread(cons1);
        tCons1.setName("Consumidor-1");
        Consumidor cons2 = new Consumidor(pila);
        Thread tCons2 = new Thread(cons2, "Consumidor-2");
        tCons2.setName("Consumidor-2");
       
        prod1.start();
        prod2.start();
        tCons1.start();
        tCons2.start();

        
        try {
            prod1.join();
            prod2.join();
            tCons1.join();
            tCons2.join();
        } catch (InterruptedException e) {
            System.out.println("Error esperando hilos: " + e.getMessage());
        }

        System.out.println("\n>> Todos los hilos han terminado.");
    }

}
