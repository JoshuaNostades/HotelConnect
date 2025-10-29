/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package impl;

import cnn.ConexionAWS;
import dao.ClienteDao;
import java.util.List;
import model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author JOSHUA
 */
public class ClienteImpl implements ClienteDao {

    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;

    // Cierra recursos
    private void close() {
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException e) {
            /* Ignorar */ }
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            /* Ignorar */ }
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            /* Ignorar */ }
    }
    
    public List<String> listarDNIClientes() {
    List<String> lista = new ArrayList<>();
    String sql = "SELECT dni_cliente FROM cliente";

    try (Connection con = ConexionAWS.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            lista.add(rs.getString("dni_cliente"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}
    
    public List<Cliente> listarClientesBasico() {
    List<Cliente> lista = new ArrayList<>();
    String sql = "SELECT dni_cliente, nombre, apellido FROM cliente";

    try (Connection con = ConexionAWS.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Cliente c = new Cliente();
            c.setDniCliente(rs.getString("dni_cliente"));
            c.setNombre(rs.getString("nombre"));
            c.setApellido(rs.getString("apellido"));
            lista.add(c);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return lista;
}


    
    public Cliente buscarPorDNI(String dni) {
        Cliente cliente = null;
        String sql = "SELECT * FROM cliente WHERE dni_cliente = ?";

        try (Connection con = ConexionAWS.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dni);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                cliente = new Cliente();
                cliente.setDniCliente(rs.getString("dni_cliente"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setCorreo(rs.getString("correo"));
                cliente.setTelefono(rs.getString("telefono"));
                cliente.setPassword(rs.getString("password"));
                cliente.setNacionalidad(rs.getString("nacionalidad"));
                cliente.setFechaRegistro(rs.getString("fecha_registro"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cliente;
    }

    @Override
    public boolean add(Cliente cliente) {
        String sql = "INSERT INTO cliente (dni_cliente, nombre, apellido, correo, telefono, password, nacionalidad, fecha_registro) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, cliente.getDniCliente());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getApellido());
            ps.setString(4, cliente.getCorreo());
            ps.setString(5, cliente.getTelefono());
            ps.setString(6, cliente.getPassword());
            ps.setString(7, cliente.getNacionalidad());
            ps.setString(8, cliente.getFechaRegistro());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al agregar cliente: " + e.getMessage());
            return false;
        } finally {
            close();
        }
    }

    @Override
    public boolean delete(String dniCliente) {
        String sql = "DELETE FROM cliente WHERE dni_cliente = ?";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, dniCliente);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar cliente: " + e.getMessage());
            return false;
        } finally {
            close();
        }
    }

    @Override
    public boolean update(Cliente cliente) {
        String sql = "UPDATE cliente SET nombre=?, apellido=?, correo=?, telefono=?, password=?, nacionalidad=?, fecha_registro=? WHERE dni_cliente=?";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setString(3, cliente.getCorreo());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getPassword());
            ps.setString(6, cliente.getNacionalidad());
            ps.setString(7, cliente.getFechaRegistro());
            ps.setString(8, cliente.getDniCliente());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar cliente: " + e.getMessage());
            return false;
        } finally {
            close();
        }
    }

    @Override
    public List<Cliente> listarTodos() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setDniCliente(rs.getString("dni_cliente"));
                c.setNombre(rs.getString("nombre"));
                c.setApellido(rs.getString("apellido"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getString("telefono"));
                c.setPassword(rs.getString("password"));
                c.setNacionalidad(rs.getString("nacionalidad"));
                c.setFechaRegistro(rs.getString("fecha_registro"));
                lista.add(c);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar clientes: " + e.getMessage());
        } finally {
            close();
        }
        return lista;
    }

    @Override
    public Cliente buscar(String dniCliente) {
        String sql = "SELECT * FROM cliente WHERE dni_cliente = ?";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, dniCliente);
            rs = ps.executeQuery();
            if (rs.next()) {
                Cliente c = new Cliente();
                c.setDniCliente(rs.getString("dni_cliente"));
                c.setNombre(rs.getString("nombre"));
                c.setApellido(rs.getString("apellido"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getString("telefono"));
                c.setPassword(rs.getString("password"));
                c.setNacionalidad(rs.getString("nacionalidad"));
                c.setFechaRegistro(rs.getString("fecha_registro"));
                return c;
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al buscar cliente: " + e.getMessage());
        } finally {
            close();
        }
        return null;
    }

}
