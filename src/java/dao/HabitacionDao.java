/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.List;
import model.Habitacion;

/**
 *
 * @author JOSHUA
 */
public interface HabitacionDao {
    
    
    boolean add(Habitacion habitacion);
    boolean delete(String idHabitacion);
    boolean update(Habitacion habitacion);
    List<Habitacion> listarTodos();
    
}
