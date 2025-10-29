/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.List;
import model.Trabajador;

/**
 *
 * @author JOSHUA
 */
public interface TrabajadorDao {
    
    
    // Métodos CRUD básicos
    boolean add(Trabajador t);       // agregar trabajador
    boolean update(Trabajador t);    // actualizar trabajador
    boolean delete(String dni);      // eliminar trabajador

    // Listar todos los trabajadores
    List<Trabajador> list();

    // Listar trabajadores por rol (Administrador, Recepcionista, Gerente)
    List<Trabajador> listByRole(String role);

    // Métodos de búsqueda
    Trabajador findByDni(String dni);
    Trabajador findByRole(String role);
    Trabajador findByEmail(String email);
    List<Trabajador> findByLastname(String lastname);
    
    // Inicio de sesion
    Trabajador validateLogin(String email, String password);
}
