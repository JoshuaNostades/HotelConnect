/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cnn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author JOSHUA
 */
public class ConexionAWS {

    private static final String URL = "jdbc:mysql://hotel-connect.cb4io0oo8ctn.us-east-2.rds.amazonaws.com:3306/dbhconnect?useSSL=true&serverTimezone=UTC";
    private static final String USER = "admin"; 
    private static final String PASSWORD = "adminadmin"; 

   
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        
        getConnection();
    }
    
    public static Connection getConnection() {
        Connection con = null;

        try {
            // 1️⃣ Validar que los datos de conexión no estén vacíos
            if (URL == null || URL.isEmpty()) {
                throw new IllegalArgumentException("La URL de conexión está vacía.");
            }
            if (USER == null || USER.isEmpty()) {
                throw new IllegalArgumentException("El usuario de la base de datos no está configurado.");
            }
            if (PASSWORD == null || PASSWORD.isEmpty()) {
                throw new IllegalArgumentException("La contraseña de la base de datos no está configurada.");
            }

            // 2️⃣ Cargar el driver
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } catch (ClassNotFoundException e) {
                System.out.println("Error: No se encontró el driver JDBC de MySQL.");
                return null;
            }

            // 3️⃣ Intentar conexión
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            if (con != null && !con.isClosed()) {
                System.out.println("Conexión exitosa a AWS RDS");
            } else {
                System.out.println("La conexión se creó pero está cerrada o inactiva.");
            }

        } catch (SQLException e) {
            System.out.println("Error SQL: " + e.getMessage());
            System.out.println("Codigo SQLState: " + e.getSQLState());
            System.out.println("Codigo del proveedor: " + e.getErrorCode());
        } catch (IllegalArgumentException e) {
            System.out.println("Validación fallida: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }

        return con;
    }
    
}
