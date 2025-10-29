/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.List;
import model.Reserva;

/**
 *
 * @author JOSHUA
 */
public interface ReservaDao {
    
    
    // Agregar nueva reserva
    boolean addReserva(Reserva reserva);

    // Actualizar reserva existente
    boolean updateReserva(Reserva reserva);

    // Eliminar reserva por id
    boolean deleteReserva(String idReserva);

    // Obtener lista de todas las reservas
    List<Reserva> getAllReservas();

    // Buscar reserva por id
    Reserva getReservaById(String idReserva);
    
}
