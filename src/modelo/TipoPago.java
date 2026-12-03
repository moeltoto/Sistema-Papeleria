/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author dggas
 */
public class TipoPago {
    private int idTipoPago;
    private String nombre;
    private boolean estado;

    public TipoPago(int idTipoPago, String nombre, boolean estado) {
        this.idTipoPago = idTipoPago;
        this.nombre = nombre;
        this.estado = estado;
    }

    public int getIdTipoPago() { return idTipoPago; }
    public void setIdTipoPago(int idTipoPago) { this.idTipoPago = idTipoPago; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }

    @Override
    public String toString() {
        return nombre; // Muestra "Efectivo", "Tarjeta", "Yape", "Plin" en el ComboBox
    }
}
