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
import modelo.TipoPago;

/**
 *
 * @author dggas
 */
public class TipoPagoDAO {
    public List<TipoPago> listarActivos() throws SQLException {
        List<TipoPago> lista = new ArrayList<>();
        String sql = "SELECT id_tipo_pago, Nombre, Estado FROM TIPO_PAGO WHERE Estado = TRUE ORDER BY id_tipo_pago ASC";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new TipoPago(
                    rs.getInt("id_tipo_pago"),
                    rs.getString("Nombre"),
                    rs.getBoolean("Estado")
                ));
            }
        }
        return lista;
    }
}
