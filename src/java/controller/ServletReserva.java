/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import impl.HabitacionImpl;
import impl.ReservaImpl;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Reserva;

/**
 *
 * @author JOSHUA
 */
@WebServlet(name = "ServletReserva", urlPatterns = {"/ServletReserva"})
public class ServletReserva extends HttpServlet {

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
            out.println("<title>Servlet ServletReserva</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ServletReserva at " + request.getContextPath() + "</h1>");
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
        ReservaImpl dao = new ReservaImpl();

        if ("add".equalsIgnoreCase(action)) {
            // Crear objeto Reserva con los datos del formulario
            Reserva r = new Reserva();
            r.setIdReserva(request.getParameter("id_reserva"));
            r.setDniCliente(request.getParameter("dni_cliente"));
            r.setIdHabitacion(request.getParameter("id_habitacion"));
            r.setFechaEntrada(request.getParameter("fecha_entrada"));
            r.setFechaSalida(request.getParameter("fecha_salida"));
            r.setNumeroPersonas(request.getParameter("numero_personas") != null && !request.getParameter("numero_personas").isEmpty()
                    ? Integer.parseInt(request.getParameter("numero_personas")) : null);
            r.setComentarios(request.getParameter("comentarios"));
            r.setEstado(request.getParameter("estado"));
            r.setFechaReserva(request.getParameter("fecha_reserva"));

            if (dao.addReserva(r)) {
                HabitacionImpl daoHabitacion = new HabitacionImpl();
    daoHabitacion.actualizarEstadoHabitacion(r.getIdHabitacion(), "Ocupada");
                response.sendRedirect("vReserva/vListReserva.jsp?msg=success");
                
            } else {
                response.sendRedirect("vReserva/vListReserva.jsp?msg=error");
            }

        } else if ("delete".equalsIgnoreCase(action)) {
            String idReserva = request.getParameter("id_reserva");
            if (dao.deleteReserva(idReserva)) {
                response.sendRedirect("vReserva/vListReserva.jsp?msg=deleted");
            } else {
                response.sendRedirect("vReserva/vListReserva.jsp?msg=error");
            }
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
