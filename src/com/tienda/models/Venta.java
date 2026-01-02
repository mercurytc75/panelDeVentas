package com.tienda.models;

import java.time.LocalDateTime;

public class Venta {
    private int id;
    private int articuloId;
    private String nombreArticulo;
    private int cantidad;
    private double precioUnitario;
    private double total;
    private LocalDateTime fecha;
    private boolean esRapida;
    private String tipoMejora;

    public Venta(int articuloId, String nombreArticulo, int cantidad, 
                 double precioUnitario, double total, LocalDateTime fecha) {
        this.articuloId = articuloId;
        this.nombreArticulo = nombreArticulo;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.total = total;
        this.fecha = fecha;
        this.esRapida = false;
        this.tipoMejora = "Ninguno";
    }

    public Venta(int articuloId, String nombreArticulo, int cantidad, 
                 double precioUnitario, double total, LocalDateTime fecha, 
                 boolean esRapida, String tipoMejora) {
        this.articuloId = articuloId;
        this.nombreArticulo = nombreArticulo;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.total = total;
        this.fecha = fecha;
        this.esRapida = esRapida;
        this.tipoMejora = tipoMejora;
    }

    public Venta(int id, int articuloId, String nombreArticulo, int cantidad,
                 double precioUnitario, double total, LocalDateTime fecha) {
        this.id = id;
        this.articuloId = articuloId;
        this.nombreArticulo = nombreArticulo;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.total = total;
        this.fecha = fecha;
        this.esRapida = false;
        this.tipoMejora = "Ninguno";
    }

    public Venta(int id, int articuloId, String nombreArticulo, int cantidad,
                 double precioUnitario, double total, LocalDateTime fecha,
                 boolean esRapida, String tipoMejora) {
        this.id = id;
        this.articuloId = articuloId;
        this.nombreArticulo = nombreArticulo;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.total = total;
        this.fecha = fecha;
        this.esRapida = esRapida;
        this.tipoMejora = tipoMejora;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getArticuloId() {
        return articuloId;
    }

    public void setArticuloId(int articuloId) {
        this.articuloId = articuloId;
    }

    public String getNombreArticulo() {
        return nombreArticulo;
    }

    public void setNombreArticulo(String nombreArticulo) {
        this.nombreArticulo = nombreArticulo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public boolean isEsRapida() {
        return esRapida;
    }

    public void setEsRapida(boolean esRapida) {
        this.esRapida = esRapida;
    }

    public String getTipoMejora() {
        return tipoMejora;
    }

    public void setTipoMejora(String tipoMejora) {
        this.tipoMejora = tipoMejora;
    }
}
