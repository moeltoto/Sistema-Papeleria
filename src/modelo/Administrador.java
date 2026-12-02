/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author dggas
 */
public class Administrador extends Usuario {
    public Administrador(String nombre, String usuario, String contrasena, boolean estado) {
        super(nombre, usuario, contrasena, estado);
    }

    public Administrador(int idUsuario, String nombre, String usuario, String contrasena, boolean estado) {
        super(idUsuario, nombre, usuario, contrasena, estado);
    }

    @Override
    public String getRol() {
        return "Administrador";
    }

    @Override
    public boolean tieneAccesoReportes() {
        return true;
    }

    @Override
    public double calcularBono(double totalVentas) {
        return totalVentas * 0.10; // 10% sobre ventas
    }
}
