package com.tienda.main;

import com.tienda.database.DatabaseConnection;
import com.tienda.ui.VentanaPrincipal;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                DatabaseConnection.initDatabase();
                new VentanaPrincipal();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    null,
                    "Error al inicializar la aplicación:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
                e.printStackTrace();
                System.exit(1);
            }
        });
    }
}
