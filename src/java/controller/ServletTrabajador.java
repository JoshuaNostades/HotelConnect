/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import impl.TrabajadorImpl;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Trabajador;

/**
 *
 * @author JOSHUA
 */
@WebServlet(name = "ServletTrabajador", urlPatterns = {"/ServletTrabajador"})
public class ServletTrabajador extends HttpServlet {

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
            out.println("<title>Servlet ServletTrabajador</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ServletTrabajador at " + request.getContextPath() + "</h1>");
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
    
        
        
        TrabajadorImpl dao = new TrabajadorImpl();
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String remember = request.getParameter("rememberMe");

        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
            response.sendRedirect("index.jsp?error=campos");
            return;
        }

        Trabajador t = dao.validateLogin(username, password);

        if (t != null) {
            // ✅ Crear sesión
            HttpSession sesion = request.getSession();
            sesion.setAttribute("trabajador", t);
            sesion.setAttribute("rol", t.getRol());

            // ⏳ Recordar sesión (cookie)
            if ("true".equals(remember)) {
                Cookie cookieUser = new Cookie("userEmail", username);
                cookieUser.setMaxAge(60 * 60 * 24 * 7); // 7 días
                response.addCookie(cookieUser);
            }

            // 🔁 Redirigir según rol
            switch (t.getRol()) {
                case "Administrador":
                    response.sendRedirect("Menu/mAdmin.jsp");
                    break;
                case "Recepcionista":
                    response.sendRedirect("vCliente/vListCliente.jsp");
                    break;
                case "Gerente":
                    response.sendRedirect("Menu/mGeren.jsp");
                    break;
                default:
                    response.sendRedirect("index.jsp?error=rol");
                    break;
            }
        } else {
            // ❌ Credenciales inválidas
            response.sendRedirect("index.jsp?error=credenciales");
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
