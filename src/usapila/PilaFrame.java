/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usapila;

import java.awt.*;
import java.util.concurrent.TimeUnit;
/**
 *
 * @author Leonardo Chavez
 */
public class PilaFrame extends Frame {
    public static void main(String[] args) {
        // Crear ventana
        PilaFrame frame = new PilaFrame();
        frame.setTitle("Visualización de la Pila");
        frame.setSize(400, 300);
        frame.setBackground(Color.WHITE);
        frame.setLayout(new BorderLayout());

        // Crear canvas y pila
        CanvasPila canvas = new CanvasPila();
        PilaLenta pila = new PilaLenta(10);  
        pila.setCanvas(canvas);              

        // Añadir canvas al frame
        frame.add(canvas, BorderLayout.CENTER);
        frame.setVisible(true);

        // Crear productor y consumidor
        Productor prod = new Productor(pila);
        prod.setName("Productor");

        Consumidor cons = new Consumidor(pila);
        Thread hiloCons = new Thread(cons, "Consumidor");

        // Lanzar hilos
        prod.start();
        hiloCons.start();

        // Esperar que terminen
        try {
            prod.join();
            hiloCons.join();

            // Esperar 3 segundos
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            System.out.println("Error al esperar: " + e.getMessage());
        }

        // Cerrar ventana
        frame.setVisible(false);
        frame.dispose();
    }
}