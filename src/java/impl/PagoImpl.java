/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package impl;

import cnn.ConexionAWS;
import dao.PagoDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Pago;

/**
 *
 * @author JOSHUA
 */
public class PagoImpl implements PagoDao{

    @Override
    public List<Pago> listAll() {
    
        
         List<Pago> lista = new ArrayList<>();
        String sql = "SELECT * FROM pago";

        try (Connection con = ConexionAWS.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pago p = new Pago();
                p.setIdPago(rs.getString("id_pago"));
                p.setIdReserva(rs.getString("id_reserva"));
                p.setMetodoPago(rs.getString("metodo_pago"));
                p.setMonto(rs.getDouble("monto"));
                p.setFechaPago(rs.getString("fecha_pago"));
                p.setEstado(rs.getString("estado"));

                lista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    public boolean eliminarPago(String idPago) {
    String sql = "DELETE FROM pago WHERE id_pago = ?";
    try (Connection con = ConexionAWS.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, idPago);
        int res = ps.executeUpdate();
        return res > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

    
    
}
