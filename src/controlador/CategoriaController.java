/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.CategoriaDAO;
import java.sql.SQLException;
import java.util.List;
import modelo.Categoria;

/**
 *
 * @author dggas
 */
public class CategoriaController {
    private final CategoriaDAO categoriaDAO = new CategoriaDAO();

    public List<Categoria> listarCategorias() throws SQLException {
        return categoriaDAO.listar();
    }

    public boolean registrarCategoria(String nombre, String descripcion) throws SQLException {
        Categoria nueva = new Categoria(nombre, descripcion, true);
        if (categoriaDAO.existeNombre(nueva.getNombre(), 0)) {
            throw new IllegalArgumentException("Ya existe una categoría activa con ese nombre.");
        }
        return categoriaDAO.insertar(nueva);
    }

    public boolean actualizarCategoria(int id, String nombre, String descripcion) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Seleccione una categoría de la tabla para actualizar.");
        }
        Categoria editada = new Categoria(id, nombre, descripcion, true);
        if (categoriaDAO.existeNombre(editada.getNombre(), id)) {
            throw new IllegalArgumentException("Ya existe otra categoría con ese nombre.");
        }
        return categoriaDAO.actualizar(editada);
    }

    public boolean eliminarCategoria(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Seleccione una categoría de la tabla para eliminar.");
        }
        return categoriaDAO.eliminar(id);
    }
}
