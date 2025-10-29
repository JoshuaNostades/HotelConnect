/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package impl;

import cnn.ConexionAWS;
import dao.ServicioDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Servicio;

/**
 *
 * @author JOSHUA
 */
public class ServicioImpl implements ServicioDao{

    @Override
    public boolean add(Servicio s) {
   
    
        
        String sql = "INSERT INTO servicios_extra (id_servicio, nombre, descripcion, precio, disponible, categoria) VALUES (?, ?, ?, ?, ?,?)";
        try (Connection conn = ConexionAWS.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getIdServicio());
            ps.setString(2, s.getNombre());
            ps.setString(3, s.getDescripcion());
            ps.setDouble(4, s.getPrecio());
            ps.setBoolean(5, s.isDisponible());
            ps.setString(6, s.getCategoria());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(String idServicio) {
    
    
         String sql = "DELETE FROM servicios_extra WHERE id_servicio=?";
        try (Connection conn = ConexionAWS.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idServicio);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Servicio s) {
    
        String sql = "UPDATE servicios_extra SET nombre=?, descripcion=?, precio=?, disponible=?,categoria=? WHERE id_servicio=?";
        try (Connection conn = ConexionAWS.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getNombre());
            ps.setString(2, s.getDescripcion());
            ps.setDouble(3, s.getPrecio());
            ps.setBoolean(4, s.isDisponible());
            ps.setString(5, s.getIdServicio());
             ps.setString(6, s.getCategoria());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    
    }

    @Override
    public List<Servicio> listarTodos() {
    
        List<Servicio> lista = new ArrayList<>();
        String sql = "SELECT * FROM servicios_extra";
        try (Connection conn = ConexionAWS.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Servicio s = new Servicio();
                s.setIdServicio(rs.getString("id_servicio"));
                s.setNombre(rs.getString("nombre"));
                s.setDescripcion(rs.getString("descripcion"));
                s.setPrecio(rs.getDouble("precio"));
                s.setDisponible(rs.getBoolean("disponible"));
                s.setCategoria(rs.getString("categoria"));
                lista.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    
    }
    
    
    
    
}
