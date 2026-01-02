package com.tienda.ui;

import com.tienda.models.Articulo;
import com.tienda.services.ArticuloService;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.List;

public class PanelInventario extends JPanel {
    private ArticuloService articuloService;
    private JTable tablaArticulos;
    private DefaultTableModel modeloTabla;
    private JTextField txtNombre, txtDescripcion, txtPrecioCompra, txtPrecioVenta, txtCantidad, txtCategoria;
    private JTextField txtBuscar;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar;
    private int articuloSeleccionadoId = -1;
    private List<Articulo> articulosCompletos;

    public PanelInventario() {
        articuloService = new ArticuloService();
        setLayout(new BorderLayout(0, 10));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel superior para el formulario
        JPanel panelFormulario = crearPanelFormulario();
        add(panelFormulario, BorderLayout.NORTH);

        // Panel central para la tabla y búsqueda
        JPanel panelTablaCompleto = new JPanel(new BorderLayout(0, 8));
        panelTablaCompleto.setOpaque(false);
        
        JPanel panelBusqueda = crearPanelBusqueda();
        panelTablaCompleto.add(panelBusqueda, BorderLayout.NORTH);
        
        JPanel panelTabla = crearPanelTabla();
        panelTablaCompleto.add(panelTabla, BorderLayout.CENTER);
        
        add(panelTablaCompleto, BorderLayout.CENTER);

        // Cargar datos iniciales
        actualizarTabla();
    }

