/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package impl;

import cnn.ConexionAWS;
import dao.HabitacionDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.Habitacion;

/**
 *
 * @author JOSHUA
 */
public class HabitacionImpl implements HabitacionDao {

    public List<String> listarIDHabitaciones() {
    List<String> lista = new ArrayList<>();
    String sql = "SELECT id_habitacion FROM habitacion";

    try (Connection con = ConexionAWS.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            lista.add(rs.getString("id_habitacion"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}
    
    public List<Habitacion> listarHabitaciones() {
    List<Habitacion> lista = new ArrayList<>();
    String sql = "SELECT id_habitacion, numero, tipo, precio, estado, descripcion, piso FROM habitacion";

    try (Connection con = ConexionAWS.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Habitacion h = new Habitacion();
            h.setIdHabitacion(rs.getString("id_habitacion"));
            h.setNumero(rs.getString("numero"));
            h.setTipo(rs.getString("tipo"));
            h.setPrecio(rs.getDouble("precio"));
            h.setEstado(rs.getString("estado"));
            h.setDescripcion(rs.getString("descripcion"));
            h.setPiso(rs.getInt("piso"));
            lista.add(h);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}
    
    public boolean actualizarEstadoHabitacion(String idHabitacion, String nuevoEstado) {
    String sql = "UPDATE habitacion SET estado = ? WHERE id_habitacion = ?";
    boolean actualizado = false;

    try (Connection con = ConexionAWS.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, nuevoEstado);
        ps.setString(2, idHabitacion);

        int filas = ps.executeUpdate();
        actualizado = (filas > 0);

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return actualizado;
}



    
    
    @Override
    public boolean add(Habitacion habitacion) {
        String sql = "INSERT INTO habitacion (id_habitacion, numero, tipo, precio, estado, descripcion, piso) VALUES (?, ?, ?, ?, ?, ?,?)";
        try (Connection conn = ConexionAWS.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, habitacion.getIdHabitacion());
            ps.setString(2, habitacion.getNumero());
            ps.setString(3, habitacion.getTipo());
            ps.setDouble(4, habitacion.getPrecio());
            ps.setString(5, habitacion.getEstado());
            ps.setString(6, habitacion.getDescripcion());
            ps.setInt(7, habitacion.getPiso());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al agregar habitación: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean delete(String idHabitacion) {
        String sql = "DELETE FROM habitacion WHERE id_habitacion = ?";
        try (Connection conn = ConexionAWS.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, idHabitacion);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar habitación: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean update(Habitacion habitacion) {
        String sql = "UPDATE habitacion SET numero=?, tipo=?, precio=?, estado=?, descripcion=?, piso=? WHERE id_habitacion=?";
        try (Connection conn = ConexionAWS.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, habitacion.getNumero());
            ps.setString(2, habitacion.getTipo());
            ps.setDouble(3, habitacion.getPrecio());
            ps.setString(4, habitacion.getEstado());
            ps.setString(5, habitacion.getDescripcion());
            ps.setString(6, habitacion.getIdHabitacion());
            ps.setInt(7, habitacion.getPiso());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar habitación: " + e.getMessage());
        }
        return false;
    }

    @Override
    public List<Habitacion> listarTodos() {
        List<Habitacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM habitacion";

        try (Connection conn = ConexionAWS.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Habitacion h = new Habitacion();
                h.setIdHabitacion(rs.getString("id_habitacion"));
                h.setNumero(rs.getString("numero"));
                h.setTipo(rs.getString("tipo"));
                h.setPrecio(rs.getDouble("precio"));
                h.setEstado(rs.getString("estado"));
                h.setDescripcion(rs.getString("descripcion"));
                h.setPiso(rs.getInt("piso"));
                lista.add(h);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar habitaciones: " + e.getMessage());
        }
        return lista;
    }

    public List<Map<String, Object>> contarPorPiso() {
        List<Map<String, Object>> lista = new ArrayList<>();
        String sql = "SELECT piso, COUNT(*) AS total FROM habitacion GROUP BY piso ORDER BY piso";
        try (Connection con = ConexionAWS.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("piso", rs.getInt("piso"));
                map.put("total", rs.getInt("total"));
                lista.add(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
    
     public static class PisoInfo {
        private int piso;
        private int totalHabitaciones;

        public PisoInfo(int piso, int totalHabitaciones) {
            this.piso = piso;
            this.totalHabitaciones = totalHabitaciones;
        }

        public int getPiso() {
            return piso;
        }

        public int getTotalHabitaciones() {
            return totalHabitaciones;
        }
    }

    // Método para obtener cantidad de habitaciones por piso
    public List<PisoInfo> obtenerHabitacionesPorPiso() {
        List<PisoInfo> lista = new ArrayList<>();
        String sql = "SELECT piso, COUNT(*) AS total_habitaciones FROM habitacion GROUP BY piso ORDER BY piso";

        try (Connection cn = ConexionAWS.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int piso = rs.getInt("piso");
                int total = rs.getInt("total_habitaciones");
                lista.add(new PisoInfo(piso, total));
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener habitaciones por piso: " + e.getMessage());
        }

        return lista;
    }
    
    public int contarPorEstado(String estado) {
    int total = 0;
    String sql = "SELECT COUNT(*) FROM habitacion WHERE estado=?";
    try (Connection conn = ConexionAWS.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, estado);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            total = rs.getInt(1);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return total;
}


}
