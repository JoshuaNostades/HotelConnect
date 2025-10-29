/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package impl;

import cnn.ConexionAWS;
import dao.TrabajadorDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Trabajador;

/**
 *
 * @author JOSHUA
 */
public class TrabajadorImpl implements TrabajadorDao {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    @Override
    public boolean add(Trabajador t) {

        String sql = "INSERT INTO trabajador (dni_empleado, nombre, apellido, correo, password, rol, fecha_creacion, celular) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, t.getDniEmpleado());
            ps.setString(2, t.getNombre());
            ps.setString(3, t.getApellido());
            ps.setString(4, t.getCorreo());
            ps.setString(5, t.getPassword());
            ps.setString(6, t.getRol());
            ps.setString(7, t.getFechaCreacion());
            ps.setString(8, t.getCelular());
            return ps.executeUpdate() > 0; // devuelve true si se insertó
        } catch (SQLException e) {
            System.out.println("❌ Error al agregar trabajador: " + e.getMessage());
            return false;
        } finally {
            close();
        }
    }

    @Override
    public boolean update(Trabajador t) {

        String sql = "UPDATE trabajador SET nombre=?, apellido=?, correo=?, password=?, rol=?, fecha_creacion=?, celular=? "
                + "WHERE dni_empleado=?";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, t.getNombre());
            ps.setString(2, t.getApellido());
            ps.setString(3, t.getCorreo());
            ps.setString(4, t.getPassword());
            ps.setString(5, t.getRol());
            ps.setString(6, t.getFechaCreacion());
            ps.setString(7, t.getCelular());
            ps.setString(8, t.getDniEmpleado());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar trabajador: " + e.getMessage());
            return false;
        } finally {
            close();
        }
    }

    @Override
    public boolean delete(String dni) {

        String sql = "DELETE FROM trabajador WHERE dni_empleado=?";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, dni);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar trabajador: " + e.getMessage());
            return false;
        } finally {
            close();
        }
    }

    @Override
    public List<Trabajador> list() {

        List<Trabajador> lista = new ArrayList<>();
        String sql = "SELECT * FROM trabajador";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Trabajador t = new Trabajador();
                t.setDniEmpleado(rs.getString("dni_empleado"));
                t.setNombre(rs.getString("nombre"));
                t.setApellido(rs.getString("apellido"));
                t.setCorreo(rs.getString("correo"));
                t.setPassword(rs.getString("password"));
                t.setRol(rs.getString("rol"));
                t.setFechaCreacion(rs.getString("fecha_creacion"));
                t.setCelular(rs.getString("celular"));
                lista.add(t);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar trabajadores: " + e.getMessage());
        } finally {
            close();
        }
        return lista;

    }

    @Override
    public List<Trabajador> listByRole(String role) {

        List<Trabajador> lista = new ArrayList<>();
        String sql = "SELECT * FROM trabajador WHERE rol = ?";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, role);
            rs = ps.executeQuery();
            while (rs.next()) {
                Trabajador t = new Trabajador();
                t.setDniEmpleado(rs.getString("dni_empleado"));
                t.setNombre(rs.getString("nombre"));
                t.setApellido(rs.getString("apellido"));
                t.setCorreo(rs.getString("correo"));
                t.setPassword(rs.getString("password"));
                t.setRol(rs.getString("rol"));
                t.setFechaCreacion(rs.getString("fecha_creacion"));
                t.setCelular(rs.getString("celular"));
                lista.add(t);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar trabajadores por rol: " + e.getMessage());
        } finally {
            close();
        }
        return lista;
    }

    @Override
    public Trabajador findByDni(String dni) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Trabajador findByRole(String role) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Trabajador findByEmail(String email) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<Trabajador> findByLastname(String lastname) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Trabajador validateLogin(String email, String password) {

        String sql = "SELECT * FROM trabajador WHERE correo = ? AND password = ?";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);
            rs = ps.executeQuery();

            if (rs.next()) { // usuario encontrado
                Trabajador t = new Trabajador();
                t.setDniEmpleado(rs.getString("dni_empleado"));
                t.setNombre(rs.getString("nombre"));
                t.setApellido(rs.getString("apellido"));
                t.setCorreo(rs.getString("correo"));
                t.setPassword(rs.getString("password")); // opcional mostrar password
                t.setRol(rs.getString("rol"));
                t.setFechaCreacion(rs.getString("fecha_creacion"));
                t.setCelular(rs.getString("celular"));
                return t; // retorna el trabajador completo
            } else {
                return null; // credenciales incorrectas
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al validar login: " + e.getMessage());
            return null;
        } finally {
            close();
        }
    }

    private void close() {
        try {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            System.out.println("⚠️ Error al cerrar conexión: " + e.getMessage());
        }
    }

}
