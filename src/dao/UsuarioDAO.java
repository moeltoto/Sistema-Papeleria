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
public class UsuarioDAO implements CrudDAO<Usuario> {
    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        int id = rs.getInt("id_usuario");
        String nombre = rs.getString("Nombre");
        String user = rs.getString("Usuario");
        String pass = rs.getString("Contraseña");
        String rol = rs.getString("Rol");
        boolean estado = rs.getBoolean("Estado");

        if ("Administrador".equalsIgnoreCase(rol)) {
            return new Administrador(id, nombre, user, pass, estado);
        }
        return new Trabajador(id, nombre, user, pass, estado);
    }

    public Usuario autenticar(String user, String pass) throws SQLException {
        String sql = "SELECT id_usuario, Nombre, Usuario, `Contraseña`, Rol, Estado "
                   + "FROM USUARIO WHERE Usuario = ? AND `Contraseña` = ? AND Estado = TRUE";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user);
            ps.setString(2, pass);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearUsuario(rs);
                }
            }
        }
        return null;
    }

    @Override
    public boolean insertar(Usuario u) throws SQLException {
        String sql = "INSERT INTO USUARIO (Nombre, Usuario, `Contraseña`, Rol, Estado) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getUsuario());
            ps.setString(3, u.getContrasena());
            ps.setString(4, u.getRol());
            ps.setBoolean(5, u.isEstado());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Usuario> listar() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT id_usuario, Nombre, Usuario, `Contraseña`, Rol, Estado FROM USUARIO WHERE Estado = TRUE";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearUsuario(rs));
            }
        }
        return lista;
    }

    @Override
    public boolean actualizar(Usuario u) throws SQLException {
        String sql = "UPDATE USUARIO SET Nombre = ?, Usuario = ?, `Contraseña` = ?, Rol = ? WHERE id_usuario = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getUsuario());
            ps.setString(3, u.getContrasena());
            ps.setString(4, u.getRol());
            ps.setInt(5, u.getIdUsuario());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        String sql = "UPDATE USUARIO SET Estado = FALSE WHERE id_usuario = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean existeUsuario(String usuario, int idExcluir) throws SQLException {
        String sql = "SELECT COUNT(*) FROM USUARIO WHERE LOWER(Usuario) = LOWER(?) AND id_usuario <> ? AND Estado = TRUE";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario.trim());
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
