/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usapila;

import java.awt.*;

/**
 *
 * @author Leonardo Chavez
 */
public class CanvasPila extends Canvas {

    private Object[] datos;
    private int cima;
    private int numelementos;
    private String mensaje;

    public CanvasPila() {
        this.setBackground(Color.WHITE);
        this.datos = new Object[0];
        this.cima = 0;
        this.numelementos = 0;
        this.mensaje = "";
    }

    public void avisa(String mensaje) {
        this.mensaje = mensaje;
        repaint();
    }

    public void representa(Object[] datos, int cima, int numelementos) {
        this.datos = datos.clone();  
        this.cima = cima;
        this.numelementos = numelementos;
        this.mensaje = "";
        repaint();
    }

    @Override
    public void update(Graphics g) {
        paint(g);  
    }

    @Override
    public void paint(Graphics g) {
        int baseY = getHeight() - 30;
        int boxHeight = 25;
        int boxWidth = 100;
        int spacing = 5;

        for (int i = 0; i < datos.length; i++) {
            int y = baseY - (i * (boxHeight + spacing));

            g.setColor(Color.GRAY);
            g.drawRect(30, y, boxWidth, boxHeight);
            g.drawString("[" + i + "]", 5, y + 17);  

            
            if (i < numelementos && datos[i] != null) {
                g.setColor(Color.LIGHT_GRAY);
                g.fillRect(30, y, boxWidth, boxHeight);
                g.setColor(Color.BLACK);
                g.drawRect(30, y, boxWidth, boxHeight);
                g.drawString(datos[i].toString(), 40, y + 17);
            }

           
            if (i == cima - 1 && numelementos > 0) {
                g.setColor(Color.BLUE);
                g.drawString("<-- cima", 140, y + 17);
            }
        }

        
        if (!mensaje.isEmpty()) {
            g.setColor(Color.RED);
            g.setFont(new Font("SansSerif", Font.BOLD, 16));
            g.drawString(mensaje, 150, 50);
        }
    }
}
