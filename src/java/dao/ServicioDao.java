/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.List;
import model.Servicio;

/**
 *
 * @author JOSHUA
 */
public interface ServicioDao {

    boolean add(Servicio s);

    boolean delete(String idServicio);

    boolean update(Servicio s);

    List<Servicio> listarTodos();
}
