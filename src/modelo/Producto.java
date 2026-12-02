/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author dggas
 */
public class Producto {
    public static final int STOCK_MINIMO = 10;

    private int idProducto;
    private String nombre;
    private double precioCompra;
    private double precioVenta;
    private int stock;
    private Categoria categoria; // Relación de asociación con Categoria
    private boolean estado;

    // Constructor para nuevo producto
    public Producto(String nombre, double precioCompra, double precioVenta, int stock, Categoria categoria, boolean estado) {
        setNombre(nombre);
        setPrecioCompra(precioCompra);
        setPrecioVenta(precioVenta);
        setStock(stock);
        setCategoria(categoria);
        this.estado = estado;
    }

    // Constructor para producto leído de MySQL
    public Producto(int idProducto, String nombre, double precioCompra, double precioVenta, int stock, Categoria categoria, boolean estado) {
        this(nombre, precioCompra, precioVenta, stock, categoria, estado);
        this.idProducto = idProducto;
    }

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    public double getPrecioCompra() { return precioCompra; }
    public void setPrecioCompra(double precioCompra) {
        if (precioCompra <= 0) {
            throw new IllegalArgumentException("El precio de compra debe ser mayor a 0.");
        }
        this.precioCompra = precioCompra;
    }

    public double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(double precioVenta) {
        if (precioVenta <= 0) {
            throw new IllegalArgumentException("El precio de venta debe ser mayor a 0.");
        }
        if (precioVenta < this.precioCompra) {
            throw new IllegalArgumentException("El precio de venta no puede ser menor al precio de compra (S/ " + this.precioCompra + ").");
        }
        this.precioVenta = precioVenta;
    }

    public int getStock() { return stock; }
    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        this.stock = stock;
    }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("Debe seleccionar una categoría.");
        }
        this.categoria = categoria;
    }

    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }

    public double calcularMargenGanancia() {
        return precioVenta - precioCompra;
    }

    public boolean esStockCritico() {
        return stock < STOCK_MINIMO;
    }

    @Override
    public String toString() {
        return nombre + " - S/ " + String.format("%.2f", precioVenta) + " (Stock: " + stock + ")";
    }
}
