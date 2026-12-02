/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.CategoriaDAO;
import dao.ProductoDAO;
import java.sql.SQLException;
import java.util.List;
import modelo.Categoria;
import modelo.Producto;

/**
 *
 * @author dggas
 */
public class InventarioController {
    private final ProductoDAO productoDAO = new ProductoDAO();
    private final CategoriaDAO categoriaDAO = new CategoriaDAO();

    public List<Producto> listarProductos() throws SQLException {
        return productoDAO.listar();
    }

    public List<Producto> buscarProductos(String filtro) throws SQLException {
        return productoDAO.buscar(filtro);
    }

    public List<Categoria> listarCategorias() throws SQLException {
        return categoriaDAO.listar();
    }

    public boolean registrarProducto(String nombre, double pCompra, double pVenta, int stock, Categoria cat) throws SQLException {
        Producto nuevo = new Producto(nombre, pCompra, pVenta, stock, cat, true);
        if (productoDAO.existeNombre(nuevo.getNombre(), 0)) {
            throw new IllegalArgumentException("Ya existe un producto activo con el nombre: " + nuevo.getNombre());
        }
        return productoDAO.insertar(nuevo);
    }

    public boolean actualizarProducto(int id, String nombre, double pCompra, double pVenta, int stock, Categoria cat) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Seleccione un producto de la tabla para actualizar.");
        }
        Producto editado = new Producto(id, nombre, pCompra, pVenta, stock, cat, true);
        if (productoDAO.existeNombre(editado.getNombre(), id)) {
            throw new IllegalArgumentException("Ya existe otro producto con ese nombre.");
        }
        return productoDAO.actualizar(editado);
    }

    public boolean eliminarProducto(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Seleccione un producto de la tabla para eliminar.");
        }
        return productoDAO.eliminar(id);
    }
}