    private JPanel crearPanelBusqueda() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panel.setBackground(new Color(255, 255, 255));
        panel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)));

        JLabel lblBuscar = new JLabel("🔍 Buscar:");
        lblBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblBuscar.setForeground(new Color(50, 50, 50));

        txtBuscar = new JTextField(20);
        txtBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtBuscar.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        txtBuscar.setBackground(new Color(255, 255, 255));
        
        // Buscar en tiempo real
        txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filtrarTabla(); }
            public void removeUpdate(DocumentEvent e) { filtrarTabla(); }
            public void changedUpdate(DocumentEvent e) { filtrarTabla(); }
        });

        panel.add(lblBuscar);
        panel.add(txtBuscar);

        return panel;
    }

    private void filtrarTabla() {
        String textoBusqueda = txtBuscar.getText().toLowerCase();
        modeloTabla.setRowCount(0);
        
        if (articulosCompletos != null) {
            for (Articulo articulo : articulosCompletos) {
                if (articulo.getNombre().toLowerCase().contains(textoBusqueda) ||
                    articulo.getCategoria().toLowerCase().contains(textoBusqueda)) {
                    modeloTabla.addRow(new Object[]{
                            articulo.getId(),
                            articulo.getNombre(),
                            articulo.getDescripcion(),
                            String.format("%.2f", articulo.getPrecioCompra()),
                            String.format("%.2f", articulo.getPrecioVenta()),
                            articulo.getCantidad(),
                            articulo.getCategoria()
                    });
                }
            }
        }
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(255, 255, 255));
                g2d.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
                g2d.setColor(new Color(200, 200, 200));
                g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
            }
        };
        
        panel.setLayout(new GridLayout(4, 4, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setOpaque(false);

        txtNombre = crearTextField();
        txtDescripcion = crearTextField();
        txtPrecioCompra = crearTextField();
        txtPrecioVenta = crearTextField();
        txtCantidad = crearTextField();
        txtCategoria = crearTextField();

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Descripción:"));
        panel.add(txtDescripcion);

        panel.add(new JLabel("Precio Compra:"));
        panel.add(txtPrecioCompra);
        panel.add(new JLabel("Precio Venta:"));
        panel.add(txtPrecioVenta);

        panel.add(new JLabel("Cantidad:"));
        panel.add(txtCantidad);
        panel.add(new JLabel("Categoría:"));
        panel.add(txtCategoria);

        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        panel.add(btnAgregar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnLimpiar);

        btnAgregar.addActionListener(e -> agregarArticulo());
        btnActualizar.addActionListener(e -> actualizarArticulo());
        btnEliminar.addActionListener(e -> eliminarArticulo());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        return panel;
    }

    private JTextField crearTextField() {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        txt.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        txt.setBackground(new Color(255, 255, 255));
        return txt;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Artículos en Inventario"));

        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre", "Descripción", "P. Compra", "P. Venta", "Cantidad", "Categoría"}, 0);
        tablaArticulos = new JTable(modeloTabla);
        tablaArticulos.getSelectionModel().addListSelectionListener(e -> seleccionarArticulo());

        JScrollPane scrollPane = new JScrollPane(tablaArticulos);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void agregarArticulo() {
        try {
            if (txtNombre.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Articulo articulo = new Articulo(
                    txtNombre.getText(),
                    txtDescripcion.getText(),
                    Double.parseDouble(txtPrecioCompra.getText()),
                    Double.parseDouble(txtPrecioVenta.getText()),
                    Integer.parseInt(txtCantidad.getText()),
                    txtCategoria.getText()
            );

            articuloService.agregarArticulo(articulo);
            JOptionPane.showMessageDialog(this, "✅ Artículo agregado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
            actualizarTabla();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "❌ Ingrese valores numéricos válidos", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "❌ Error al agregar artículo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarArticulo() {
        try {
            if (articuloSeleccionadoId == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione un artículo para actualizar", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Articulo articulo = new Articulo(
                    articuloSeleccionadoId,
                    txtNombre.getText(),
                    txtDescripcion.getText(),
                    Double.parseDouble(txtPrecioCompra.getText()),
                    Double.parseDouble(txtPrecioVenta.getText()),
                    Integer.parseInt(txtCantidad.getText()),
                    txtCategoria.getText()
            );

            articuloService.actualizarArticulo(articulo);
            JOptionPane.showMessageDialog(this, "Artículo actualizado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
            actualizarTabla();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al actualizar artículo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarArticulo() {
        try {
            if (articuloSeleccionadoId == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione un artículo para eliminar", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int opcion = JOptionPane.showConfirmDialog(this, "¿Está seguro de que desea eliminar este artículo?", "Confirmación", JOptionPane.YES_NO_OPTION);
            if (opcion == JOptionPane.YES_OPTION) {
                articuloService.eliminarArticulo(articuloSeleccionadoId);
                JOptionPane.showMessageDialog(this, "Artículo eliminado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarFormulario();
                actualizarTabla();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar artículo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void seleccionarArticulo() {
        int fila = tablaArticulos.getSelectedRow();
        if (fila != -1) {
            articuloSeleccionadoId = (int) modeloTabla.getValueAt(fila, 0);
            txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtDescripcion.setText(modeloTabla.getValueAt(fila, 2).toString());
            txtPrecioCompra.setText(modeloTabla.getValueAt(fila, 3).toString());
            txtPrecioVenta.setText(modeloTabla.getValueAt(fila, 4).toString());
            txtCantidad.setText(modeloTabla.getValueAt(fila, 5).toString());
            txtCategoria.setText(modeloTabla.getValueAt(fila, 6).toString());
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtDescripcion.setText("");
        txtPrecioCompra.setText("");
        txtPrecioVenta.setText("");
        txtCantidad.setText("");
        txtCategoria.setText("");
        articuloSeleccionadoId = -1;
        tablaArticulos.clearSelection();
    }

    public void actualizarTabla() {
        try {
            modeloTabla.setRowCount(0);
            List<Articulo> articulos = articuloService.obtenerTodosLosArticulos();
            for (Articulo articulo : articulos) {
                modeloTabla.addRow(new Object[]{
                        articulo.getId(),
                        articulo.getNombre(),
                        articulo.getDescripcion(),
                        String.format("%.2f", articulo.getPrecioCompra()),
                        String.format("%.2f", articulo.getPrecioVenta()),
                        articulo.getCantidad(),
                        articulo.getCategoria()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar artículos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public ArticuloService getArticuloService() {
        return articuloService;
    }
}
