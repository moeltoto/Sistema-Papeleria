/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author dggas
 */
public class DetalleVenta {
    private int idDetalle;
    private Producto producto; // Asociación con Producto
    private int cantidad;
    private double precioUnitario;

    public DetalleVenta(Producto producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("Debe seleccionar un producto válido.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
        }
        if (cantidad > producto.getStock()) {
            throw new IllegalArgumentException("Stock insuficiente para '" + producto.getNombre()
                    + "'. Disponible: " + producto.getStock());
        }
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = producto.getPrecioVenta();
    }

    public void agregarCantidad(int cantidadExtra) {
        if (cantidadExtra <= 0) {
            throw new IllegalArgumentException("La cantidad a agregar debe ser mayor a 0.");
        }
        int nuevaCantidad = this.cantidad + cantidadExtra;
        if (nuevaCantidad > producto.getStock()) {
            throw new IllegalArgumentException("La cantidad total (" + nuevaCantidad
                    + ") supera el stock disponible (" + producto.getStock() + ").");
        }
        this.cantidad = nuevaCantidad;
    }

    public double calcularSubtotal() {
        return precioUnitario * cantidad;
    }

    public int getIdDetalle() { return idDetalle; }
    public void setIdDetalle(int idDetalle) { this.idDetalle = idDetalle; }

    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }
}
