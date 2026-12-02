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
import modelo.Categoria;
import modelo.Producto;

/**
 *
 * @author dggas
 */
public class ProductoDAO implements CrudDAO<Producto> {
    private Producto mapearProducto(ResultSet rs) throws SQLException {
        Categoria cat = new Categoria(
            rs.getInt("id_categoria"),
            rs.getString("cat_nombre"),
            rs.getString("cat_desc"),
            true
        );
        return new Producto(
            rs.getInt("id_producto"),
            rs.getString("Nombre"),
            rs.getDouble("precio_compra"),
            rs.getDouble("precio_venta"),
            rs.getInt("Stock"),
            cat,
            rs.getBoolean("Estado")
        );
    }

    @Override
    public boolean insertar(Producto p) throws SQLException {
        String sql = "INSERT INTO PRODUCTO (Nombre, precio_compra, precio_venta, Stock, id_categoria, Estado) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecioCompra());
            ps.setDouble(3, p.getPrecioVenta());
            ps.setInt(4, p.getStock());
            ps.setInt(5, p.getCategoria().getIdCategoria());
            ps.setBoolean(6, p.isEstado());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Producto> listar() throws SQLException {
        return buscar("");
    }

    // Sobrecarga 1: Buscar productos por texto usando INNER JOIN y LIKE
    public List<Producto> buscar(String texto) throws SQLException {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.id_producto, p.Nombre, p.precio_compra, p.precio_venta, p.Stock, p.Estado, "
                   + "c.id_categoria, c.Nombre AS cat_nombre, c.`Descripción` AS cat_desc "
                   + "FROM PRODUCTO p "
                   + "INNER JOIN CATEGORIA c ON p.id_categoria = c.id_categoria "
                   + "WHERE p.Estado = TRUE AND (p.Nombre LIKE ? OR c.Nombre LIKE ?) "
                   + "ORDER BY p.id_producto ASC";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String patron = "%" + (texto == null ? "" : texto.trim()) + "%";
            ps.setString(1, patron);
            ps.setString(2, patron);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearProducto(rs));
                }
            }
        }
        return lista;
    }

    // Sobrecarga 2: Buscar un producto exacto por su ID
    public Producto buscar(int idProducto) throws SQLException {
        String sql = "SELECT p.id_producto, p.Nombre, p.precio_compra, p.precio_venta, p.Stock, p.Estado, "
                   + "c.id_categoria, c.Nombre AS cat_nombre, c.`Descripción` AS cat_desc "
                   + "FROM PRODUCTO p "
                   + "INNER JOIN CATEGORIA c ON p.id_categoria = c.id_categoria "
                   + "WHERE p.id_producto = ? AND p.Estado = TRUE";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearProducto(rs);
                }
            }
        }
        return null;
    }

    @Override
    public boolean actualizar(Producto p) throws SQLException {
        String sql = "UPDATE PRODUCTO SET Nombre = ?, precio_compra = ?, precio_venta = ?, Stock = ?, id_categoria = ? "
                   + "WHERE id_producto = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecioCompra());
            ps.setDouble(3, p.getPrecioVenta());
            ps.setInt(4, p.getStock());
            ps.setInt(5, p.getCategoria().getIdCategoria());
            ps.setInt(6, p.getIdProducto());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        String sql = "UPDATE PRODUCTO SET Estado = FALSE WHERE id_producto = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean existeNombre(String nombre, int idExcluir) throws SQLException {
        String sql = "SELECT COUNT(*) FROM PRODUCTO WHERE LOWER(Nombre) = LOWER(?) AND id_producto <> ? AND Estado = TRUE";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre.trim());
            ps.setInt(2, idExcluir);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }
}
