package com.tienda.ui;

import com.tienda.models.Articulo;
import com.tienda.models.Venta;
import com.tienda.services.ArticuloService;
import com.tienda.services.VentaService;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

public class PanelVentas extends JPanel {
    private VentaService ventaService;
    private ArticuloService articuloService;
    private PanelInventario panelInventario;
    private JTextField txtBuscarArticulo;
    private JList<String> listaBusqueda;
    private DefaultListModel<String> modeloListaBusqueda;
    private JTextField txtCantidad, txtPrecioUnitario;
    private JCheckBox chkBusquedaRapida;
    private JComboBox<String> comboTipoMejora;
    private JTable tablaVentas;
    private DefaultTableModel modeloTabla;
    private JLabel lblTotal;
    private JButton btnVender, btnLimpiar;
    private List<Articulo> articulosDisponibles;
    private Articulo articuloSeleccionado;

    public PanelVentas(PanelInventario panelInventario) {
        this.panelInventario = panelInventario;
        this.ventaService = new VentaService();
        this.articuloService = panelInventario.getArticuloService();
        this.articulosDisponibles = new ArrayList<>();

        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));

        // Cargar artículos disponibles
        try {
            articulosDisponibles = articuloService.obtenerTodosLosArticulos();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar artículos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        // Panel superior para realizar venta
        JPanel panelFormulario = crearPanelFormulario();
        add(panelFormulario, BorderLayout.NORTH);

        // Panel central para historial de ventas
        JPanel panelTabla = crearPanelTabla();
        add(panelTabla, BorderLayout.CENTER);

        // Panel inferior para total
        JPanel panelTotal = crearPanelTotal();
        add(panelTotal, BorderLayout.SOUTH);

        actualizarTabla();
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Realizar Venta"));
        panel.setBackground(Color.WHITE);

        // Panel superior con búsqueda de artículos
        JPanel panelBusqueda = new JPanel(new BorderLayout(5, 5));
        panelBusqueda.setBackground(Color.WHITE);
        panelBusqueda.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JLabel lblBuscar = new JLabel("Buscar Artículo:");
        txtBuscarArticulo = new JTextField();
        txtBuscarArticulo.setPreferredSize(new Dimension(300, 25));

        // Configurar el modelo y la lista de búsqueda
        modeloListaBusqueda = new DefaultListModel<>();
        listaBusqueda = new JList<>(modeloListaBusqueda);
        listaBusqueda.setVisibleRowCount(4);
        JScrollPane scrollBusqueda = new JScrollPane(listaBusqueda);

        // Agregar listener para búsqueda en tiempo real
        txtBuscarArticulo.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                actualizarBusqueda();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                actualizarBusqueda();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                actualizarBusqueda();
            }
        });

        // Agregar listener para seleccionar con Enter o click
        listaBusqueda.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 1) {
                    seleccionarArticuloDeLista();
                }
            }
        });

        // Agregar listener para tecla Enter en la lista
        listaBusqueda.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    seleccionarArticuloDeLista();
                }
            }
        });

        // Agregar listener para que Enter en txtBuscar seleccione
        txtBuscarArticulo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (listaBusqueda.getSelectedIndex() >= 0) {
                        seleccionarArticuloDeLista();
                    }
                }
            }
        });

        panelBusqueda.add(lblBuscar, BorderLayout.WEST);
        panelBusqueda.add(txtBuscarArticulo, BorderLayout.CENTER);
        panelBusqueda.add(scrollBusqueda, BorderLayout.SOUTH);

        // Panel con formulario
        JPanel panelFormulario = new JPanel();
        panelFormulario.setLayout(new GridLayout(4, 2, 5, 5));
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        txtCantidad = new JTextField();
        txtPrecioUnitario = new JTextField();
        txtPrecioUnitario.setEditable(false);

        chkBusquedaRapida = new JCheckBox("Búsqueda Rápida");

        comboTipoMejora = new JComboBox<>();
        comboTipoMejora.addItem("Ninguno");
        comboTipoMejora.addItem("Calidad");
        comboTipoMejora.addItem("Precio");
        comboTipoMejora.addItem("Servicio");
        comboTipoMejora.addItem("Tiempo Entrega");

        panelFormulario.add(new JLabel("Cantidad:"));
        panelFormulario.add(txtCantidad);
        panelFormulario.add(new JLabel("Precio Unitario:"));
        panelFormulario.add(txtPrecioUnitario);
        panelFormulario.add(new JLabel("Tipo de Mejora:"));
        panelFormulario.add(comboTipoMejora);
        panelFormulario.add(chkBusquedaRapida);
        panelFormulario.add(new JLabel(""));

        // Panel de botones
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(Color.WHITE);
        btnVender = new JButton("Realizar Venta");
        btnLimpiar = new JButton("Limpiar");

        btnVender.addActionListener(e -> realizarVenta());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        panelBotones.add(btnVender);
        panelBotones.add(btnLimpiar);

        // Agregar paneles al panel principal
        panel.add(panelBusqueda, BorderLayout.NORTH);
        panel.add(panelFormulario, BorderLayout.CENTER);
        panel.add(panelBotones, BorderLayout.SOUTH);

        return panel;
    }

    private void actualizarBusqueda() {
        String textoIngresado = txtBuscarArticulo.getText().toLowerCase().trim();
        modeloListaBusqueda.clear();

        if (textoIngresado.isEmpty()) {
            return;
        }

        // Recargar artículos disponibles para reflejar cambios de inventario
        try {
            articulosDisponibles = articuloService.obtenerTodosLosArticulos();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al recargar artículos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (Articulo articulo : articulosDisponibles) {
            if (articulo.getNombre().toLowerCase().contains(textoIngresado) ||
                String.valueOf(articulo.getId()).contains(textoIngresado)) {
                modeloListaBusqueda.addElement(articulo.getId() + " - " + articulo.getNombre() + " (Stock: " + articulo.getCantidad() + ")");
            }
        }

        // Seleccionar automáticamente el primer resultado
        if (modeloListaBusqueda.getSize() > 0) {
            listaBusqueda.setSelectedIndex(0);
        }
    }

    private void seleccionarArticuloDeLista() {
        int selectedIndex = listaBusqueda.getSelectedIndex();
        if (selectedIndex >= 0) {
            String seleccion = listaBusqueda.getSelectedValue();
            int articuloId = Integer.parseInt(seleccion.split(" - ")[0]);

            try {
                articuloSeleccionado = articuloService.obtenerArticulo(articuloId);
                if (articuloSeleccionado != null) {
                    txtBuscarArticulo.setText(articuloSeleccionado.getId() + " - " + articuloSeleccionado.getNombre());
                    txtPrecioUnitario.setText(String.format("%.2f", articuloSeleccionado.getPrecioVenta()));
                    txtCantidad.requestFocus();
                    modeloListaBusqueda.clear();
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error al seleccionar artículo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Historial de Ventas"));

        modeloTabla = new DefaultTableModel(new String[]{"ID", "Artículo", "Cantidad", "Precio Unit.", "Total", "Búsqueda Rápida", "Tipo Mejora", "Fecha"}, 0);
        tablaVentas = new JTable(modeloTabla);

        JScrollPane scrollPane = new JScrollPane(tablaVentas);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelTotal() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        panel.setBorder(BorderFactory.createTitledBorder("Resumen"));
        panel.setBackground(new Color(200, 255, 200));

        lblTotal = new JLabel("Total de Ventas: $0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(lblTotal);

        return panel;
    }

    private void realizarVenta() {
        try {
            // Validar que haya artículo seleccionado
            if (articuloSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un artículo de la lista de búsqueda", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Validar cantidad - con mejor limpieza de espacios
            String cantidadText = txtCantidad.getText().trim();
            if (cantidadText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese una cantidad", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int cantidad = 0;
            try {
                // Limpiar espacios adicionales y convertir
                cantidad = Integer.parseInt(cantidadText);
                if (cantidad <= 0) {
                    JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a 0", "Advertencia", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese una cantidad válida (solo números enteros, sin espacios ni caracteres especiales)", "Error de Cantidad", JOptionPane.ERROR_MESSAGE);
                txtCantidad.setText("");
                txtCantidad.requestFocus();
                return;
            }

            double precioUnitario = 0;
            try {
                precioUnitario = Double.parseDouble(txtPrecioUnitario.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error al obtener el precio unitario", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double total = cantidad * precioUnitario;
            boolean esRapida = chkBusquedaRapida.isSelected();
            String tipoMejora = (String) comboTipoMejora.getSelectedItem();

            // Verificar disponibilidad
            if (articuloSeleccionado.getCantidad() < cantidad) {
                JOptionPane.showMessageDialog(this, "Cantidad insuficiente en inventario.\nDisponible: " + articuloSeleccionado.getCantidad() + "\nSolicitado: " + cantidad, 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Registrar venta
            Venta venta = new Venta(articuloSeleccionado.getId(), articuloSeleccionado.getNombre(), 
                                   cantidad, precioUnitario, total, LocalDateTime.now(), esRapida, tipoMejora);
            ventaService.registrarVenta(venta);

            // Actualizar inventario
            articuloService.disminuirCantidad(articuloSeleccionado.getId(), cantidad);

            JOptionPane.showMessageDialog(this, "Venta realizada correctamente\nTotal: $" + String.format("%.2f", total), "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
            actualizarTabla();
            panelInventario.actualizarTabla();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al realizar venta: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarFormulario() {
        txtBuscarArticulo.setText("");
        txtCantidad.setText("");
        txtPrecioUnitario.setText("");
        chkBusquedaRapida.setSelected(false);
        comboTipoMejora.setSelectedIndex(0);
        articuloSeleccionado = null;
        modeloListaBusqueda.clear();
        txtBuscarArticulo.requestFocus();
    }

    private void actualizarTabla() {
        try {
            modeloTabla.setRowCount(0);
            List<Venta> ventas = ventaService.obtenerTodasLasVentas();
            for (Venta venta : ventas) {
                modeloTabla.addRow(new Object[]{
                        venta.getId(),
                        venta.getNombreArticulo(),
                        venta.getCantidad(),
                        String.format("%.2f", venta.getPrecioUnitario()),
                        String.format("%.2f", venta.getTotal()),
                        venta.isEsRapida() ? "Sí" : "No",
                        venta.getTipoMejora(),
                        venta.getFecha()
                });
            }

            // Actualizar total
            double totalVentas = ventaService.obtenerTotalVentas();
            lblTotal.setText(String.format("Total de Ventas: $%.2f", totalVentas));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar ventas: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
