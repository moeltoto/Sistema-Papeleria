/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import modelo.DetalleVenta;
import modelo.Venta;

/**
 *
 * @author dggas
 */
public class VentaDAO {
    public int registrarVenta(Venta venta) throws SQLException {
        String sqlVenta = "INSERT INTO VENTA (id_usuario, id_tipo_pago, Total, Estado) VALUES (?, ?, ?, ?)";
        String sqlDetalle = "INSERT INTO DETALLE_VENTA (id_venta, id_producto, Cantidad, precio_unitario, Subtotal) VALUES (?, ?, ?, ?, ?)";
        String sqlDescontarStock = "UPDATE PRODUCTO SET Stock = Stock - ? WHERE id_producto = ? AND Stock >= ?";

        Connection con = null;
        try {
            con = ConexionBD.conectar();
            con.setAutoCommit(false); // Inicia transacción

            int idVentaGenerado = 0;

            // nsertar cabecera en VENTA y recupera el ID autoincremental
            try (PreparedStatement psVenta = con.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS)) {
                psVenta.setInt(1, venta.getUsuario().getIdUsuario());
                psVenta.setInt(2, venta.getTipoPago().getIdTipoPago());
                psVenta.setDouble(3, venta.calcularTotal());
                psVenta.setString(4, venta.getEstado());
                psVenta.executeUpdate();

                try (ResultSet rsKeys = psVenta.getGeneratedKeys()) {
                    if (rsKeys.next()) {
                        idVentaGenerado = rsKeys.getInt(1);
                        venta.setIdVenta(idVentaGenerado);
                    } else {
                        throw new SQLException("No se pudo obtener el ID de la venta generada.");
                    }
                }
            }

            // Inserta cada detalle y descuenta stock en PRODUCTO
            try (PreparedStatement psDetalle = con.prepareStatement(sqlDetalle);
                 PreparedStatement psStock = con.prepareStatement(sqlDescontarStock)) {

                for (DetalleVenta det : venta.getDetalles()) {
                    psDetalle.setInt(1, idVentaGenerado);
                    psDetalle.setInt(2, det.getProducto().getIdProducto());
                    psDetalle.setInt(3, det.getCantidad());
                    psDetalle.setDouble(4, det.getPrecioUnitario());
                    psDetalle.setDouble(5, det.calcularSubtotal());
                    psDetalle.executeUpdate();

                    psStock.setInt(1, det.getCantidad());
                    psStock.setInt(2, det.getProducto().getIdProducto());
                    psStock.setInt(3, det.getCantidad());
                    int filasActualizadas = psStock.executeUpdate();

                    if (filasActualizadas == 0) {
                        throw new SQLException("Stock insuficiente en base de datos para: " + det.getProducto().getNombre());
                    }
                }
            }

            con.commit(); // Confirma todos los cambios en MySQL
            return idVentaGenerado;

        } catch (SQLException ex) {
            if (con != null) {
                try {
                    con.rollback(); // Revierte todo si hay un fallo
                } catch (SQLException rollbackEx) {
                    ex.addSuppressed(rollbackEx);
                }
            }
            throw ex;
        } finally {
            if (con != null) {
                con.setAutoCommit(true);
                con.close();
            }
        }
    }
}
