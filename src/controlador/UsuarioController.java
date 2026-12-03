/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.UsuarioDAO;
import java.sql.SQLException;
import java.util.List;
import modelo.Administrador;
import modelo.Trabajador;
import modelo.Usuario;

/**
 *
 * @author dggas
 */
public class UsuarioController {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public List<Usuario> listarUsuarios() throws SQLException {
        return usuarioDAO.listar();
    }

    public boolean registrarUsuario(String nombre, String user, String pass, String rol) throws SQLException {
        Usuario nuevo = "Administrador".equalsIgnoreCase(rol)
                ? new Administrador(nombre, user, pass, true)
                : new Trabajador(nombre, user, pass, true);

        if (usuarioDAO.existeUsuario(nuevo.getUsuario(), 0)) {
            throw new IllegalArgumentException("El nombre de usuario '" + nuevo.getUsuario() + "' ya está en uso.");
        }
        return usuarioDAO.insertar(nuevo);
    }

    public boolean actualizarUsuario(int id, String nombre, String user, String pass, String rol) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Seleccione un usuario de la tabla para actualizar.");
        }
        Usuario editado = "Administrador".equalsIgnoreCase(rol)
                ? new Administrador(id, nombre, user, pass, true)
                : new Trabajador(id, nombre, user, pass, true);

        if (usuarioDAO.existeUsuario(editado.getUsuario(), id)) {
            throw new IllegalArgumentException("Ya existe otro empleado con ese nombre de usuario.");
        }
        return usuarioDAO.actualizar(editado);
    }

    public boolean eliminarUsuario(int idEliminar, int idUsuarioLogueado) throws SQLException {
        if (idEliminar <= 0) {
            throw new IllegalArgumentException("Seleccione un usuario de la tabla para dar de baja.");
        }
        if (idEliminar == idUsuarioLogueado) {
            throw new IllegalArgumentException("No puedes dar de baja tu propio usuario mientras tienes sesión activa.");
        }
        return usuarioDAO.eliminar(idEliminar);
    }
}
