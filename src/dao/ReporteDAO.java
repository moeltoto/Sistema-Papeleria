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
import java.util.ArrayList;
import java.util.List;
import modelo.Administrador;
import modelo.Trabajador;
import modelo.Usuario;

/**
 *
 * @author dggas
 */
public class ReporteDAO {

    // Historial de ventas
    public List<Object[]> listarHistorialVentas(String filtro) throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        String sql = "SELECT v.id_venta, v.fecha_venta, u.Nombre AS vendedor, "
                + "tp.Nombre AS pago, v.Total, v.Estado "
                + "FROM VENTA v "
                + "INNER JOIN USUARIO u ON v.id_usuario = u.id_usuario "
                + "INNER JOIN TIPO_PAGO tp ON v.id_tipo_pago = tp.id_tipo_pago "
                + "WHERE u.Nombre LIKE ? OR v.Estado LIKE ? OR CAST(v.id_venta AS CHAR) LIKE ? "
                + "ORDER BY v.id_venta DESC";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            String patron = "%" + (filtro == null ? "" : filtro.trim()) + "%";
            ps.setString(1, patron);
            ps.setString(2, patron);
            ps.setString(3, patron);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    filas.add(new Object[]{
                        rs.getInt("id_venta"),
                        rs.getTimestamp("fecha_venta").toString(),
                        rs.getString("vendedor"),
                        rs.getString("pago"),
                        String.format("%.2f", rs.getDouble("Total")),
                        rs.getString("Estado")
                    });
                }
            }
        }
        return filas;
    }

    // Top productos más vendidos y utilidad neta
    public List<Object[]> listarTopProductos() throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        String sql = "SELECT p.id_producto, p.Nombre, c.Nombre AS categoria, "
                + "SUM(dv.Cantidad) AS unidades, "
                + "SUM(dv.Subtotal) AS ingresos, "
                + "SUM((dv.precio_unitario - p.precio_compra) * dv.Cantidad) AS utilidad "
                + "FROM DETALLE_VENTA dv "
                + "INNER JOIN VENTA v ON dv.id_venta = v.id_venta "
                + "INNER JOIN PRODUCTO p ON dv.id_producto = p.id_producto "
                + "INNER JOIN CATEGORIA c ON p.id_categoria = c.id_categoria "
                + "WHERE v.Estado = 'COMPLETADA' "
                + "GROUP BY p.id_producto, p.Nombre, c.Nombre "
                + "ORDER BY unidades DESC";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                filas.add(new Object[]{
                    rs.getInt("id_producto"),
                    rs.getString("Nombre"),
                    rs.getString("categoria"),
                    rs.getInt("unidades"),
                    String.format("%.2f", rs.getDouble("ingresos")),
                    String.format("%.2f", rs.getDouble("utilidad"))
                });
            }
        }
        return filas;
    }

    // Ventas acumuladas por empleado para calcular bonos
    public List<Object[]> listarBonosPorEmpleado() throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        String sql = "SELECT u.id_usuario, u.Nombre, u.Usuario, u.`Contraseña`, u.Rol, u.Estado, "
                + "COALESCE(SUM(v.Total), 0) AS total_vendido "
                + "FROM USUARIO u "
                + "LEFT JOIN VENTA v ON u.id_usuario = v.id_usuario AND v.Estado = 'COMPLETADA' "
                + "WHERE u.Estado = TRUE "
                + "GROUP BY u.id_usuario, u.Nombre, u.Usuario, u.`Contraseña`, u.Rol, u.Estado "
                + "ORDER BY total_vendido DESC";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id_usuario");
                String nombre = rs.getString("Nombre");
                String user = rs.getString("Usuario");
                String pass = rs.getString("Contraseña");
                String rol = rs.getString("Rol");
                boolean estado = rs.getBoolean("Estado");
                double totalVendido = rs.getDouble("total_vendido");

                Usuario empleado = "Administrador".equalsIgnoreCase(rol)
                        ? new Administrador(id, nombre, user, pass, estado)
                        : new Trabajador(id, nombre, user, pass, estado);

                // Polimorfismo 10% si es Administrador y 5% si es Trabajador
                double bono = empleado.calcularBono(totalVendido);

                filas.add(new Object[]{
                    empleado.getIdUsuario(),
                    empleado.getNombre(),
                    empleado.getRol(),
                    String.format("%.2f", totalVendido),
                    String.format("%.2f", bono)
                });
            }
        }
        return filas;
    }

    // Transacción para anular una venta y devolver el stock al inventario
    public boolean anularVenta(int idVenta) throws SQLException {
        String sqlVerificar = "SELECT Estado FROM VENTA WHERE id_venta = ? FOR UPDATE";
        String sqlAnular = "UPDATE VENTA SET Estado = 'ANULADA' WHERE id_venta = ?";
        String sqlDetalles = "SELECT id_producto, Cantidad FROM DETALLE_VENTA WHERE id_venta = ?";
        String sqlDevolverStock = "UPDATE PRODUCTO SET Stock = Stock + ? WHERE id_producto = ?";

        Connection con = null;
        try {
            con = ConexionBD.conectar();
            con.setAutoCommit(false);

            try (PreparedStatement psVer = con.prepareStatement(sqlVerificar)) {
                psVer.setInt(1, idVenta);
                try (ResultSet rs = psVer.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("La venta seleccionada no existe.");
                    }
                    if (!"COMPLETADA".equalsIgnoreCase(rs.getString("Estado"))) {
                        throw new SQLException("Esta venta ya se encuentra ANULADA.");
                    }
                }
            }

            try (PreparedStatement psAnular = con.prepareStatement(sqlAnular)) {
                psAnular.setInt(1, idVenta);
                psAnular.executeUpdate();
            }

            try (PreparedStatement psDet = con.prepareStatement(sqlDetalles); PreparedStatement psStock = con.prepareStatement(sqlDevolverStock)) {
                psDet.setInt(1, idVenta);
                try (ResultSet rsDet = psDet.executeQuery()) {
                    while (rsDet.next()) {
                        psStock.setInt(1, rsDet.getInt("Cantidad"));
                        psStock.setInt(2, rsDet.getInt("id_producto"));
                        psStock.executeUpdate();
                    }
                }
            }

            con.commit();
            return true;
        } catch (SQLException ex) {
            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException rEx) {
                    ex.addSuppressed(rEx);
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
