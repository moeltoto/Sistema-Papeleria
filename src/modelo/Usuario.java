/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author dggas
 */
public abstract class Usuario {
    private int idUsuario;
    private String nombre;
    private String usuario;
    private String contrasena;
    private boolean estado;
    
    // Para registrar un usuario nuevo
    public Usuario(String nombre, String usuario, String contrasena, boolean estado) {
        setNombre(nombre);
        setUsuario(usuario);
        setContrasena(contrasena);
        this.estado = estado;
    }
    
    // Para recuperar un usuario existente
    public Usuario(int idUsuario, String nombre, String usuario, String contrasena, boolean estado) {
        this(nombre, usuario, contrasena, estado);
        this.idUsuario = idUsuario;
    }
    
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }
    
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) {
        if (usuario == null || usuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de usuario no puede estar vacío.");
        }
        this.usuario = usuario.trim();
    }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) {
        if (contrasena == null || contrasena.trim().length() < 4) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 4 caracteres.");
        }
        this.contrasena = contrasena;
    }

    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }
    
    // Polimorfismo
    public abstract String getRol();
    public abstract boolean tieneAccesoReportes();
    public abstract double calcularBono(double totalVentas);
}
