/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.util.List;
import model.Cliente;

/**
 *
 * @author JOSHUA
 */
public interface ClienteDao {
    
    // Agregar un nuevo cliente
    boolean add(Cliente cliente);

    // Eliminar un cliente por DNI
    boolean delete(String dniCliente);

    // Actualizar los datos de un cliente
    boolean update(Cliente cliente);

    // Listar todos los clientes
    List<Cliente> listarTodos();

    // Buscar un cliente por DNI
    Cliente buscar(String dniCliente);
    
}
