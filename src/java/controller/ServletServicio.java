/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import impl.ServicioImpl;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Servicio;

/**
 *
 * @author JOSHUA
 */
@WebServlet(name = "ServletServicio", urlPatterns = {"/ServletServicio"})
public class ServletServicio extends HttpServlet {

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
            out.println("<title>Servlet ServletServicio</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ServletServicio at " + request.getContextPath() + "</h1>");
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
        ServicioImpl dao = new ServicioImpl();

        if (action == null) {
            action = "";
        }

        switch (action) {
            case "add":

                String id = request.getParameter("id_servicio");
                String nombre = request.getParameter("nombre");

                String descripcion = request.getParameter("descripcion");
                String precioStr = request.getParameter("precio");
                String disponibleStr = request.getParameter("disponible");

                double precio = 0.0;
                try {
                    if (precioStr != null && !precioStr.isEmpty()) {
                        precio = Double.parseDouble(precioStr);
                    }
                } catch (NumberFormatException e) {
                    precio = 0.0;
                }

                boolean disponible = "1".equals(disponibleStr);
                String categoria = request.getParameter("categoria");
                // Creamos objeto
                Servicio s = new Servicio(id, nombre, descripcion, precio, disponible, categoria);

                // Guardamos en la DB
                boolean exito = dao.add(s);

                if (exito) {
                    response.sendRedirect(request.getContextPath() + "/vServicio/vListServicio.jsp?msg=ok");
                } else {
                    response.sendRedirect(request.getContextPath() + "/vServicio/vListServicio.jsp?msg=error");
                }

                // Redirigimos de vuelta al JSP
                break;
            case "delete":
                String ids = request.getParameter("id_servicio");
                if (ids != null && !ids.isEmpty()) {
                    boolean eliminado = dao.delete(ids);

                    if (eliminado) {
                        response.sendRedirect(request.getContextPath() + "/vServicio/vListServicio.jsp?msg=eliminado");
                    } else {
                        response.sendRedirect(request.getContextPath() + "/vServicio/vListServicio.jsp?msg=error");
                    }
                } else {
                    response.sendRedirect(request.getContextPath() + "/vServicio/vListServicio.jsp?msg=error");
                }
                break;

            default:
                response.sendRedirect(request.getContextPath() + "/servicios.jsp");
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
