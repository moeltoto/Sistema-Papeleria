/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author dggas
 */
public interface CrudDAO<T> {
    boolean insertar(T entidad) throws SQLException;
    List<T> listar() throws SQLException;
    boolean actualizar(T entidad) throws SQLException;
    boolean eliminar(int id) throws SQLException;
}
