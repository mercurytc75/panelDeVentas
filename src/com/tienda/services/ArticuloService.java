package com.tienda.services;

import com.tienda.models.Articulo;
import com.tienda.database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArticuloService {

    public void agregarArticulo(Articulo articulo) throws SQLException {
        String sql = "INSERT INTO articulos(nombre, descripcion, precioCompra, precioVenta, cantidad, categoria) " +
                     "VALUES(?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, articulo.getNombre());
            pstmt.setString(2, articulo.getDescripcion());
            pstmt.setDouble(3, articulo.getPrecioCompra());
            pstmt.setDouble(4, articulo.getPrecioVenta());
            pstmt.setInt(5, articulo.getCantidad());
            pstmt.setString(6, articulo.getCategoria());

            pstmt.executeUpdate();
        }
    }

    public void actualizarArticulo(Articulo articulo) throws SQLException {
        String sql = "UPDATE articulos SET nombre=?, descripcion=?, precioCompra=?, " +
                     "precioVenta=?, cantidad=?, categoria=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, articulo.getNombre());
            pstmt.setString(2, articulo.getDescripcion());
            pstmt.setDouble(3, articulo.getPrecioCompra());
            pstmt.setDouble(4, articulo.getPrecioVenta());
            pstmt.setInt(5, articulo.getCantidad());
            pstmt.setString(6, articulo.getCategoria());
            pstmt.setInt(7, articulo.getId());

            pstmt.executeUpdate();
        }
    }

    public void eliminarArticulo(int id) throws SQLException {
        String sql = "DELETE FROM articulos WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    public Articulo obtenerArticulo(int id) throws SQLException {
        String sql = "SELECT * FROM articulos WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Articulo(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getDouble("precioCompra"),
                        rs.getDouble("precioVenta"),
                        rs.getInt("cantidad"),
                        rs.getString("categoria")
                );
            }
        }
        return null;
    }

    public List<Articulo> obtenerTodosLosArticulos() throws SQLException {
        List<Articulo> articulos = new ArrayList<>();
        String sql = "SELECT * FROM articulos ORDER BY nombre";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                articulos.add(new Articulo(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getDouble("precioCompra"),
                        rs.getDouble("precioVenta"),
                        rs.getInt("cantidad"),
                        rs.getString("categoria")
                ));
            }
        }
        return articulos;
    }

    public void aumentarCantidad(int id, int cantidad) throws SQLException {
        String sql = "UPDATE articulos SET cantidad = cantidad + ? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, cantidad);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        }
    }

    public void disminuirCantidad(int id, int cantidad) throws SQLException {
        String sql = "UPDATE articulos SET cantidad = cantidad - ? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, cantidad);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        }
    }
}
