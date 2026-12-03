/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.ReporteDAO;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author dggas
 */
public class ReporteController {

    private final ReporteDAO reporteDAO = new ReporteDAO();

    public List<Object[]> obtenerHistorialVentas(String filtro) throws SQLException {
        return reporteDAO.listarHistorialVentas(filtro);
    }

    public List<Object[]> obtenerTopProductos() throws SQLException {
        return reporteDAO.listarTopProductos();
    }

    public List<Object[]> obtenerBonosEmpleados() throws SQLException {
        return reporteDAO.listarBonosPorEmpleado();
    }

    public boolean anularVenta(int idVenta) throws SQLException {
        if (idVenta <= 0) {
            throw new IllegalArgumentException("Seleccione una venta válida de la tabla.");
        }
        return reporteDAO.anularVenta(idVenta);
    }
}
