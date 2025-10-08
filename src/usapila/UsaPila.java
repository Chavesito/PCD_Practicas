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
        // TODO code application logic here
        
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
    
}
