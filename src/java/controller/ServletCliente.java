/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import impl.ClienteImpl;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Cliente;

/**
 *
 * @author JOSHUA
 */
@WebServlet(name = "ServletCliente", urlPatterns = {"/ServletCliente"})
public class ServletCliente extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ServletCliente</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ServletCliente at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        switch (action) {
            case "add":

                // Crear objeto Cliente con los datos del formulario
                Cliente c = new Cliente();
                c.setDniCliente(request.getParameter("dni_cliente"));
                c.setNombre(request.getParameter("nombre"));
                c.setApellido(request.getParameter("apellido"));
                c.setCorreo(request.getParameter("correo"));
                c.setTelefono(request.getParameter("telefono"));
                c.setNacionalidad(request.getParameter("nacionalidad"));
                c.setPassword(request.getParameter("password"));
                c.setFechaRegistro(request.getParameter("fecha_registro"));

                // Instanciar DAO
                ClienteImpl dao = new ClienteImpl();

                if (dao.add(c)) {
                    response.sendRedirect("vCliente/vListCliente.jsp?msg=success");
                    System.out.println("BIEN");
                } else {
                    response.sendRedirect("vCliente/vListCliente.jsp?msg=error");
                    System.out.println("MAL");
                }

                break;

            case "delete":
                ClienteImpl daod = new ClienteImpl();

                String dni = request.getParameter("dni_cliente");
                if (daod.delete(dni)) {
                    response.sendRedirect("vCliente/vListCliente.jsp?msg=delete");
                } else {
                    response.sendRedirect("vCliente/vListCliente.jsp?msg=error");
                }

                break;

            default:
                response.sendRedirect("index.jsp");
                break;
        }

    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
