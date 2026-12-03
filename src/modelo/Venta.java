/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author dggas
 */
public class Venta {
    private int idVenta;
    private Usuario usuario;      // Asociación con Usuario
    private TipoPago tipoPago;    // Asociación con TipoPago
    private LocalDateTime fechaVenta;
    private double descuento;
    private String estado;
    // COMPOSICIÓN: La venta crea y administra el ciclo de vida de sus detalles
    private final List<DetalleVenta> detalles;

    public Venta(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("Toda venta debe estar asociada a un usuario autenticado.");
        }
        this.usuario = usuario;
        this.fechaVenta = LocalDateTime.now();
        this.descuento = 0.0;
        this.estado = "COMPLETADA";
        this.detalles = new ArrayList<>();
    }

    public void agregarProducto(Producto producto, int cantidad) {
        for (DetalleVenta item : detalles) {
            if (item.getProducto().getIdProducto() == producto.getIdProducto()) {
                item.agregarCantidad(cantidad);
                return;
            }
        }
        detalles.add(new DetalleVenta(producto, cantidad));
    }

    public void quitarDetalle(int indice) {
        if (indice >= 0 && indice < detalles.size()) {
            detalles.remove(indice);
        }
    }

    public void limpiarDetalles() {
        detalles.clear();
        descuento = 0.0;
    }

    public double calcularSubtotalBruto() {
        double suma = 0.0;
        for (DetalleVenta d : detalles) {
            suma += d.calcularSubtotal();
        }
        return suma;
    }

    public double calcularTotal() {
        double total = calcularSubtotalBruto() - descuento;
        return Math.max(0.0, total);
    }

    public String getFechaFormateada() {
        return fechaVenta.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    public int getIdVenta() { return idVenta; }
    public void setIdVenta(int idVenta) { this.idVenta = idVenta; }

    public Usuario getUsuario() { return usuario; }
    public TipoPago getTipoPago() { return tipoPago; }
    public void setTipoPago(TipoPago tipoPago) { this.tipoPago = tipoPago; }

    public LocalDateTime getFechaVenta() { return fechaVenta; }
    public void setFechaVenta(LocalDateTime fechaVenta) { this.fechaVenta = fechaVenta; }

    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) {
        if (descuento < 0) {
            throw new IllegalArgumentException("El descuento no puede ser negativo.");
        }
        if (descuento > calcularSubtotalBruto()) {
            throw new IllegalArgumentException("El descuento no puede superar el subtotal de la venta.");
        }
        this.descuento = descuento;
    }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public List<DetalleVenta> getDetalles() { return detalles; }
}
