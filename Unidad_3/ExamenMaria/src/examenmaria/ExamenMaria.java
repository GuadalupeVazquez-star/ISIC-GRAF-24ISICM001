package examenmaria;

import javax.swing.*;
import java.awt.*;

public class ExamenMaria extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Fondo blanco RGB (255,255,255)
        g2.setColor(new Color(255, 255, 255));
        g2.fillRect(0, 0, 500, 500);

        // Ejes centrales gris #888888
        g2.setColor(new Color(0x88, 0x88, 0x88));
        g2.setStroke(new BasicStroke(2));
        g2.drawLine(0, 250, 500, 250);
        g2.drawLine(250, 0, 250, 500);

        // Cuadrado naranja #FF6600 en (200,200) 100x100
        g2.setColor(new Color(0xFF, 0x66, 0x00));
        g2.fillRect(200, 200, 100, 100);

        // Rotacion 45° alrededor del centro (250,250)
        java.awt.geom.AffineTransform original = g2.getTransform();
        g2.rotate(Math.toRadians(45), 250, 250);
        g2.setColor(new Color(0x00, 0x66, 0xFF));
        g2.fillRect(200, 200, 100, 100);
        g2.setTransform(original);

        // Matricula en (350,480) 
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 14));
        g2.drawString("24ISICM001", 350, 480);
    }

    public static void main(String[] args) {
        JFrame ventana = new JFrame("Transformaciones 2D");
        ventana.add(new ExamenMaria());
        ventana.setSize(515, 540);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}