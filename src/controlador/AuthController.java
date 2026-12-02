/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.UsuarioDAO;
import java.sql.SQLException;
import modelo.Usuario;

/**
 *
 * @author dggas
 */
public class AuthController {
    private final UsuarioDAO usuarioDAO;
    private int intentosFallidos;
    private static final int MAX_INTENTOS = 3;

    public AuthController() {
        this.usuarioDAO = new UsuarioDAO();
        this.intentosFallidos = 0;
    }

    public Usuario iniciarSesion(String user, String pass) throws SQLException {
        if (estaBloqueado()) {
            throw new IllegalStateException("El acceso está bloqueado por superar los " + MAX_INTENTOS + " intentos.");
        }
        if (user == null || user.trim().isEmpty() || pass == null || pass.isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar usuario y contraseña.");
        }

        Usuario encontrado = usuarioDAO.autenticar(user.trim(), pass);
        if (encontrado != null) {
            intentosFallidos = 0;
            return encontrado;
        }

        intentosFallidos++;
        return null;
    }

    public boolean estaBloqueado() {
        return intentosFallidos >= MAX_INTENTOS;
    }

    public int getIntentosRestantes() {
        return Math.max(0, MAX_INTENTOS - intentosFallidos);
    }
}
