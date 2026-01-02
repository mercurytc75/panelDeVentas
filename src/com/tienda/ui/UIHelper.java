package com.tienda.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class UIHelper {
    
    // Colores modernos
    public static final Color BLUE_PRIMARY = new Color(52, 152, 219);
    public static final Color GREEN_SUCCESS = new Color(46, 204, 113);
    public static final Color RED_DANGER = new Color(231, 76, 60);
    public static final Color PURPLE_INFO = new Color(155, 89, 182);
    public static final Color ORANGE_WARNING = new Color(230, 126, 34);
    public static final Color GRAY_LIGHT = new Color(245, 245, 245);
    public static final Color GRAY_BORDER = new Color(200, 200, 200);
    public static final Color TEXT_DARK = new Color(50, 50, 50);

    // Crear botón con estilo moderno
    public static JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                btn.setBackground(ajustarColor(color, 20));
            }
            public void mouseExited(MouseEvent evt) {
                btn.setBackground(color);
            }
        });
        return btn;
    }

    // Crear label con estilo
    public static JLabel crearLabel(String texto, Font font, Color color) {
        JLabel label = new JLabel(texto);
        label.setFont(font);
        label.setForeground(color);
        return label;
    }

    // Crear textfield con estilo
    public static JTextField crearTextField() {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        txt.setBorder(BorderFactory.createLineBorder(GRAY_BORDER, 1));
        txt.setBackground(Color.WHITE);
        return txt;
    }

    // Ajustar color (aclarar u oscurecer)
    public static Color ajustarColor(Color c, int cantidad) {
        return new Color(
            Math.min(255, c.getRed() + cantidad),
            Math.min(255, c.getGreen() + cantidad),
            Math.min(255, c.getBlue() + cantidad)
        );
    }

    // Panel redondeado
    public static JPanel crearPanelRedondeado(Color fondo) {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(fondo);
                g2d.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
                g2d.setColor(GRAY_BORDER);
                g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
            }
        };
    }
}
