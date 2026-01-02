package com.tienda.services;

import com.tienda.database.DatabaseConnection;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DesechoService {

    public static class Desecho {
        public int id;
        public int articuloId;
        public String nombreArticulo;
        public int cantidad;
        public String razon;
        public LocalDateTime fecha;

        public Desecho(int id, int articuloId, String nombreArticulo, int cantidad, String razon, LocalDateTime fecha) {
            this.id = id;
            this.articuloId = articuloId;
            this.nombreArticulo = nombreArticulo;
            this.cantidad = cantidad;
            this.razon = razon;
            this.fecha = fecha;
        }
    }

    public void registrarDesecho(int articuloId, String nombreArticulo, int cantidad, String razon) throws SQLException {
        String sql = "INSERT INTO desechos(articuloId, nombreArticulo, cantidad, razon) " +
                     "VALUES(?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, articuloId);
            pstmt.setString(2, nombreArticulo);
            pstmt.setInt(3, cantidad);
            pstmt.setString(4, razon);

            pstmt.executeUpdate();
        }
    }

    public List<Desecho> obtenerTodosLosDesechos() throws SQLException {
        List<Desecho> desechos = new ArrayList<>();
        String sql = "SELECT * FROM desechos ORDER BY fecha DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Timestamp timestamp = rs.getTimestamp("fecha");
                LocalDateTime fecha = timestamp != null ? timestamp.toLocalDateTime() : LocalDateTime.now();

                desechos.add(new Desecho(
                        rs.getInt("id"),
                        rs.getInt("articuloId"),
                        rs.getString("nombreArticulo"),
                        rs.getInt("cantidad"),
                        rs.getString("razon"),
                        fecha
                ));
            }
        }
        return desechos;
    }

    public int obtenerTotalDesechos() throws SQLException {
        String sql = "SELECT SUM(cantidad) as total FROM desechos";
        int total = 0;

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                total = rs.getInt("total");
            }
        }
        return total;
    }
}
