package com.tienda.ui;

import com.tienda.models.Articulo;
import com.tienda.services.ArticuloService;
import com.tienda.services.DesechoService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class PanelDesechos extends JPanel {
    private DesechoService desechoService;
    private ArticuloService articuloService;
    private PanelInventario panelInventario;
    private JComboBox<String> comboArticulos;
    private JTextField txtCantidad, txtRazon;
    private JTable tablaDesechos;
    private DefaultTableModel modeloTabla;
    private JLabel lblTotal;
    private JButton btnRegistrar, btnLimpiar;

    public PanelDesechos(PanelInventario panelInventario) {
        this.panelInventario = panelInventario;
        this.desechoService = new DesechoService();
        this.articuloService = panelInventario.getArticuloService();

        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));

        // Panel superior para registrar desecho
        JPanel panelFormulario = crearPanelFormulario();
        add(panelFormulario, BorderLayout.NORTH);

        // Panel central para historial de desechos
        JPanel panelTabla = crearPanelTabla();
        add(panelTabla, BorderLayout.CENTER);

        // Panel inferior para total
        JPanel panelTotal = crearPanelTotal();
        add(panelTotal, BorderLayout.SOUTH);

        actualizarTabla();
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Registrar Desecho/Baja"));
        panel.setBackground(Color.WHITE);
        panel.setPreferredSize(new Dimension(0, 120));

        try {
            List<Articulo> articulos = articuloService.obtenerTodosLosArticulos();
            comboArticulos = new JComboBox<>();
            for (Articulo articulo : articulos) {
                comboArticulos.addItem(articulo.getId() + " - " + articulo.getNombre());
            }
        } catch (SQLException ex) {
            comboArticulos = new JComboBox<>();
        }

        txtCantidad = new JTextField();
        txtRazon = new JTextField();

        panel.add(new JLabel("Seleccionar Artículo:"));
        panel.add(comboArticulos);
        panel.add(new JLabel("Cantidad a Descartar:"));
        panel.add(txtCantidad);
        panel.add(new JLabel("Razón (dañado, vencido, etc.):"));
        panel.add(txtRazon);

        btnRegistrar = new JButton("Registrar Desecho");
        btnLimpiar = new JButton("Limpiar");

        btnRegistrar.addActionListener(e -> registrarDesecho());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnRegistrar);
        panelBotones.add(btnLimpiar);
        panel.add(panelBotones);

        return panel;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Historial de Desechos"));

        modeloTabla = new DefaultTableModel(new String[]{"ID", "Artículo", "Cantidad", "Razón", "Fecha"}, 0);
        tablaDesechos = new JTable(modeloTabla);

        JScrollPane scrollPane = new JScrollPane(tablaDesechos);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelTotal() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        panel.setBorder(BorderFactory.createTitledBorder("Resumen"));
        panel.setBackground(new Color(255, 200, 200));

        lblTotal = new JLabel("Total Desechado: 0 unidades");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(lblTotal);

        return panel;
    }

    private void registrarDesecho() {
        try {
            if (comboArticulos.getSelectedIndex() == -1 || txtCantidad.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos obligatorios", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String seleccion = comboArticulos.getSelectedItem().toString();
            int articuloId = Integer.parseInt(seleccion.split(" - ")[0]);
            String nombreArticulo = seleccion.split(" - ")[1];
            int cantidad = Integer.parseInt(txtCantidad.getText());
            String razon = txtRazon.getText();

            // Verificar disponibilidad
            Articulo articulo = articuloService.obtenerArticulo(articuloId);
            if (articulo.getCantidad() < cantidad) {
                JOptionPane.showMessageDialog(this, "Cantidad insuficiente en inventario", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Registrar desecho
            desechoService.registrarDesecho(articuloId, nombreArticulo, cantidad, razon);

            // Actualizar inventario
            articuloService.disminuirCantidad(articuloId, cantidad);

            JOptionPane.showMessageDialog(this, "Desecho registrado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
            actualizarTabla();
            panelInventario.actualizarTabla();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar desecho: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarFormulario() {
        txtCantidad.setText("");
        txtRazon.setText("");
        if (comboArticulos.getItemCount() > 0) {
            comboArticulos.setSelectedIndex(0);
        }
    }

    private void actualizarTabla() {
        try {
            modeloTabla.setRowCount(0);
            List<DesechoService.Desecho> desechos = desechoService.obtenerTodosLosDesechos();
            for (DesechoService.Desecho desecho : desechos) {
                modeloTabla.addRow(new Object[]{
                        desecho.id,
                        desecho.nombreArticulo,
                        desecho.cantidad,
                        desecho.razon,
                        desecho.fecha
                });
            }

            // Actualizar total
            int totalDesechos = desechoService.obtenerTotalDesechos();
            lblTotal.setText(String.format("Total Desechado: %d unidades", totalDesechos));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar desechos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
