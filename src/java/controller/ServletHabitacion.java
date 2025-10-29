/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import impl.HabitacionImpl;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Habitacion;

/**
 *
 * @author JOSHUA
 */
@WebServlet(name = "ServletHabitacion", urlPatterns = {"/ServletHabitacion"})
public class ServletHabitacion extends HttpServlet {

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
            out.println("<title>Servlet ServletHabitacion</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ServletHabitacion at " + request.getContextPath() + "</h1>");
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
HabitacionImpl dao = new HabitacionImpl();
        switch (action) {
            case "delete":

                String idHabitacion = request.getParameter("id_habitacion");

                if (idHabitacion != null && !idHabitacion.isEmpty()) {
                    
                    boolean eliminado = dao.delete(idHabitacion);

                    if (eliminado) {
                        // Redirige al listado con mensaje de éxito
                        response.sendRedirect("vHabitacion/vListHabitacion.jsp?msg=eliminado");
                    } else {
                        // Error al eliminar
                        response.sendRedirect("vHabitacion/vListHabitacion.jsp?msg=error");
                    }
                } else {
                    response.sendRedirect("vHabitacion/vListHabitacion.jsp?msg=invalido");
                }

                break;

            case "add":

             
                    // Obtener datos del formulario
                    String idHabitacion2 = request.getParameter("id_habitacion");
                    String numero = request.getParameter("numero");
                    String tipo = request.getParameter("tipo");
                    double precio = Double.parseDouble(request.getParameter("precio"));
                    String descripcion = request.getParameter("descripcion");
                    String estado = request.getParameter("estado");
                    int piso = Integer.parseInt(request.getParameter("piso"));

                    // Crear objeto
                    Habitacion h = new Habitacion();
                    h.setIdHabitacion(idHabitacion2);
                    h.setNumero(numero);
                    h.setTipo(tipo);
                    h.setPrecio(precio);
                    h.setDescripcion(descripcion);
                    h.setEstado(estado);
                    h.setPiso(piso);

                    // Guardar en BD
                    boolean exito = dao.add(h);
                    
                    if(exito){
                        response.sendRedirect(request.getContextPath() + "/vHabitacion/vListHabitacion.jsp?msg=ok");
                    }else{
                        response.sendRedirect(request.getContextPath() + "/vHabitacion/vListHabitacion?msg=error");
                    }

                    // Redirigir o mostrar mensaje
                    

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
