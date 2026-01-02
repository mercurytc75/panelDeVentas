package com.tienda.ui;

import com.tienda.database.DatabaseConnection;
import javax.swing.*;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class VentanaPrincipal extends JFrame {
    private JTabbedPane tabbedPane;
    private PanelInventario panelInventario;
    private PanelVentas panelVentas;
    private PanelDesechos panelDesechos;
    private PanelReportes panelReportes;
    private JPanel headerPanel;

    public VentanaPrincipal() {
        setTitle("🏪 SISTEMA DE TIENDA PROFESIONAL");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setIconImage(createAppIcon());
        setLookAndFeel();

        // Crear panel principal
        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        
        // Header con diseño moderno
        headerPanel = crearHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Crear el panel con pestañas
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabbedPane.setBackground(new Color(240, 240, 240));
        tabbedPane.setUI(new CustomTabbedPaneUI());

        panelInventario = new PanelInventario();
        panelVentas = new PanelVentas(panelInventario);
        panelDesechos = new PanelDesechos(panelInventario);
        panelReportes = new PanelReportes();

        // Agregar pestañas con iconos
        tabbedPane.addTab("📦 Inventario", panelInventario);
        tabbedPane.addTab("💰 Ventas", panelVentas);
        tabbedPane.addTab("🗑️ Desechos", panelDesechos);
        tabbedPane.addTab("📊 Reportes", panelReportes);

        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        add(mainPanel);

        // Manejar el cierre de la ventana
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                DatabaseConnection.closeConnection();
                System.exit(0);
            }
        });

        setVisible(true);
    }

    private JPanel crearHeaderPanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(0, 0, new Color(41, 128, 185), 
                                                          getWidth(), 0, new Color(52, 152, 219));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        
        panel.setLayout(new BorderLayout(10, 0));
        panel.setPreferredSize(new Dimension(0, 80));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Logo y título
        JLabel titleLabel = new JLabel("🏪 SISTEMA DE TIENDA");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Gestión profesional de inventario y ventas");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(220, 220, 220));

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);

        panel.add(textPanel, BorderLayout.WEST);

        // Información adicional
        JLabel infoLabel = new JLabel("v1.0 ✨ Versión Premium");
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        infoLabel.setForeground(new Color(200, 200, 200));
        infoLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        
        panel.add(infoLabel, BorderLayout.EAST);

        return panel;
    }

    private Image createAppIcon() {
        BufferedImage icon = new BufferedImage(64, 64, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = icon.createGraphics();
        g2d.setColor(new Color(41, 128, 185));
        g2d.fillRect(0, 0, 64, 64);
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 40));
        g2d.drawString("$", 18, 48);
        g2d.dispose();
        return icon;
    }

    private void setLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Clase personalizada para las pestañas
    private static class CustomTabbedPaneUI extends BasicTabbedPaneUI {
        @Override
        protected void paintTabBackground(Graphics g, int tabPlacement, int tabIndex, int x, int y, int w, int h, boolean isSelected) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            if (isSelected) {
                g2d.setColor(new Color(41, 128, 185));
                g2d.fillRoundRect(x, y, w, h, 5, 5);
                g2d.setColor(Color.WHITE);
            } else {
                g2d.setColor(new Color(200, 200, 200));
                g2d.fillRoundRect(x, y, w, h, 5, 5);
                g2d.setColor(new Color(100, 100, 100));
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DatabaseConnection.initDatabase();
            new VentanaPrincipal();
        });
    }
}
