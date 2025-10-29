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
        PilaFrame frame = new PilaFrame();
        frame.setTitle("Práctica 4 - Pila sincronizada con hilos");
        frame.setSize(500, 400);
        frame.setBackground(Color.WHITE);
        frame.setLayout(new BorderLayout());

        CanvasPila canvas = new CanvasPila();
        PilaLenta pila = new PilaLenta(10);  
        pila.setCanvas(canvas);             

        frame.add(canvas, BorderLayout.CENTER);
        frame.setVisible(true);


        Productor p1 = new Productor(pila); p1.setName("P1");
        Productor p2 = new Productor(pila); p2.setName("P2");
        Productor p3 = new Productor(pila); p3.setName("P3");
        Productor p4 = new Productor(pila); p4.setName("P4");

        
        Consumidor cons = new Consumidor(pila);
        Thread tCons = new Thread(cons, "Consumidor");

        
        p1.start();
        p2.start();
        p3.start();
        p4.start();
        tCons.start();

       
        try {
            p1.join();
            p2.join();
            p3.join();
            p4.join();
            tCons.join();

            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            System.out.println("Error al esperar hilos: " + e.getMessage());
        }

        
        frame.setVisible(false);
        frame.dispose();
    }
}