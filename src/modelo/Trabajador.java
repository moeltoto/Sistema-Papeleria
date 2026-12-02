/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author dggas
 */
public class Trabajador extends Usuario {
    public Trabajador(String nombre, String usuario, String contrasena, boolean estado) {
        super(nombre, usuario, contrasena, estado);
    }

    public Trabajador(int idUsuario, String nombre, String usuario, String contrasena, boolean estado) {
        super(idUsuario, nombre, usuario, contrasena, estado);
    }

    @Override
    public String getRol() {
        return "Trabajador";
    }

    @Override
    public boolean tieneAccesoReportes() {
        return false;
    }

    @Override
    public double calcularBono(double totalVentas) {
        return totalVentas * 0.05; // 5% de comision
    }
}
