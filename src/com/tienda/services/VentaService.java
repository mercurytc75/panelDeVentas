package com.tienda.services;

import com.tienda.models.Venta;
import com.tienda.database.DatabaseConnection;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class VentaService {

    public void registrarVenta(Venta venta) throws SQLException {
        String sql = "INSERT INTO ventas(articuloId, nombreArticulo, cantidad, precioUnitario, total, esRapida, tipoMejora) " +
                     "VALUES(?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, venta.getArticuloId());
            pstmt.setString(2, venta.getNombreArticulo());
            pstmt.setInt(3, venta.getCantidad());
            pstmt.setDouble(4, venta.getPrecioUnitario());
            pstmt.setDouble(5, venta.getTotal());
            pstmt.setBoolean(6, venta.isEsRapida());
            pstmt.setString(7, venta.getTipoMejora());

            pstmt.executeUpdate();
        }
    }

    public List<Venta> obtenerTodasLasVentas() throws SQLException {
        List<Venta> ventas = new ArrayList<>();
        String sql = "SELECT * FROM ventas ORDER BY fecha DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Timestamp timestamp = rs.getTimestamp("fecha");
                LocalDateTime fecha = timestamp != null ? timestamp.toLocalDateTime() : LocalDateTime.now();
                boolean esRapida = rs.getBoolean("esRapida");
                String tipoMejora = rs.getString("tipoMejora");

                ventas.add(new Venta(
                        rs.getInt("id"),
                        rs.getInt("articuloId"),
                        rs.getString("nombreArticulo"),
                        rs.getInt("cantidad"),
                        rs.getDouble("precioUnitario"),
                        rs.getDouble("total"),
                        fecha,
                        esRapida,
                        tipoMejora
                ));
            }
        }
        return ventas;
    }

    public double obtenerTotalVentas() throws SQLException {
        String sql = "SELECT SUM(total) as total FROM ventas";
        double total = 0.0;

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                total = rs.getDouble("total");
            }
        }
        return total;
    }

    public double obtenerTotalVentasPorPeriodo(LocalDateTime desde, LocalDateTime hasta) throws SQLException {
        String sql = "SELECT SUM(total) as total FROM ventas WHERE fecha BETWEEN ? AND ?";
        double total = 0.0;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setTimestamp(1, Timestamp.valueOf(desde));
            pstmt.setTimestamp(2, Timestamp.valueOf(hasta));
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                total = rs.getDouble("total");
            }
        }
        return total;
    }

    public List<Venta> obtenerVentasPorFecha(LocalDateTime fecha) throws SQLException {
        List<Venta> ventas = new ArrayList<>();
        String sql = "SELECT * FROM ventas WHERE DATE(fecha) = DATE(?) ORDER BY fecha DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setTimestamp(1, Timestamp.valueOf(fecha.withHour(0).withMinute(0).withSecond(0)));
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Timestamp timestamp = rs.getTimestamp("fecha");
                LocalDateTime fechaVenta = timestamp != null ? timestamp.toLocalDateTime() : LocalDateTime.now();
                boolean esRapida = rs.getBoolean("esRapida");
                String tipoMejora = rs.getString("tipoMejora");

                ventas.add(new Venta(
                        rs.getInt("id"),
                        rs.getInt("articuloId"),
                        rs.getString("nombreArticulo"),
                        rs.getInt("cantidad"),
                        rs.getDouble("precioUnitario"),
                        rs.getDouble("total"),
                        fechaVenta,
                        esRapida,
                        tipoMejora
                ));
            }
        }
        return ventas;
    }
}
