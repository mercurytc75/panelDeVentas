package com.tienda.ui;

import com.tienda.models.Articulo;
import com.tienda.services.ArticuloService;
import com.tienda.services.VentaService;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PanelReportes extends JPanel {
    private ArticuloService articuloService;
    private VentaService ventaService;
    private JTable tablaReporte;
    private DefaultTableModel modeloTabla;
    private JLabel lblResumen;
    private JComboBox<String> comboTipoReporte;

    public PanelReportes() {
        this.articuloService = new ArticuloService();
        this.ventaService = new VentaService();

        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));

        // Panel superior para opciones de reporte
        JPanel panelOpciones = crearPanelOpciones();
        add(panelOpciones, BorderLayout.NORTH);

        // Panel central para la tabla de reporte
        JPanel panelTabla = crearPanelTabla();
        add(panelTabla, BorderLayout.CENTER);

        // Panel inferior para resumen
        JPanel panelResumen = crearPanelResumen();
        add(panelResumen, BorderLayout.SOUTH);

        generarReporteInventario();
    }

    private JPanel crearPanelOpciones() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(BorderFactory.createTitledBorder("Opciones de Reporte"));
        panel.setBackground(Color.WHITE);

        comboTipoReporte = new JComboBox<>(new String[]{
                "Inventario Actual",
                "Resumen de Ventas",
                "Artículos por Categoría",
                "Stock Bajo"
        });

        comboTipoReporte.addActionListener(e -> cambiarReporte());

        JButton btnExportar = new JButton("Exportar a CSV");
        btnExportar.addActionListener(e -> exportarCSV());

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(e -> cambiarReporte());

        panel.add(new JLabel("Tipo de Reporte:"));
        panel.add(comboTipoReporte);
        panel.add(btnActualizar);
        panel.add(btnExportar);

        return panel;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Detalles del Reporte"));

        modeloTabla = new DefaultTableModel();
        tablaReporte = new JTable(modeloTabla);
        tablaReporte.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(tablaReporte);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelResumen() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(BorderFactory.createTitledBorder("Resumen"));
        panel.setBackground(new Color(220, 220, 255));

        lblResumen = new JLabel("Cargando...");
        lblResumen.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(lblResumen);

        return panel;
    }

    private void cambiarReporte() {
        int seleccion = comboTipoReporte.getSelectedIndex();
        switch (seleccion) {
            case 0 -> generarReporteInventario();
            case 1 -> generarReporteVentas();
            case 2 -> generarReportePorCategoria();
            case 3 -> generarReporteStockBajo();
        }
    }

    private void generarReporteInventario() {
        try {
            modeloTabla.setDataVector(new Object[][]{}, new String[]{"ID", "Nombre", "Categoría", "Cantidad", "P. Compra", "P. Venta", "Valor Total"});

            List<Articulo> articulos = articuloService.obtenerTodosLosArticulos();
            double valorTotal = 0;

            for (Articulo articulo : articulos) {
                double valorArticulo = articulo.getPrecioCompra() * articulo.getCantidad();
                valorTotal += valorArticulo;

                modeloTabla.addRow(new Object[]{
                        articulo.getId(),
                        articulo.getNombre(),
                        articulo.getCategoria(),
                        articulo.getCantidad(),
                        String.format("%.2f", articulo.getPrecioCompra()),
                        String.format("%.2f", articulo.getPrecioVenta()),
                        String.format("%.2f", valorArticulo)
                });
            }

            lblResumen.setText(String.format("Total Inventario: %d artículos | Valor Total: $%.2f", articulos.size(), valorTotal));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al generar reporte: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generarReporteVentas() {
        try {
            modeloTabla.setDataVector(new Object[][]{}, new String[]{"Mes", "Total Ventas", "Cantidad de Transacciones", "Ticket Promedio"});

            // Para este ejemplo, mostrar ventas totales
            LocalDateTime ahora = LocalDateTime.now();
            LocalDateTime hace30Dias = ahora.minusDays(30);

            double totalVentas = ventaService.obtenerTotalVentasPorPeriodo(hace30Dias, ahora);

            modeloTabla.addRow(new Object[]{
                    "Últimos 30 días",
                    String.format("$%.2f", totalVentas),
                    ventaService.obtenerTodasLasVentas().size(),
                    String.format("$%.2f", totalVentas / Math.max(1, ventaService.obtenerTodasLasVentas().size()))
            });

            lblResumen.setText(String.format("Total de Ventas (últimos 30 días): $%.2f", totalVentas));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al generar reporte: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generarReportePorCategoria() {
        try {
            modeloTabla.setDataVector(new Object[][]{}, new String[]{"Categoría", "Cantidad de Artículos", "Stock Total", "Valor Total"});

            List<Articulo> articulos = articuloService.obtenerTodosLosArticulos();
            java.util.Map<String, Integer> cantidadPorCategoria = new java.util.HashMap<>();
            java.util.Map<String, Integer> stockPorCategoria = new java.util.HashMap<>();
            java.util.Map<String, Double> valorPorCategoria = new java.util.HashMap<>();

            for (Articulo articulo : articulos) {
                String categoria = articulo.getCategoria() != null ? articulo.getCategoria() : "Sin Categoría";

                cantidadPorCategoria.put(categoria, cantidadPorCategoria.getOrDefault(categoria, 0) + 1);
                stockPorCategoria.put(categoria, stockPorCategoria.getOrDefault(categoria, 0) + articulo.getCantidad());
                valorPorCategoria.put(categoria, valorPorCategoria.getOrDefault(categoria, 0.0) + 
                        (articulo.getPrecioCompra() * articulo.getCantidad()));
            }

            for (String categoria : cantidadPorCategoria.keySet()) {
                modeloTabla.addRow(new Object[]{
                        categoria,
                        cantidadPorCategoria.get(categoria),
                        stockPorCategoria.get(categoria),
                        String.format("$%.2f", valorPorCategoria.get(categoria))
                });
            }

            lblResumen.setText(String.format("Total de Categorías: %d", cantidadPorCategoria.size()));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al generar reporte: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generarReporteStockBajo() {
        try {
            modeloTabla.setDataVector(new Object[][]{}, new String[]{"ID", "Nombre", "Categoría", "Stock Actual", "Sugerencia"});

            List<Articulo> articulos = articuloService.obtenerTodosLosArticulos();
            int itemsConStockBajo = 0;

            for (Articulo articulo : articulos) {
                if (articulo.getCantidad() < 10) { // Stock bajo si es menor a 10
                    itemsConStockBajo++;
                    String sugerencia = articulo.getCantidad() == 0 ? "URGENTE - Reponer" : "Reponer pronto";

                    modeloTabla.addRow(new Object[]{
                            articulo.getId(),
                            articulo.getNombre(),
                            articulo.getCategoria(),
                            articulo.getCantidad(),
                            sugerencia
                    });
                }
            }

            lblResumen.setText(String.format("Artículos con Stock Bajo: %d", itemsConStockBajo));
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al generar reporte: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void exportarCSV() {
        try {
            String nombreArchivo = "reporte_" + System.currentTimeMillis() + ".csv";
            StringBuilder csv = new StringBuilder();

            // Agregar encabezados
            for (int i = 0; i < modeloTabla.getColumnCount(); i++) {
                csv.append(modeloTabla.getColumnName(i));
                if (i < modeloTabla.getColumnCount() - 1) csv.append(",");
            }
            csv.append("\n");

            // Agregar datos
            for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                for (int j = 0; j < modeloTabla.getColumnCount(); j++) {
                    csv.append(modeloTabla.getValueAt(i, j));
                    if (j < modeloTabla.getColumnCount() - 1) csv.append(",");
                }
                csv.append("\n");
            }

            java.nio.file.Files.write(
                    java.nio.file.Paths.get(nombreArchivo),
                    csv.toString().getBytes()
            );

            JOptionPane.showMessageDialog(this, "Reporte exportado a: " + nombreArchivo, "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al exportar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
