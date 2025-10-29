/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package impl;


import cnn.ConexionAWS;
import dao.ReservaDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Reserva;



/**
 *
 * @author JOSHUA
 */
public class ReservaImpl implements ReservaDao{

    
    
     private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;

    // Método para cerrar recursos
    // Método para cerrar recursos
    private void close() {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            System.out.println("❌ Error cerrando recursos: " + e.getMessage());
        }
    }
    
    @Override
    public boolean addReserva(Reserva reserva) {
    
        String sql = "INSERT INTO reserva (id_reserva, dni_cliente, id_habitacion, fecha_entrada, fecha_salida, numero_personas, comentarios, estado, fecha_reserva) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, reserva.getIdReserva());
            ps.setString(2, reserva.getDniCliente());
            ps.setString(3, reserva.getIdHabitacion());
            ps.setString(4, reserva.getFechaEntrada());
            ps.setString(5, reserva.getFechaSalida());
            if (reserva.getNumeroPersonas() != null) {
                ps.setInt(6, reserva.getNumeroPersonas());
            } else {
                ps.setNull(6, java.sql.Types.INTEGER);
            }
            ps.setString(7, reserva.getComentarios());
            ps.setString(8, reserva.getEstado());
            ps.setString(9, reserva.getFechaReserva());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al agregar reserva: " + e.getMessage());
            return false;
        } finally {
            close();
        }
    
    
    }

    @Override
    public boolean updateReserva(Reserva reserva) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean deleteReserva(String idReserva) {
    
        
         String sql = "DELETE FROM reserva WHERE id_reserva = ?";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, idReserva);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar reserva: " + e.getMessage());
            return false;
        } finally {
            close();
        }
    
    }

    @Override
    public List<Reserva> getAllReservas() {
    
        ArrayList<Reserva> lista = new ArrayList<>();
        String sql = "SELECT * FROM reserva";
        try {
            con = ConexionAWS.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Reserva r = new Reserva();
                r.setIdReserva(rs.getString("id_reserva"));
                r.setDniCliente(rs.getString("dni_cliente"));
                r.setIdHabitacion(rs.getString("id_habitacion"));
                r.setFechaEntrada(rs.getString("fecha_entrada"));
                r.setFechaSalida(rs.getString("fecha_salida"));
                r.setNumeroPersonas(rs.getInt("numero_personas"));
                r.setComentarios(rs.getString("comentarios"));
                r.setEstado(rs.getString("estado"));
                r.setFechaReserva(rs.getString("fecha_reserva"));
                lista.add(r);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar reservas: " + e.getMessage());
        } finally {
            close();
        }
        return lista;
    
    
    }

    @Override
    public Reserva getReservaById(String idReserva) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

   

   
}
