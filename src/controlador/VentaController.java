/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.ProductoDAO;
import dao.TipoPagoDAO;
import dao.VentaDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import modelo.Producto;
import modelo.TipoPago;
import modelo.Usuario;
import modelo.Venta;
import util.TicketUtil;

/**
 *
 * @author dggas
 */
public class VentaController {
    private final ProductoDAO productoDAO = new ProductoDAO();
    private final TipoPagoDAO tipoPagoDAO = new TipoPagoDAO();
    private final VentaDAO ventaDAO = new VentaDAO();
    private Venta ventaActual;

    public VentaController(Usuario usuarioLogueado) {
        iniciarNuevaVenta(usuarioLogueado);
    }

    public final void iniciarNuevaVenta(Usuario usuarioLogueado) {
        this.ventaActual = new Venta(usuarioLogueado);
    }

    public Venta getVentaActual() {
        return ventaActual;
    }

    public List<Producto> listarProductosDisponibles() throws SQLException {
        return productoDAO.listar();
    }

    public List<TipoPago> listarTiposPago() throws SQLException {
        return tipoPagoDAO.listarActivos();
    }

    public void agregarProductoAlCarrito(Producto producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("Seleccione un producto de la lista.");
        }
        ventaActual.agregarProducto(producto, cantidad);
    }

    public void quitarProductoDelCarrito(int filaSeleccionada) {
        if (filaSeleccionada < 0) {
            throw new IllegalArgumentException("Seleccione una fila del carrito para quitar.");
        }
        ventaActual.quitarDetalle(filaSeleccionada);
    }

    public void aplicarDescuento(double descuento) {
        if (descuento > 0 && !ventaActual.getUsuario().tieneAccesoReportes()) {
            throw new IllegalArgumentException("Solo un Administrador está autorizado para aplicar descuentos.");
        }
        ventaActual.setDescuento(descuento);
    }

    public void cancelarVentaActual() {
        ventaActual.limpiarDetalles();
    }

    public double calcularVuelto(TipoPago tipoPago, double montoRecibido) {
        double total = ventaActual.calcularTotal();
        if (tipoPago != null && "Efectivo".equalsIgnoreCase(tipoPago.getNombre())) {
            if (montoRecibido < total) {
                throw new IllegalArgumentException(
                    String.format("El monto recibido (S/ %.2f) es menor al total (S/ %.2f).", montoRecibido, total));
            }
            return montoRecibido - total;
        }
        return 0.0;
    }

    public String procesarYConfirmarVenta(TipoPago tipoPago, double montoRecibido) throws SQLException, IOException {
        if (ventaActual.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("El carrito está vacío. Agregue al menos un producto.");
        }
        if (tipoPago == null) {
            throw new IllegalArgumentException("Seleccione un método de pago.");
        }

        double total = ventaActual.calcularTotal();
        double recibidoFinal = "Efectivo".equalsIgnoreCase(tipoPago.getNombre()) ? montoRecibido : total;
        double vuelto = calcularVuelto(tipoPago, recibidoFinal);

        ventaActual.setTipoPago(tipoPago);
        int idGenerado = ventaDAO.registrarVenta(ventaActual);
        String rutaTicket = TicketUtil.exportarTicket(ventaActual, recibidoFinal, vuelto);

        Usuario vendedor = ventaActual.getUsuario();
        iniciarNuevaVenta(vendedor);

        return String.format("Venta V-%04d registrada con éxito.\nVuelto: S/ %.2f\nComprobante: %s",
                idGenerado, vuelto, rutaTicket);
    }
}
