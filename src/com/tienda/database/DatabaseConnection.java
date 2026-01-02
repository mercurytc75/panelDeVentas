package com.tienda.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String DB_URL = "jdbc:sqlite:tienda.db";
    private static Connection connection = null;

    // Cargar el driver SQLite al iniciar la clase
    static {
        try {
            Class.forName("org.sqlite.JDBC");
            System.out.println("✅ Driver SQLite cargado correctamente");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Error: No se pudo cargar el driver SQLite");
            System.err.println("   Asegúrate de que sqlite-jdbc-3.44.0.0.jar esté en la carpeta 'lib'");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                connection = DriverManager.getConnection(DB_URL);
                System.out.println("✅ Conexión a base de datos establecida");
            } catch (SQLException e) {
                System.err.println("❌ Error al conectar a la base de datos: " + e.getMessage());
                throw e;
            }
        }
        return connection;
    }

    public static void initDatabase() {
        try {
            Connection conn = getConnection();
            // Crear tabla de artículos
            try (Statement stmt = conn.createStatement()) {
                // Crear tabla de artículos
                String createArticulosTable = "CREATE TABLE IF NOT EXISTS articulos (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "nombre TEXT NOT NULL," +
                        "descripcion TEXT," +
                        "precioCompra REAL NOT NULL," +
                        "precioVenta REAL NOT NULL," +
                        "cantidad INTEGER NOT NULL," +
                        "categoria TEXT," +
                        "fechaCreacion DATETIME DEFAULT CURRENT_TIMESTAMP" +
                        ")";
                
                // Crear tabla de ventas
                String createVentasTable = "CREATE TABLE IF NOT EXISTS ventas (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "articuloId INTEGER NOT NULL," +
                        "nombreArticulo TEXT NOT NULL," +
                        "cantidad INTEGER NOT NULL," +
                        "precioUnitario REAL NOT NULL," +
                        "total REAL NOT NULL," +
                        "fecha DATETIME DEFAULT CURRENT_TIMESTAMP," +
                        "esRapida BOOLEAN DEFAULT 0," +
                        "tipoMejora TEXT DEFAULT 'Ninguno'," +
                        "FOREIGN KEY (articuloId) REFERENCES articulos(id)" +
                        ")";
                
                // Crear tabla de desechos/bajas
                String createDesechosTable = "CREATE TABLE IF NOT EXISTS desechos (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "articuloId INTEGER NOT NULL," +
                        "nombreArticulo TEXT NOT NULL," +
                        "cantidad INTEGER NOT NULL," +
                        "razon TEXT," +
                        "fecha DATETIME DEFAULT CURRENT_TIMESTAMP," +
                        "FOREIGN KEY (articuloId) REFERENCES articulos(id)" +
                        ")";
                
                stmt.execute(createArticulosTable);
                stmt.execute(createVentasTable);
                stmt.execute(createDesechosTable);
            }

            System.out.println("Base de datos inicializada correctamente.");
        } catch (SQLException e) {
            System.err.println("Error al inicializar la base de datos: " + e.getMessage());
        }
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}
